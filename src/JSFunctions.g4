
parser grammar JSFunctions;

// Function parameters
parameters
    : OPEN_PAREN (
        parameter (COMMA parameter)* (COMMA restParameter | COMMA)?
        | restParameter
      )? CLOSE_PAREN
    ;

// Normal parameter with optional default value
parameter
    : IDENTIFIER (ASSIGN assignmentExpression)?
    ;

// Rest parameter must be last
restParameter
    : ELLIPSIS IDENTIFIER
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

// Arrow Function
arrowFunction
    : (IDENTIFIER | parameters) ARROW
      (block | {_input.LA(1) != OPEN_BRACE}? assignmentExpression)
    ;
