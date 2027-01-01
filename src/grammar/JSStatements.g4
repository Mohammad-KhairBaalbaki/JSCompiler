
parser grammar JSStatements;

statement
    : block                                            # BlockPassNode
    | {if (_input.LA(1) != VAR) checkDeclaration();} variableDeclaration statementEnd # VariableStatementNode
    | {checkDeclaration();} classDeclaration           # ClassDeclarationPassNode
    | labelledStatement                                # LabeledStatementPassNode
    | THROW {!lineBreak()}? expression statementEnd    # ThrowStatementNode
    | DEBUGGER statementEnd                            # DebuggerStatementNode
    | forEachStatement                                 # ForEachStatementPassNode
    | functionDeclaration                              # FunctionDeclarationPassNode
    | ifStatement                                      # IfStatementPassNode
    | switchStatement                                  # SwitchStatementPassNode
    | tryStatement                                     # TryStatementPassNode
    | forStatement                                     # ForStatementPassNode
    | whileStatement                                   # WhileStatementPassNode
    | doWhileStatement                                 # DoWhileStatementPassNode
    | returnStatement                                  # ReturnStatementPassNode
    | breakStatement                                   # BreakStatementPassNode
    | continueStatement                                # ContinueStatementPassNode
    | emptyStatement                                   # EmptyStatementPassNode
    | expressionStatement                              # ExpressionStatementPassNode
    ;

block
    : OPEN_BRACE statement* CLOSE_BRACE                # BlockStatementNode
    ;

statementEnd
    : SEMICOLON                                        # SemicolonEndNode
    | {_input.LA(1) == EOF || _input.LA(1) == CLOSE_BRACE || lineBreak()}? # AutomaticEndNode
    ;

emptyStatement
    : SEMICOLON                                        # EmptyStatementNode
    ;

expressionStatement
    : {_input.LA(1) != OPEN_BRACE
       && _input.LA(1) != FUNCTION
       && _input.LA(1) != CLASS
       && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)}?
      expression statementEnd                          # ExpressionStatementNode
    ;

ifStatement
    : IF OPEN_PAREN expression CLOSE_PAREN statement (ELSE statement)? # IfStatementNode
    ;

switchStatement
    : SWITCH OPEN_PAREN expression CLOSE_PAREN
      OPEN_BRACE caseClause* (defaultClause caseClause*)? CLOSE_BRACE # SwitchStatementNode
    ;

caseClause
    : CASE expression COLON statement*                 # SwitchCaseNode
    ;

defaultClause
    : DEFAULT COLON statement*                         # DefaultCaseNode
    ;

tryStatement
    : TRY block (catchClause finallyClause? | finallyClause) # TryStatementNode
    ;

catchClause
    : CATCH (OPEN_PAREN bindingTarget CLOSE_PAREN)? block # CatchClauseNode
    ;

finallyClause
    : FINALLY block                                    # FinallyClauseNode
    ;

forStatement
    : FOR OPEN_PAREN forInit? SEMICOLON test=expression? SEMICOLON update=expression? CLOSE_PAREN statement # ForStatementNode
    ;

forInit
    : variableDeclaration                              # ForInitDeclarationNode
    | expression                                       # ForInitExpressionNode
    ;

whileStatement
    : WHILE OPEN_PAREN expression CLOSE_PAREN statement # WhileStatementNode
    ;

doWhileStatement
    : DO statement WHILE OPEN_PAREN expression CLOSE_PAREN statementEnd # DoWhileStatementNode
    ;

returnStatement
    : RETURN {checkFunction($RETURN);} ({!lineBreak()}? expression)? statementEnd # ReturnStatementNode
    ;

breakStatement
    : BREAK ({!lineBreak()}? identifier)? {checkJump($BREAK, $identifier.text);} statementEnd # BreakStatementNode
    ;

continueStatement
    : CONTINUE ({!lineBreak()}? identifier)? {checkJump($CONTINUE, $identifier.text);} statementEnd # ContinueStatementNode
    ;

labelledStatement
    : identifier COLON statement                       # LabeledStatementNode
    ;

forEachStatement
    : FOR OPEN_PAREN iterationTarget (OF assignmentExpression | IN expression) CLOSE_PAREN statement # ForEachStatementNode
    | FOR AWAIT {checkFunction($AWAIT);} OPEN_PAREN iterationTarget OF assignmentExpression CLOSE_PAREN statement # ForAwaitStatementNode
    ;

iterationTarget
    : (VAR | LET | CONST) bindingTarget                # ForEachDeclarationNode
    | assignmentTarget                                 # ForEachTargetNode
    | bindingPattern                                   # ForEachPatternNode
    ;
