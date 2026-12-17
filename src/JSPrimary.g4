
parser grammar JSPrimary;

options {
    tokenVocab = JSLexer;
}

// ==========================================
// 1. Primary Expressions
// ==========================================

primary
    : literal
    | IDENTIFIER
    | OPEN_PAREN expression CLOSE_PAREN
    | functionExpression
    | arrayLiteral
    | objectLiteral
    ;

arrayLiteral
    : OPEN_BRACKET (expression (COMMA expression)*)? CLOSE_BRACKET
    ;

objectLiteral
    : OPEN_BRACE (property (COMMA property)*)? CLOSE_BRACE
    ;

property
    : propertyName COLON expression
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
      (expression (COMMA expression)*)?
      CLOSE_PAREN
    ;
