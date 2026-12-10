
parser grammar JSPrimary;

primaryExpression
    : IDENTIFIER
    | INTEGER
    | FLOAT
    | DOUBLE_STRING
    | SINGLE_STRING
    | TRUE
    | FALSE
    | NULL_LITERAL
    | OPEN_PAREN expression CLOSE_PAREN
    ;
