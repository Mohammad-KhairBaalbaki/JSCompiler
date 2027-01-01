package ast.statements;

import ast.ASTNode;

// for (x of arr) ...
public final class ForOfStatement extends ASTNode {
    private final ASTNode left;
    private final ASTNode right;
    private final ASTNode body;
    private final boolean await;

    public ForOfStatement(ASTNode left, ASTNode right, ASTNode body, boolean await) {
        this.left = left;
        this.right = right;
        this.body = body;
        this.await = await;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ForOfStatement [await=" + await + "]" + field(indent, "left", left)
                + field(indent, "right", right) + field(indent, "body", body);
    }
}
