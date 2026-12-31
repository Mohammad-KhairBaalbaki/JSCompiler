parser grammar JSFunctions;

parameters
    : OPEN_PAREN (
        parameter (COMMA parameter)* (COMMA restParameter | COMMA)?
        | restParameter
      )? CLOSE_PAREN                                   # ParametersNode
    ;

parameter
    : bindingTarget (ASSIGN assignmentExpression)?      # ParamNode
    ;

restParameter
    : ELLIPSIS bindingTarget                            # RestParamNode
    ;

functionDeclaration
    : (ASYNC {!lineBreak()}?)? FUNCTION MUL?
      identifier parameters block                       # FuncDeclNode
    ;

functionExpression
    : (ASYNC {!lineBreak()}?)? FUNCTION MUL?
      identifier? parameters block                      # FuncExprNode
    ;

arrowFunction
    : (ASYNC {!lineBreak()}?)? (identifier | parameters) {!lineBreak()}? ARROW
      (block | {_input.LA(1) != OPEN_BRACE}? assignmentExpression)   # ArrowFuncNode
    ;