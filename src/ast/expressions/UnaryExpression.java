package ast.expressions;

import ast.ASTNode;

public final class UnaryExpression extends ASTNode {
    private final ASTNode argument;
    private final String operator;

    public UnaryExpression(String operator, ASTNode argument) {
        this.operator = operator;
        this.argument = argument;
    }

    public ASTNode getArgument() {
        return argument;
    }

    public String getOperator() {
        return operator;
    }

    @Override
    public String prettyPrint(String indent) {
        return "UnaryExpression [operator=" + operator + "]"
                + field(indent, "argument", argument);
    }
}