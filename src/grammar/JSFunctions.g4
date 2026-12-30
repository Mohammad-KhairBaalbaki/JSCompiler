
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
    : bindingTarget (ASSIGN assignmentExpression)?
    ;

// Rest parameter must be last
restParameter
    : ELLIPSIS bindingTarget
    ;

// Function declaration
functionDeclaration
    : (ASYNC {!lineBreak()}?)? FUNCTION MUL?
      identifier parameters block
    ;
// Function expression
functionExpression
    : (ASYNC {!lineBreak()}?)? FUNCTION MUL?
      identifier? parameters block
    ;

// Arrow Function
arrowFunction
    : (ASYNC {!lineBreak()}?)? (identifier | parameters) {!lineBreak()}? ARROW
      (block | {_input.LA(1) != OPEN_BRACE}? assignmentExpression)
    ;
