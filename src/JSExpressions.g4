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

