package ast.statements;

import ast.ASTNode;

// try { } catch { } finally { }
public final class TryStatement extends ASTNode {
    private final ASTNode block;
    private final ASTNode handler;
    private final ASTNode finalizer;

    public TryStatement(ASTNode block, ASTNode handler, ASTNode finalizer) {
        this.block = block;
        this.handler = handler;
        this.finalizer = finalizer;
    }

    @Override
    public String prettyPrint(String indent) {
        return "TryStatement" + field(indent, "block", block) + field(indent, "handler", handler)
                + field(indent, "finalizer", finalizer);
    }
}
