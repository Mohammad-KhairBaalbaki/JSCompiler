
parser grammar JSFunctions;

// Function parameters
parameters
    : OPEN_PAREN (IDENTIFIER (COMMA IDENTIFIER)*)? CLOSE_PAREN
    ;

// Function declaration
functionDeclaration
    : (FUNCTION | ASYNC FUNCTION | FUNCTION MUL)
      IDENTIFIER parameters block
    ;
// Function expression
functionExpression
    : (FUNCTION | ASYNC FUNCTION | FUNCTION MUL)
      IDENTIFIER? parameters block
    ;