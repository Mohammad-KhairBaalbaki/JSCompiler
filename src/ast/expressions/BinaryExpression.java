
package ast.expressions;

import ast.ASTNode;

public final class BinaryExpression extends ASTNode {
    private final ASTNode left;
    private final ASTNode right;
    private final String operator;

    public BinaryExpression(ASTNode left, String operator, ASTNode right) {
        this.left = left;
        this.operator = operator;
        this.right = right;
    }

    public ASTNode getLeft() {
        return left;
    }

    public ASTNode getRight() {
        return right;
    }

    public String getOperator() {
        return operator;
    }

    @Override
    public String prettyPrint(String indent) {
        return "BinaryExpression [operator=" + operator + "]"
                + field(indent, "left", left)
                + field(indent, "right", right);
    }
}
