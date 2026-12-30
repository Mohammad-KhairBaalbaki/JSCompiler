parser grammar JSExpressions;

// Member Access And Indexing (user.profile[0].name.toUpperCase())
memberExpression
    : primary
    | NEW memberExpression arguments?
    | memberExpression DOT (propertyName | PRIVATE_IDENTIFIER)
    | memberExpression OPTIONAL_CHAIN (propertyName | OPEN_BRACKET expression CLOSE_BRACKET | arguments)
    | memberExpression templateLiteral
    | memberExpression OPEN_BRACKET expression CLOSE_BRACKET
    | memberExpression arguments
    ;


//Update operators (++x , x++)
updateExpression
    : memberExpression
    | (INCREMENT | DECREMENT) updateTarget
    | updateTarget {!lineBreak()}? (INCREMENT | DECREMENT)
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
    : bitwiseORExpression (NULLISH bitwiseORExpression)+
    ;

// Short Circuit Expressions
shortCircuitExpression
    : coalesceExpression
    | logicalORExpression
    ;


// General left-hand-side expression
leftHandSideExpression
    : memberExpression
    ;

// Valid assignment targets
assignmentTarget
    : identifier
    | OPEN_PAREN assignmentTarget CLOSE_PAREN
    | memberExpression (DOT (propertyName | PRIVATE_IDENTIFIER) | OPEN_BRACKET expression CLOSE_BRACKET)
      {
          for (MemberExpressionContext base = $ctx.memberExpression(); base != null; base = base.memberExpression()) {
              if (base.OPTIONAL_CHAIN() != null) {
                  notifyErrorListeners(base.start, "Invalid optional chain assignment", null);
                  break;
              }
          }
      }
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
    : arrowFunction
    | assignmentTarget assignmentOperator assignmentExpression
    | bindingPattern ASSIGN assignmentExpression
    | conditionalExpression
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
    : AWAIT {checkFunction($AWAIT);} unaryExpression
    ;

// Yield expression
yieldExpression
    : YIELD {checkFunction($YIELD);} ({!lineBreak()}? MUL? assignmentExpression)?
    ;


//-------------------------------------------------------
expression
    : assignmentExpression (COMMA assignmentExpression)*
    ;
