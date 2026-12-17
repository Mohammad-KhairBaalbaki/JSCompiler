
parser grammar JSStatements;

statement
    : block
    | {if (_input.LA(1) != VAR) checkDeclaration();} variableDeclaration statementEnd
    | {checkDeclaration();} classDeclaration
    | labelledStatement
    | THROW {!lineBreak()}? expression statementEnd
    | DEBUGGER statementEnd
    | forEachStatement
    | functionDeclaration
    | ifStatement
    | switchStatement
    | tryStatement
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
    | {_input.LA(1) == EOF || _input.LA(1) == CLOSE_BRACE || lineBreak()}?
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

switchStatement
    : SWITCH OPEN_PAREN expression CLOSE_PAREN
      OPEN_BRACE caseClause* (defaultClause caseClause*)? CLOSE_BRACE
    ;

caseClause
    : CASE expression COLON statement*
    ;

defaultClause
    : DEFAULT COLON statement*
    ;

tryStatement
    : TRY block (catchClause finallyClause? | finallyClause)
    ;

catchClause
    : CATCH (OPEN_PAREN bindingTarget CLOSE_PAREN)? block
    ;

finallyClause
    : FINALLY block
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
    : RETURN {checkFunction($RETURN);} ({!lineBreak()}? expression)? statementEnd
    ;

breakStatement
    : BREAK ({!lineBreak()}? identifier)? {checkJump($BREAK, $identifier.text);} statementEnd
    ;

continueStatement
    : CONTINUE ({!lineBreak()}? identifier)? {checkJump($CONTINUE, $identifier.text);} statementEnd
    ;

labelledStatement
    : identifier COLON statement
    ;

forEachStatement
    : FOR OPEN_PAREN iterationTarget (OF assignmentExpression | IN expression) CLOSE_PAREN statement
    | FOR AWAIT {checkFunction($AWAIT);} OPEN_PAREN iterationTarget OF assignmentExpression CLOSE_PAREN statement
    ;

iterationTarget
    : (VAR | LET | CONST) bindingTarget | assignmentTarget | bindingPattern
    ;
