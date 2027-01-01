package ast.statements;

import ast.ASTNode;

// for (x in obj) ...
public final class ForInStatement extends ASTNode {
    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;

    public ForInStatement(ASTNode left, ASTNode right, ASTNode body) {
        this.left = left;
        this.right = right;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ForInStatement" + field(indent, "left", left) + field(indent, "right", right)
                + field(indent, "body", body);
    }
}
