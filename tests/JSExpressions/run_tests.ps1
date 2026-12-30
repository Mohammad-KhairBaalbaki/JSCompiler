# usage: powershell -ExecutionPolicy Bypass -File tests\JSExpressions\run_tests.ps1 [-Mode probe|root] [-ShowTree]
param(
    [ValidateSet('probe', 'root')]
    [string]$Mode = 'probe',
    [switch]$ShowTree
)
$ErrorActionPreference = 'Stop'

$repo      = (Resolve-Path (Join-Path $PSScriptRoot '..\..')).Path
$tests = Join-Path $repo 'tests\JSExpressions'
$runnerDir = $PSScriptRoot
$src       = Join-Path $repo 'src\grammar'
$runtime   = Join-Path $repo 'lib\antlr4-runtime-4.13.2.jar'

if ($env:ANTLR4_TOOL_JAR -and (Test-Path -LiteralPath $env:ANTLR4_TOOL_JAR)) {
    $toolCp = (Resolve-Path -LiteralPath $env:ANTLR4_TOOL_JAR).Path
} elseif (Test-Path -LiteralPath (Join-Path $repo 'lib\antlr-4.13.2-complete.jar')) {
    $toolCp = Join-Path $repo 'lib\antlr-4.13.2-complete.jar'
} else {
    $pluginJar = Get-ChildItem -Path (Join-Path $env:APPDATA 'JetBrains\*\plugins\intellij-plugin-v4\lib\antlr4-4.13.2.jar') -ErrorAction SilentlyContinue |
        Sort-Object LastWriteTime -Descending | Select-Object -First 1
    if (-not $pluginJar) {
        throw 'ANTLR 4.13.2 tool not found: install the IntelliJ "ANTLR v4" plugin or set $env:ANTLR4_TOOL_JAR'
    }
    $toolCp = Join-Path $pluginJar.DirectoryName '*'
}

$work    = Join-Path $env:TEMP ('JSCompiler-parser\m2\{0}-{1}' -f $Mode, (Get-Date -Format 'yyyyMMdd-HHmmss'))
$gen     = Join-Path $work 'gen'
$classes = Join-Path $work 'classes'
New-Item -ItemType Directory -Path $gen, $classes -Force | Out-Null
Write-Host "Work folder: $work"

& java -cp $toolCp org.antlr.v4.Tool -package generated -Werror -Xexact-output-dir -o $gen (Join-Path $src 'JSLexer.g4')
if ($LASTEXITCODE) { throw 'Lexer generation failed' }

# Both focused entry points need the shared rules and Java checks in JSParser.
Copy-Item -Path (Join-Path $src 'JS*.g4') -Destination $gen
if ($Mode -eq 'probe') {
    $probe = @'
parser grammar M2Probe;
options { tokenVocab = JSLexer; }
import JSParser;
testProgram : program ;
'@
    Set-Content -LiteralPath (Join-Path $gen 'M2Probe.g4') -Value $probe -Encoding ASCII
    $grammar = 'M2Probe.g4'; $parserClass = 'generated.M2Probe'; $rule = 'testProgram'
} else {
    $grammar = 'JSParser.g4'; $parserClass = 'generated.JSParser'; $rule = 'program'
}

Push-Location $gen
try {
    & java -cp $toolCp org.antlr.v4.Tool -package generated -visitor -Werror -Xexact-output-dir -lib . -o . $grammar
    if ($LASTEXITCODE) { throw 'Parser generation failed' }
} finally {
    Pop-Location
}

$sources = @(Get-ChildItem -LiteralPath $gen -Filter '*.java' -File | ForEach-Object { $_.FullName })
$sources += (Join-Path $runnerDir 'ExpressionTestRunner.java')
& javac -encoding UTF-8 -nowarn -cp $runtime -d $classes $sources
if ($LASTEXITCODE) { throw 'Compilation failed' }

$runArgs = @($parserClass, $rule, $tests)
if ($ShowTree) { $runArgs += '--tree' }
& java -cp "$classes;$runtime" ExpressionTestRunner $runArgs
exit $LASTEXITCODE
