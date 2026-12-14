
parser grammar JSStatements;

statement
    : block
    | variableDeclaration statementEnd
    | functionDeclaration
    | ifStatement
    | forStatement
    | whileStatement
    | doWhileStatement
    | returnStatement
    | breakStatement
    | continueStatement
    | emptyStatement
    | expressionStatement
    ;

block
    : OPEN_BRACE statement* CLOSE_BRACE
    ;

statementEnd
    : SEMICOLON
    ;

emptyStatement
    : SEMICOLON
    ;

expressionStatement
    : {_input.LA(1) != OPEN_BRACE
       && _input.LA(1) != FUNCTION
       && _input.LA(1) != CLASS
       && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)}?
      expression statementEnd
    ;

ifStatement
    : IF OPEN_PAREN expression CLOSE_PAREN statement (ELSE statement)?
    ;

forStatement
    : FOR OPEN_PAREN forInit? SEMICOLON expression? SEMICOLON expression? CLOSE_PAREN statement
    ;

forInit
    : variableDeclaration
    | expression
    ;

whileStatement
    : WHILE OPEN_PAREN expression CLOSE_PAREN statement
    ;

doWhileStatement
    : DO statement WHILE OPEN_PAREN expression CLOSE_PAREN statementEnd
    ;

returnStatement
    : RETURN expression? statementEnd
    ;

breakStatement
    : BREAK statementEnd
    ;

continueStatement
    : CONTINUE statementEnd
    ;
