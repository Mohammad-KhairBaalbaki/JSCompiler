parser grammar JSModules;

importDeclaration
    : IMPORT (moduleName | importClause FROM moduleName) statementEnd
    ;

moduleName
    : DOUBLE_STRING | SINGLE_STRING
    ;

importClause
    : identifier (COMMA importBindings)?
    | importBindings
    ;

importBindings
    : MUL AS identifier
    | OPEN_BRACE (importSpecifier (COMMA importSpecifier)* COMMA?)? CLOSE_BRACE
    ;

importSpecifier
    : identifier | propertyName AS identifier
    ;

exportDeclaration
    : EXPORT (variableDeclaration statementEnd | functionDeclaration | classDeclaration)
    | EXPORT DEFAULT (functionExpression | classExpression | assignmentExpression statementEnd)
    | EXPORT MUL (AS propertyName)? FROM moduleName statementEnd
    | EXPORT OPEN_BRACE (exportSpecifier (COMMA exportSpecifier)* COMMA?)? CLOSE_BRACE
      (FROM moduleName)? statementEnd
    ;

exportSpecifier
    : propertyName (AS propertyName)?
    ;
