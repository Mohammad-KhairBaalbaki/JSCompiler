parser grammar JSExpressions;

expression
    : primaryExpression
    | expression (MUL | DIV) expression
    | expression (PLUS | MINUS) expression
    | <assoc=right> expression ASSIGN expression
    ;

memberExpression
    : primaryExpression
    | memberExpression DOT propertyName
    | memberExpression OPEN_BRACKET expression CLOSE_BRACKET
    ;

updateExpression
    : (INCREMENT | DECREMENT) memberExpression
    | memberExpression (INCREMENT | DECREMENT)
    ;

unaryExpression
    : updateExpression
    | (DELETE | VOID | TYPEOF | PLUS | MINUS | BIT_NOT | LOGICAL_NOT) unaryExpression
    ;

exponentiationExpression
    : unaryExpression
    | updateExpression POW exponentiationExpression
    ;

multiplicativeExpression
    : multiplicativeExpression (MUL | DIV | MOD) exponentiationExpression
    | exponentiationExpression
    ;

additiveExpression
    : additiveExpression (PLUS | MINUS) multiplicativeExpression
    | multiplicativeExpression
    ;