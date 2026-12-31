parser grammar JSExpressions;

// Member Access And Indexing (user.profile[0].name.toUpperCase())
memberExpression
    : primary                                                  # MemberPrimaryNode
    | NEW newExpressionTarget arguments?                       # NewExpressionNode
    | memberExpression DOT (propertyName | PRIVATE_IDENTIFIER) # MemberAccessNode
    | memberExpression OPTIONAL_CHAIN (propertyName | OPEN_BRACKET expression CLOSE_BRACKET | arguments)
                                                               # OptionalMemberExpressionNode
    | memberExpression templateLiteral                         # TaggedTemplateNode
    | memberExpression OPEN_BRACKET expression CLOSE_BRACKET   # ComputedMemberExpressionNode
    | memberExpression arguments                               # CallExpressionNode
    ;

newExpressionTarget
    : primary                                                  # NewTargetPrimaryNode
    | newExpressionTarget DOT (propertyName | PRIVATE_IDENTIFIER)
                                                               # NewTargetMemberNode
    | newExpressionTarget OPEN_BRACKET expression CLOSE_BRACKET
                                                               # NewTargetComputedNode
    ;

//Update operators (++x , x++)
updateExpression
    : memberExpression                                      # UpdatePassNode
    | (INCREMENT | DECREMENT) updateTarget                  # PrefixUpdateNode
    | updateTarget {!lineBreak()}? (INCREMENT | DECREMENT)  # PostfixUpdateNode
    ;

// Unary operators (!x, -x, +x, ~x, typeOf x, void x, delete x.name)
unaryExpression
    : updateExpression
        # UnaryPassNode
    | op=(DELETE | VOID | TYPEOF | PLUS | MINUS | BIT_NOT | LOGICAL_NOT) unaryExpression
        # UnaryOperatorNode
    | awaitExpression
        # AwaitPassNode
    ;

// Exponentiation (x ** y)
exponentiationExpression
    : unaryExpression                                 # ExponentiationPassNode
    | updateExpression POW exponentiationExpression   # ExponentiationNode
    ;

// Multiplicative operators (*, /, %)
multiplicativeExpression
    : multiplicativeExpression op=(MUL | DIV | MOD) exponentiationExpression # MultiplicativeNode
    | exponentiationExpression # MultiplicativePassNode
    ;

// Additive operators (+, -)
additiveExpression
    : additiveExpression op=(PLUS | MINUS) multiplicativeExpression  #AddNode
    | multiplicativeExpression                                       #AddPassNode
    ;

// Shift operators (>>, <<, >>>)
shiftExpression
    : shiftExpression op=(LEFT_SHIFT | RIGHT_SHIFT | URSHIFT) additiveExpression # ShiftNode
    | additiveExpression # ShiftPassNode
    ;

// Relational operators (>, <, <=, >=, , )
relationalExpression
    : relationalExpression op=(LT | GT | LTE | GTE | IN | INSTANCEOF) shiftExpression # RelationalNode
    | shiftExpression # RelationalPassNode
    ;

// Equality experssion (==, !=, ===, !==)
equalityExpression
    : equalityExpression op=(EQ | NEQ | STRICT_EQ | STRICT_NEQ) relationalExpression # EqualityNode
    | relationalExpression # EqualityPassNode
    ;

// Bitwise AND (&)
bitwiseANDExpression
    : bitwiseANDExpression op=BIT_AND equalityExpression # BitwiseAndNode
    | equalityExpression # BitwiseAndPassNode
    ;

// Bitwise XOR (^)
bitwiseXORExpression
    : bitwiseXORExpression op=BIT_XOR bitwiseANDExpression # BitwiseXorNode
    | bitwiseANDExpression # BitwiseXorPassNode
    ;

// Bitwise OR (|)
bitwiseORExpression
    : bitwiseORExpression op=BIT_OR bitwiseXORExpression # BitwiseOrNode
    | bitwiseXORExpression # BitwiseOrPassNode
    ;

// Logical AND (&&)
logicalANDExpression
    : logicalANDExpression op=LOGICAL_AND bitwiseORExpression # LogicalAndNode
    | bitwiseORExpression                                  # LogicalAndPassNode
    ;

// logical OR (||)
logicalORExpression
    : logicalORExpression op=LOGICAL_OR logicalANDExpression # LogicalOrNode
    | logicalANDExpression                                  # LogicalOrPassNode
    ;

// Nullish Coalescing (??)
coalesceExpression
    : bitwiseORExpression (NULLISH bitwiseORExpression)+ # CoalesceNode
    ;
// Short Circuit Expressions
shortCircuitExpression
    : coalesceExpression  # CoalesceShortCircuitPassNode
    | logicalORExpression # LogicalOrShortCircuitPassNode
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
          ParserRuleContext base = $ctx.memberExpression();

          while (base != null) {
              if (base.getToken(OPTIONAL_CHAIN, 0) != null) {
                  notifyErrorListeners(
                      base.getStart(),
                      "Invalid optional chain assignment",
                      null
                  );
                  break;
              }

              ParserRuleContext nestedBase = null;

              for (int i = 0; i < base.getChildCount(); i++) {
                  if (base.getChild(i) instanceof MemberExpressionContext) {
                      nestedBase = (MemberExpressionContext) base.getChild(i);
                      break;
                  }
              }

              base = nestedBase;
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
      (QUESTION assignmentExpression COLON assignmentExpression)?  # ConditionalNode
    ;

// assignment
assignmentExpression
    : arrowFunction                                              # ArrowFunctionPassNode
    | assignmentTarget assignmentOperator assignmentExpression   # AssignmentNode
    | bindingPattern ASSIGN assignmentExpression                 # DestructuringAssignmentNode
    | conditionalExpression                                      # ConditionalPassNode
    | yieldExpression                                            # YieldPassNode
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
