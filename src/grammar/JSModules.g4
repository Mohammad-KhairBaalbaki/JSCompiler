parser grammar JSModules;

importDeclaration
    : IMPORT (moduleName | importClause FROM moduleName) statementEnd # ImportDeclarationNode
    ;

moduleName
    : (DOUBLE_STRING | SINGLE_STRING) # ModuleNameNode
    ;

importClause
    : identifier (COMMA importBindings)? # DefaultImportClauseNode
    | importBindings                     # BindingsImportClauseNode
    ;

importBindings
    : MUL AS identifier                                                         # NamespaceImportNode
    | OPEN_BRACE (importSpecifier (COMMA importSpecifier)* COMMA?)? CLOSE_BRACE # NamedImportsNode
    ;

importSpecifier
    : identifier                 # ShorthandImportSpecifierNode
    | propertyName AS identifier # AliasedImportSpecifierNode
    ;

exportDeclaration
    : EXPORT (variableDeclaration statementEnd | functionDeclaration | classDeclaration)        # ExportNamedDeclarationNode
    | EXPORT DEFAULT (functionExpression | classExpression | assignmentExpression statementEnd) # ExportDefaultNode
    | EXPORT MUL (AS propertyName)? FROM moduleName statementEnd                                # ExportAllNode
    | EXPORT OPEN_BRACE (exportSpecifier (COMMA exportSpecifier)* COMMA?)? CLOSE_BRACE
      (FROM moduleName)? statementEnd                                                           # ExportSpecifiersNode
    ;

exportSpecifier
    : propertyName (AS propertyName)? # ExportSpecifierNode
    ;
