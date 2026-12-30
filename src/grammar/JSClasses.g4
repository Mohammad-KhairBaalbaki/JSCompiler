parser grammar JSClasses;

classDeclaration
    : CLASS identifier classBody
    ;

classExpression
    : CLASS identifier? classBody
    ;

classBody
    : (EXTENDS memberExpression)? OPEN_BRACE classElement* CLOSE_BRACE
    ;

classElement
    : SEMICOLON
    | STATIC block
    | STATIC? (methodDefinition | fieldDefinition)
    ;

fieldDefinition
    : (propertyKey | PRIVATE_IDENTIFIER) (ASSIGN assignmentExpression)? statementEnd
    ;

// Shared by classes and object literal methods.
methodDefinition
    : (ASYNC {!lineBreak()}?)? MUL? methodKey parameters block
    | {"get".equals(_input.LT(1).getText())}? IDENTIFIER methodKey OPEN_PAREN CLOSE_PAREN block
    | {"set".equals(_input.LT(1).getText())}? IDENTIFIER methodKey OPEN_PAREN parameter CLOSE_PAREN block
    ;

methodKey
    : propertyKey | PRIVATE_IDENTIFIER
    ;
