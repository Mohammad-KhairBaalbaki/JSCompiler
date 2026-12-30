parser grammar JSParser;

options { tokenVocab = JSLexer; }

import JSPrimary, JSExpressions, JSStatements, JSFunctions, JSClasses, JSModules;

@members {
    // Whitespace and comments
    private boolean lineBreak() {
        Token left = _input.LT(-1), right = _input.LT(1);
        if (left == null || left.getInputStream() == null) return false;
        int from = left.getStopIndex() + 1, to = right.getStartIndex() - 1;
        if (from > to) return false;
        String gap = left.getInputStream().getText(org.antlr.v4.runtime.misc.Interval.of(from, to));
        return gap.indexOf('\n') >= 0 || gap.indexOf('\r') >= 0
            || gap.indexOf(0x2028) >= 0 || gap.indexOf(0x2029) >= 0;
    }

    private boolean functionBoundary(ParserRuleContext p) {
        return p instanceof FunctionDeclarationContext || p instanceof FunctionExpressionContext
            || p instanceof ArrowFunctionContext || p instanceof MethodDefinitionContext;
    }

    // Only the innermost function determines which operators its body permits.
    private void checkFunction(Token keyword) {
        int kind = keyword.getType();
        for (ParserRuleContext p = _ctx; p != null; p = p.getParent()) {
            if (p instanceof ParametersContext || p instanceof ClassBodyContext) break;
            if (functionBoundary(p)) {
                if (kind == RETURN || kind == AWAIT && p.getToken(ASYNC, 0) != null
                        || kind == YIELD && p.getToken(MUL, 0) != null) return;
                break;
            }
            if (p instanceof ProgramContext && kind == AWAIT) return; // module code
        }
        notifyErrorListeners(keyword, "Invalid function context for " + keyword.getText(), null);
    }

    private void checkJump(Token keyword, String name) {
        for (ParserRuleContext p = _ctx; p != null; p = p.getParent()) {
            if (functionBoundary(p) || p instanceof ClassBodyContext) break;
            if (name == null) {
                if (p instanceof ForStatementContext || p instanceof WhileStatementContext
                        || p instanceof DoWhileStatementContext || p instanceof ForEachStatementContext
                        || keyword.getType() == BREAK && p instanceof SwitchStatementContext) return;
            } else if (p instanceof LabelledStatementContext && p.start.getText().equals(name)) {
                int i = p.start.getTokenIndex() + 2;
                while (i + 1 < _input.size() && _input.get(i + 1).getType() == COLON) i += 2;
                int target = _input.get(i).getType();
                if (keyword.getType() == BREAK || target == FOR || target == WHILE || target == DO) return;
                break;
            }
        }
        notifyErrorListeners(keyword, "No matching target for " + keyword.getText(), null);
    }

    private void checkSuper(Token keyword) {
        int next = _input.LA(1);
        boolean access = next == DOT || next == OPEN_BRACKET;
        for (ParserRuleContext p = _ctx; p != null; p = p.getParent()) {
            if (p instanceof MethodDefinitionContext method) {
                if (access) return;
                if (next == OPEN_PAREN && method.methodKey() != null
                        && method.methodKey().getText().equals("constructor")
                        && method.getParent() instanceof ClassElementContext element
                        && element.STATIC() == null
                        && ((ClassBodyContext) element.getParent()).EXTENDS() != null) return;
                break;
            }
            if (p instanceof ClassElementContext && access) return;
            if (p instanceof FunctionDeclarationContext || p instanceof FunctionExpressionContext) break;
        }
        notifyErrorListeners(keyword, "Invalid use of super", null);
    }

    private void checkDeclaration() {
        ParserRuleContext p = _ctx.getParent();
        if (!(p instanceof ProgramContext || p instanceof BlockContext
                || p instanceof CaseClauseContext || p instanceof DefaultClauseContext))
            notifyErrorListeners(_ctx.start, "Declaration requires a block here", null);
    }
}

prog
    : (statement | importDeclaration | exportDeclaration)* EOF # Program
    ;

variableDeclaration
    : (LET | VAR) variableDeclarator (COMMA variableDeclarator)* # LetVarDeclarationNode
    | CONST constDeclarator (COMMA constDeclarator)*             # ConstDeclarationNode
    ;

variableDeclarator
    : identifier (ASSIGN assignmentExpression)? # IdentifierDeclaratorNode
    | bindingPattern ASSIGN assignmentExpression # PatternDeclaratorNode
    ;

constDeclarator
    : bindingTarget ASSIGN assignmentExpression # ConstDeclaratorNode
    ;

//Generalize binding destinations
bindingTarget
    : identifier     # BindingIdentifierNode
    | bindingPattern # BindingPatternNode
    ;

//Support array and object destructuring
bindingPattern
    : OPEN_BRACKET (bindingElement? COMMA)* (bindingElement | ELLIPSIS bindingTarget)? CLOSE_BRACKET # ArrayPatternNode
    | OPEN_BRACE (bindingProperty COMMA)* (bindingProperty | ELLIPSIS identifier)? CLOSE_BRACE       # ObjectPatternNode
    ;

//Support default values and nesting
bindingElement
    : bindingTarget (ASSIGN assignmentExpression)? # BindingElementNode
    ;
//Support property extraction and renaming
bindingProperty
    : propertyKey COLON bindingElement        # KeyedBindingPropertyNode
    | identifier (ASSIGN assignmentExpression)? # ShorthandBindingPropertyNode
    ;
