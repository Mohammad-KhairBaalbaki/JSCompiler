
parser grammar JSFunctions;

functionDeclaration
    : FUNCTION IDENTIFIER
      OPEN_PAREN CLOSE_PAREN
      block
    ;
