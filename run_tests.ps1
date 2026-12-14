param(
    [ValidateSet('all', 'primary', 'expressions', 'statements', 'functions', 'parser')]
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
$selectedSuites = if ($Part -eq 'all') { $suites.Keys } else { $Part }
$tests = Join-Path $PSScriptRoot 'tests'
$src = Join-Path $PSScriptRoot 'src'
$runtime = Join-Path $PSScriptRoot 'lib\antlr4-runtime-4.13.2.jar'

if ($env:ANTLR4_TOOL_JAR -and (Test-Path -LiteralPath $env:ANTLR4_TOOL_JAR -PathType Leaf)) {
    $toolClasspath = (Resolve-Path -LiteralPath $env:ANTLR4_TOOL_JAR).Path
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

& java -cp $toolClasspath org.antlr.v4.Tool -Werror -Xexact-output-dir -o $generated (Join-Path $src 'JSLexer.g4')
if ($LASTEXITCODE -ne 0) { throw 'Lexer generation failed.' }

$parserGrammars = 'JSParser.g4', 'JSPrimary.g4', 'JSExpressions.g4', 'JSStatements.g4', 'JSFunctions.g4'
foreach ($grammar in $parserGrammars) {
    Copy-Item -LiteralPath (Join-Path $src $grammar) -Destination $generated
}
Push-Location $generated
try {
    & java -cp $toolClasspath org.antlr.v4.Tool -Werror -Xexact-output-dir -lib . -o . JSParser.g4
    if ($LASTEXITCODE -ne 0) { throw 'Parser generation failed.' }
} finally {
    Pop-Location
}

$sources = @(Get-ChildItem -LiteralPath $generated -Filter '*.java' -File | ForEach-Object FullName)
$sources += Join-Path $tests 'JSStatements\StatementTestRunner.java'
& javac -encoding UTF-8 -cp $runtime -d $classes $sources
if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }

$testClasspath = $classes + [System.IO.Path]::PathSeparator + $runtime
$totalPassed = 0
$totalFailed = 0
$unreportedSuites = 0
$exitCode = 0
$summary = foreach ($suite in $selectedSuites) {
    Write-Host "`nRunning $suite tests"
    $runnerArgs = @('JSParser', 'program', (Join-Path $tests $suites[$suite]))
    if ($ShowTree) { $runnerArgs += '--tree' }

    $output = @()
    & java -cp $testClasspath StatementTestRunner @runnerArgs | Tee-Object -Variable output | Out-Host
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

Write-Host "`nTest summary"
Write-Host ('{0,-12} {1,6} {2,6}' -f 'Suite', 'Passed', 'Failed')
foreach ($line in $summary) { Write-Host $line }
Write-Host ('{0,-12} {1,6} {2,6}' -f 'Total', $totalPassed, $totalFailed)
if ($unreportedSuites) { Write-Host "Suites without results: $unreportedSuites" }
exit $exitCode
