param(
    [ValidateSet('all', 'primary', 'expressions', 'statements', 'functions', 'parser', 'ast')]
    [string]$Part = 'all',
    [switch]$ShowTree
)

$ErrorActionPreference = 'Stop'

$suites = [ordered]@{
    primary = 'JSPrimary'
    expressions = 'JSExpressions'
    statements = 'JSStatements'
    functions = 'JSFunctions'
    parser = 'JSParser'
}
$selectedSuites = if ($Part -eq 'all') { $suites.Keys } elseif ($Part -ne 'ast') { $Part }
$repo = Split-Path -Parent $PSScriptRoot
$tests = $PSScriptRoot
$src = Join-Path $repo 'src'
$grammarDir = Join-Path $src 'grammar'
$bundledTool = Join-Path $repo 'lib\antlr-4.13.2-complete.jar'
$runtime = Join-Path $repo 'lib\antlr4-runtime-4.13.2.jar'

if ($env:ANTLR4_TOOL_JAR -and (Test-Path -LiteralPath $env:ANTLR4_TOOL_JAR -PathType Leaf)) {
    $toolClasspath = (Resolve-Path -LiteralPath $env:ANTLR4_TOOL_JAR).Path
} elseif (Test-Path -LiteralPath $bundledTool -PathType Leaf) {
    $toolClasspath = $bundledTool
} else {
    $pluginJar = Get-ChildItem -Path (Join-Path $env:APPDATA 'JetBrains\*\plugins\intellij-plugin-v4\lib\antlr4-4.13.2.jar') -ErrorAction SilentlyContinue |
        Sort-Object LastWriteTime -Descending | Select-Object -First 1
    if (-not $pluginJar) {
        throw 'ANTLR 4.13.2 tool not found. Set ANTLR4_TOOL_JAR or install the IntelliJ ANTLR v4 plugin.'
    }
    $toolClasspath = Join-Path $pluginJar.DirectoryName '*'
}

$work = Join-Path ([System.IO.Path]::GetTempPath()) ('JSCompiler-' + [guid]::NewGuid().ToString('N'))
$generated = Join-Path $work 'generated'
$classes = Join-Path $work 'classes'
New-Item -ItemType Directory -Path $generated, $classes | Out-Null
Write-Host "Build directory: $work"

& java -cp $toolClasspath org.antlr.v4.Tool -package generated -Werror -Xexact-output-dir -o $generated (Join-Path $grammarDir 'JSLexer.g4')
if ($LASTEXITCODE -ne 0) { throw 'Lexer generation failed.' }

$parserGrammars = 'JSParser.g4', 'JSPrimary.g4', 'JSExpressions.g4', 'JSStatements.g4', 'JSFunctions.g4', 'JSClasses.g4', 'JSModules.g4'
foreach ($grammar in $parserGrammars) {
    Copy-Item -LiteralPath (Join-Path $grammarDir $grammar) -Destination $generated
}
Push-Location $generated
try {
    & java -cp $toolClasspath org.antlr.v4.Tool -package generated -visitor -Werror -Xexact-output-dir -lib . -o . JSParser.g4
    if ($LASTEXITCODE -ne 0) { throw 'Parser generation failed.' }
} finally {
    Pop-Location
}

$sources = @(Get-ChildItem -LiteralPath $generated -Filter '*.java' -File | ForEach-Object FullName)
$sources += Join-Path $tests 'ParserTestRunner.java'
if ($Part -in 'all', 'ast') {
    $sources += Join-Path $tests 'NodeListTest.java'
}
foreach ($dir in 'app', 'ast', 'visitor') {
    $sources += Get-ChildItem -LiteralPath (Join-Path $src $dir) -Recurse -Filter '*.java' -File | ForEach-Object FullName
}
& javac -encoding UTF-8 -cp $runtime -d $classes $sources
if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }

$testClasspath = $classes + [System.IO.Path]::PathSeparator + $runtime
$totalPassed = 0
$totalFailed = 0
$unreportedSuites = 0
$exitCode = 0
$summary = foreach ($suite in $selectedSuites) {
    Write-Host "`nRunning $suite tests"
    $runnerArgs = @('generated.JSParser', 'prog', (Join-Path $tests $suites[$suite]))
    if ($ShowTree) { $runnerArgs += '--tree' }

    $output = @()
    & java -cp $testClasspath ParserTestRunner @runnerArgs | Tee-Object -Variable output | Out-Host
    if ($LASTEXITCODE -ne 0) { $exitCode = 1 }

    $lastLine = $output | Select-Object -Last 1
    if ($lastLine -match '^(\d+) passed, (\d+) failed$') {
        $passed = [int]$Matches[1]
        $failed = [int]$Matches[2]
        $totalPassed += $passed
        $totalFailed += $failed
        '{0,-12} {1,6} {2,6}' -f $suite, $passed, $failed
    } else {
        $unreportedSuites++
        $exitCode = 1
        '{0,-12} {1,6} {2,6}  No result' -f $suite, '-', '-'
    }
}

if ($Part -in 'all', 'parser') {
    $cliCases = [ordered]@{
        'hashbang_division' = @('Lexical Errors: 0', 'Syntax Errors: 0', ' / (exponentiationExpression')
        'syntax_error_position' = @('Syntax Errors: 1', 'Parser error at 2:5')
        'illegal_character' = @('Lexical Errors: 1', 'Lexical error at 1:9', 'Parsing stopped because of lexical errors.')
        'trailing_token' = @('Syntax Errors: 1', 'Parser error at 2:1', 'Parsing failed!')
    }

    # Strip case headers so the hashbang and diagnostic positions stay relative to each input.
    $source = Get-Content -LiteralPath (Join-Path $tests 'ParserMain\cases.js') -Raw -Encoding UTF8
    $parts = $source -split '(?m)^// case: (\w+)\r?\n'
    $inputs = @{}
    for ($i = 1; $i -lt $parts.Count; $i += 2) {
        $name = $parts[$i]
        if (-not $cliCases.Contains($name)) { throw "Missing ParserMain expectations for $name" }
        $inputs.Add($name, ($parts[$i + 1] -replace '\r?\n\z', ''))
    }

    $cliPassed = 0
    $cliFailed = 0
    Write-Host "`nRunning ParserMain tests"
    $fixture = Join-Path $work 'parser-main-input.js'
    foreach ($name in $cliCases.Keys) {
        if (-not $inputs.ContainsKey($name)) { throw "Missing ParserMain case $name" }
        $label = "cases.js :: $name"
        [System.IO.File]::WriteAllText($fixture, $inputs[$name])
        $output = (& java -cp $testClasspath app.ParserMain $fixture) -join "`n"
        $missing = @($cliCases[$name] | Where-Object { -not $output.Contains($_) })
        $printedSuccessForInvalidInput = $name -in 'syntax_error_position', 'illegal_character', 'trailing_token' -and
            $output.Contains('Parsing completed successfully!')
        if ($LASTEXITCODE -eq 0 -and $missing.Count -eq 0 -and -not $printedSuccessForInvalidInput) {
            Write-Host "PASS  $label"
            $cliPassed++
        } else {
            Write-Host "FAIL  $label"
            Write-Host $output
            $cliFailed++
            $exitCode = 1
        }
    }

    $totalPassed += $cliPassed
    $totalFailed += $cliFailed
    $summary = @($summary) + ('{0,-12} {1,6} {2,6}' -f 'ParserMain', $cliPassed, $cliFailed)
}

if ($Part -in 'all', 'ast') {
    & java -cp $testClasspath NodeListTest
    if ($LASTEXITCODE -ne 0) { throw 'NodeList test failed.' }
    $totalPassed++
    $summary = @($summary) + ('{0,-12} {1,6} {2,6}' -f 'NodeList', 1, 0)
    $astPassed = 0
    $astFailed = 0
    $cases = @(Get-ChildItem -LiteralPath (Join-Path $tests 'ast') -File -Filter '*.js')
    if (!$cases.Count) { throw 'No AST cases found.' }
    foreach ($case in $cases) {
        $reference = [IO.Path]::ChangeExtension($case.FullName, 'ast.txt')
        $expected = (Get-Content -LiteralPath $reference -Encoding UTF8) -join "`n"
        $actual = (& java -cp $testClasspath app.ASTMain $case.FullName) -join "`n"
        if ($LASTEXITCODE -eq 0 -and $actual -and $actual -ceq $expected -and
                $actual -notmatch '(?m)^\s*(?:\w+: )?TodoNode \[') {
            Write-Host "PASS  $($case.Name)"
            $astPassed++
        } else {
            Write-Host "FAIL  $($case.Name) (expected $reference)"
            Write-Host $actual
            $astFailed++
            $exitCode = 1
        }
    }
    $totalPassed += $astPassed
    $totalFailed += $astFailed
    $summary = @($summary) + ('{0,-12} {1,6} {2,6}' -f 'ASTMain', $astPassed, $astFailed)
}

Write-Host "`nTest summary"
Write-Host ('{0,-12} {1,6} {2,6}' -f 'Suite', 'Passed', 'Failed')
foreach ($line in $summary) { Write-Host $line }
Write-Host ('{0,-12} {1,6} {2,6}' -f 'Total', $totalPassed, $totalFailed)
if ($unreportedSuites) { Write-Host "Suites without results: $unreportedSuites" }
exit $exitCode
