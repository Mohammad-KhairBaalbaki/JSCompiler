
parser grammar JSParser;

options {
    tokenVocab = JSLexer;
}

import JSPrimary, JSExpressions, JSStatements, JSFunctions;

// Entry point
program
    : statement* EOF
    ;

// Variable declarations
variableDeclaration
    : (LET | CONST | VAR) IDENTIFIER
      (ASSIGN expression)?
      SEMICOLON
    ;
