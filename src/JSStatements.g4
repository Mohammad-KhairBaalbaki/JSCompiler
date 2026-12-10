
parser grammar JSStatements;

statement
    : variableDeclaration
    | functionDeclaration
    | expression SEMICOLON
    | block
    ;

block
    : OPEN_BRACE statement* CLOSE_BRACE
    ;
