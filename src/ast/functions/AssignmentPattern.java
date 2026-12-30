package ast.functions;

import ast.ASTNode;

public final class AssignmentPattern extends ASTNode {
    private final ASTNode left;
    private final ASTNode right;

    public AssignmentPattern(ASTNode left, ASTNode right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public String prettyPrint(String indent) {
        return "AssignmentPattern" + field(indent, "left", left) + field(indent, "right", right);
    }
}
