parser grammar JSExpressions;

// Member Access And Indexing (user.profile[0].name.toUpperCase())
memberExpression
    : primaryExpression
    | memberExpression DOT propertyName
    | memberExpression OPEN_BRACKET expression CLOSE_BRACKET
    | memberExpression OPEN_PAREN arguments CLOSE_PAREN
    ;


//Update operators (++x , x++)
updateExpression
    : (INCREMENT | DECREMENT) memberExpression
    | memberExpression (INCREMENT | DECREMENT)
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

// Nullish coalescing (??)
nullishCoalescingExpression
    : nullishCoalescingExpression NULLISH logicalORExpression
    | logicalORExpression
    ;


leftHandSideExpression
    : memberExpression
    ;

// Conditional Expression
//(condition ? expressionIfTrue : expressionIfFalse)
conditionalExpression
    : nullishCoalescingExpression
      (QUESTION assignmentExpression COLON assignmentExpression)?
    ;

// assignment
assignmentExpression
    : conditionalExpression
    | leftHandSideExpression assignmentOperator assignmentExpression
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
    : YIELD assignmentExpression
    | YIELD
    ;


//-------------------------------------------------------
expression
    : assignmentExpression
    ;