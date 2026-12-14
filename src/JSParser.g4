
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
    : (LET | VAR) variableDeclarator (COMMA variableDeclarator)*
    | CONST constDeclarator (COMMA constDeclarator)*
    ;

variableDeclarator
    : IDENTIFIER (ASSIGN expression)?
    ;

constDeclarator
    : IDENTIFIER ASSIGN expression
    ;
