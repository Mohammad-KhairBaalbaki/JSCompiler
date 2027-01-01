package ast.statements;

import ast.ASTNode;

// f(x);
public final class ExpressionStatement extends ASTNode {
    private final ASTNode expression;

    public ExpressionStatement(ASTNode expression) {
        this.expression = expression;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ExpressionStatement" + field(indent, "expression", expression);
    }
}
