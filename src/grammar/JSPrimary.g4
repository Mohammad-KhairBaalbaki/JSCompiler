
parser grammar JSPrimary;

options {
    tokenVocab = JSLexer;
}

// ==========================================
// 1. Primary Expressions
// ==========================================

primary
    : literal                                             # LiteralPrimaryNode
    | functionExpression                                  # FunctionPrimaryNode
    | identifier                                          # IdentifierPrimaryNode
    | THIS                                                # ThisPrimaryNode
    | SUPER {checkSuper($SUPER);}                         # SuperPrimaryNode
    | classExpression                                     # ClassPrimaryNode
    | templateLiteral                                     # TemplatePrimaryNode
    | REGEX_LITERAL                                       # RegexPrimaryNode
    | IMPORT OPEN_PAREN assignmentExpression CLOSE_PAREN  # ImportPrimaryNode
    | OPEN_PAREN expression CLOSE_PAREN                   # ParenthesizedPrimaryNode
    | arrayLiteral                                        # ArrayPrimaryNode
    | objectLiteral                                       # ObjectPrimaryNode
    ;

identifier
    : (IDENTIFIER | ASYNC | STATIC | OF | FROM | AS) # IdentifierNameNode
    ;

templateLiteral
    : TEMPLATE_LITERAL (TEMPLATE_TEXT | TEMPLATE_ESCAPE | TEMPLATE_DOLLAR
      | TEMPLATE_INTERPOLATION_START expression CLOSE_BRACE)* TEMPLATE_END # TemplateLiteralNode
    ;

arrayLiteral
    : OPEN_BRACKET (argument? COMMA)* argument? CLOSE_BRACKET # ArrayLiteralNode
    ;

objectLiteral
    : OPEN_BRACE (property (COMMA property)* COMMA?)? CLOSE_BRACE # ObjectLiteralNode
    ;

property
    : propertyKey COLON assignmentExpression # KeyValuePropertyNode
    | identifier                             # ShorthandPropertyNode
    | ELLIPSIS assignmentExpression          # SpreadPropertyNode
    | methodDefinition                       # MethodPropertyNode
    ;

propertyKey
    : propertyName                                      # NamedPropertyKeyNode
    | (DOUBLE_STRING | SINGLE_STRING | INTEGER | FLOAT | BIGINT
      | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER)      # LiteralPropertyKeyNode
    | OPEN_BRACKET assignmentExpression CLOSE_BRACKET   # ComputedPropertyKeyNode
    ;


literal
    : (INTEGER
    | FLOAT
    | BIGINT
    | HEX_NUMBER
    | OCTAL_NUMBER
    | BINARY_NUMBER
    | DOUBLE_STRING
    | SINGLE_STRING
    | TRUE
    | FALSE
    | NULL_LITERAL) # LiteralValueNode
    ;


propertyName
    : (IDENTIFIER
    | VAR
    | LET
    | CONST
    | TRUE
    | FALSE
    | NULL_LITERAL
    | IF
    | ELSE
    | FOR
    | WHILE
    | DO
    | BREAK
    | CONTINUE
    | RETURN
    | SWITCH
    | CASE
    | DEFAULT
    | FUNCTION
    | ASYNC
    | AWAIT
    | YIELD
    | CLASS
    | EXTENDS
    | SUPER
    | THIS
    | NEW
    | DELETE
    | STATIC
    | TRY
    | CATCH
    | FINALLY
    | THROW
    | IMPORT
    | EXPORT
    | FROM
    | AS
    | OF
    | WITH
    | TYPEOF
    | INSTANCEOF
    | VOID
    | IN
    | DEBUGGER
    | ENUM
    | IMPLEMENTS
    | INTERFACE
    | PACKAGE
    | PRIVATE
    | PROTECTED
    | PUBLIC) # PropertyNameNode
    ;

// ==========================================
// 4. Arguments
// ==========================================

arguments
    : OPEN_PAREN
      (argument (COMMA argument)* COMMA?)?
      CLOSE_PAREN # ArgumentsNode
    ;

argument
    : ELLIPSIS? assignmentExpression # ArgumentNode
    ;
