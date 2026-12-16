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
$src       = Join-Path $repo 'src'
$runtime   = Join-Path $repo 'lib\antlr4-runtime-4.13.2.jar'

if ($env:ANTLR4_TOOL_JAR -and (Test-Path -LiteralPath $env:ANTLR4_TOOL_JAR)) {
    $toolCp = $env:ANTLR4_TOOL_JAR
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

& java -cp $toolCp org.antlr.v4.Tool -Werror -Xexact-output-dir -o $gen (Join-Path $src 'JSLexer.g4')
if ($LASTEXITCODE) { throw 'Lexer generation failed' }

if ($Mode -eq 'probe') {
    Copy-Item -LiteralPath (Join-Path $src 'JSExpressions.g4') -Destination $gen
    $probe = @'
parser grammar M2Probe;
options { tokenVocab = JSLexer; }
import JSExpressions;

testProgram : testStatement* EOF ;
testStatement
    : expression SEMICOLON
    | (VAR | LET | CONST) IDENTIFIER (ASSIGN expression)? SEMICOLON
    ;

primaryExpression
    : IDENTIFIER | INTEGER | FLOAT | DOUBLE_STRING | SINGLE_STRING
    | TRUE | FALSE | NULL_LITERAL
    | OPEN_PAREN expression CLOSE_PAREN
    ;
propertyName : IDENTIFIER ;
arguments    : OPEN_PAREN (expression (COMMA expression)*)? CLOSE_PAREN ;
'@
    Set-Content -LiteralPath (Join-Path $gen 'M2Probe.g4') -Value $probe -Encoding ASCII
    $grammar = 'M2Probe.g4'; $parserClass = 'M2Probe'; $rule = 'testProgram'
} else {
    foreach ($g in 'JSParser.g4', 'JSPrimary.g4', 'JSExpressions.g4', 'JSStatements.g4', 'JSFunctions.g4') {
        Copy-Item -LiteralPath (Join-Path $src $g) -Destination $gen
    }
    $grammar = 'JSParser.g4'; $parserClass = 'JSParser'; $rule = 'program'
}

Push-Location $gen
try {
    & java -cp $toolCp org.antlr.v4.Tool -Werror -Xexact-output-dir -lib . -o . $grammar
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
