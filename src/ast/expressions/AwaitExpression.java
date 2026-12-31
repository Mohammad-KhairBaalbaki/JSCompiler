package ast.expressions;

import ast.ASTNode;

public final class AwaitExpression extends ASTNode {
    private final ASTNode argument;

    public AwaitExpression(ASTNode argument) {
        this.argument = argument;
    }

    public ASTNode getArgument() {
        return argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return "AwaitExpression"
                + field(indent, "argument", argument);
    }
}