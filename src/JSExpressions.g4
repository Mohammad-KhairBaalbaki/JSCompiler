parser grammar JSExpressions;

// Member Access And Indexing (user.profile[0].name.toUpperCase())
memberExpression
    : primary
    | NEW memberExpression arguments?
    | memberExpression DOT propertyName
    | memberExpression OPEN_BRACKET expression CLOSE_BRACKET
    | memberExpression arguments
    ;


//Update operators (++x , x++)
updateExpression
    : memberExpression
    | (INCREMENT | DECREMENT) updateTarget
    | updateTarget (INCREMENT | DECREMENT)
    ;

// Unary operators (!x, -x, +x, ~x, typeOf x, void x, delete x.name)
unaryExpression
    : updateExpression
    | (DELETE | VOID | TYPEOF | PLUS | MINUS | BIT_NOT | LOGICAL_NOT) unaryExpression
    | awaitExpression
    ;

// Exponentiation (x ** y)
exponentiationExpression
    : unaryExpression
    | updateExpression POW exponentiationExpression
    ;

// Multiplicative operators (*, /, %)
multiplicativeExpression
    : multiplicativeExpression (MUL | DIV | MOD) exponentiationExpression
    | exponentiationExpression
    ;

// Additive operators (+, -)
additiveExpression
    : additiveExpression (PLUS | MINUS) multiplicativeExpression
    | multiplicativeExpression
    ;

// Shift operators (>>, <<, >>>)
shiftExpression
    : shiftExpression (LEFT_SHIFT | RIGHT_SHIFT | URSHIFT) additiveExpression
    | additiveExpression
    ;

// Relational operators (>, <, <=, >=, , )
relationalExpression
    : relationalExpression (LT | GT | LTE | GTE | IN | INSTANCEOF) shiftExpression
    | shiftExpression
    ;

// Equality experssion (==, !=, ===, !==)
equalityExpression
    : equalityExpression (EQ | NEQ | STRICT_EQ | STRICT_NEQ) relationalExpression
    | relationalExpression
    ;

// Bitwise AND (&)
bitwiseANDExpression
    : bitwiseANDExpression BIT_AND equalityExpression
    | equalityExpression
    ;

// Bitwise XOR (^)
bitwiseXORExpression
    : bitwiseXORExpression BIT_XOR bitwiseANDExpression
    | bitwiseANDExpression
    ;

// Bitwise OR (|)
bitwiseORExpression
    : bitwiseORExpression BIT_OR bitwiseXORExpression
    | bitwiseXORExpression
    ;

// Logical AND (&&)
logicalANDExpression
    : logicalANDExpression LOGICAL_AND bitwiseORExpression
    | bitwiseORExpression
    ;

// logical OR (||)
logicalORExpression
    : logicalORExpression LOGICAL_OR logicalANDExpression
    | logicalANDExpression
    ;

// Nullish Coalescing (??)
coalesceExpression
    : coalesceExpression NULLISH bitwiseORExpression
    | bitwiseORExpression
    ;

// Short Circuit Expressions
shortCircuitExpression
    : logicalORExpression
    | coalesceExpression
    ;


// General left-hand-side expression
leftHandSideExpression
    : memberExpression
    ;

// Valid assignment targets
assignmentTarget
    : IDENTIFIER
    | IDENTIFIER
      (arguments
      | DOT propertyName
      | OPEN_BRACKET expression CLOSE_BRACKET)*
      (DOT propertyName
      | OPEN_BRACKET expression CLOSE_BRACKET)
    ;

// Valid update targets (++x, x++, obj.value++, arr[0]--)
updateTarget
    : assignmentTarget
    ;

// Conditional Expression
//(condition ? expressionIfTrue : expressionIfFalse)
conditionalExpression
    : shortCircuitExpression
      (QUESTION assignmentExpression COLON assignmentExpression)?
    ;

// assignment
assignmentExpression
    : conditionalExpression
    | assignmentTarget assignmentOperator assignmentExpression
    | arrowFunction
    | yieldExpression
    ;

//(=, +=,-=, *=, /=, %=, ..........)
assignmentOperator
    : ASSIGN
    | PLUS_ASSIGN
    | MINUS_ASSIGN
    | MUL_ASSIGN
    | DIV_ASSIGN
    | MOD_ASSIGN
    | AND_BIT_ASSIGN
    | OR_BIT_ASSIGN
    | XOR_ASSIGN
    | LEFT_SHIFT_ASSIGN
    | RIGHT_SHIFT_ASSIGN
    | URSHIFT_ASSIGN
    | POW_ASSIGN
    | NULLISH_ASSIGN
    | AND_ASSIGN
    | OR_ASSIGN
    ;


// Await expression
awaitExpression
    : AWAIT unaryExpression
    ;

// Yield expression
yieldExpression
    : YIELD MUL assignmentExpression
    | YIELD assignmentExpression
    | YIELD
    ;


//-------------------------------------------------------
expression
    : assignmentExpression
    ;
