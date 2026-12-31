package ast.expressions;

import ast.ASTNode;

public final class YieldExpression extends ASTNode {
    private final ASTNode argument;
    private final boolean delegate;

    public YieldExpression(ASTNode argument, boolean delegate) {
        this.argument = argument;
        this.delegate = delegate;
    }

    public ASTNode getArgument() {
        return argument;
    }

    public boolean isDelegate() {
        return delegate;
    }

    @Override
    public String prettyPrint(String indent) {
        return "YieldExpression [delegate=" + delegate + "]"
                + field(indent, "argument", argument);
    }
}