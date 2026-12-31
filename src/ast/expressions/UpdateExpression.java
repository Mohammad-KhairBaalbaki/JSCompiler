package ast.expressions;

import ast.ASTNode;

public final class UpdateExpression extends ASTNode {
    private final ASTNode argument;
    private final String operator;
    private final boolean prefix;

    public UpdateExpression(String operator, boolean prefix, ASTNode argument) {
        this.operator = operator;
        this.prefix = prefix;
        this.argument = argument;
    }

    public ASTNode getArgument() {
        return argument;
    }

    public String getOperator() {
        return operator;
    }

    public boolean isPrefix() {
        return prefix;
    }

    @Override
    public String prettyPrint(String indent) {
        return "UpdateExpression [operator=" + operator + ", prefix=" + prefix + "]"
                + field(indent, "argument", argument);
    }
}