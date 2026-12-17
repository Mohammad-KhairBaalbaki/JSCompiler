
parser grammar JSPrimary;

options {
    tokenVocab = JSLexer;
}

// ==========================================
// 1. Primary Expressions
// ==========================================

primary
    : literal
    | functionExpression
    | identifier
    | THIS
    | SUPER {checkSuper($SUPER);}
    | classExpression
    | templateLiteral
    | REGEX_LITERAL
    | IMPORT OPEN_PAREN assignmentExpression CLOSE_PAREN
    | OPEN_PAREN expression CLOSE_PAREN
    | arrayLiteral
    | objectLiteral
    ;

identifier
    : IDENTIFIER | ASYNC | STATIC | OF | FROM | AS
    ;

templateLiteral
    : TEMPLATE_LITERAL (TEMPLATE_TEXT | TEMPLATE_ESCAPE | TEMPLATE_DOLLAR
      | TEMPLATE_INTERPOLATION_START expression CLOSE_BRACE)* TEMPLATE_END
    ;

arrayLiteral
    : OPEN_BRACKET (argument? COMMA)* argument? CLOSE_BRACKET
    ;

objectLiteral
    : OPEN_BRACE (property (COMMA property)* COMMA?)? CLOSE_BRACE
    ;

property
    : propertyKey COLON assignmentExpression
    | identifier
    | ELLIPSIS assignmentExpression
    | methodDefinition
    ;

propertyKey
    : propertyName | DOUBLE_STRING | SINGLE_STRING | INTEGER | FLOAT | BIGINT
    | HEX_NUMBER | OCTAL_NUMBER | BINARY_NUMBER
    | OPEN_BRACKET assignmentExpression CLOSE_BRACKET
    ;

// ==========================================
// 2. Literals
// ==========================================

literal
    : INTEGER
    | FLOAT
    | BIGINT
    | HEX_NUMBER
    | OCTAL_NUMBER
    | BINARY_NUMBER
    | DOUBLE_STRING
    | SINGLE_STRING
    | TRUE
    | FALSE
    | NULL_LITERAL
    ;

// ==========================================
// 3. Property Names
// ==========================================

propertyName
    : IDENTIFIER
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
    | PUBLIC
    ;

// ==========================================
// 4. Arguments
// ==========================================

arguments
    : OPEN_PAREN
      (argument (COMMA argument)* COMMA?)?
      CLOSE_PAREN
    ;

argument
    : ELLIPSIS? assignmentExpression
    ;
