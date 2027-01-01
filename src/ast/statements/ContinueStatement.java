package ast.statements;

import ast.ASTNode;

// continue; or continue label;
public final class ContinueStatement extends ASTNode {
    private final ASTNode label;

    public ContinueStatement(ASTNode label) {
        this.label = label;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ContinueStatement" + field(indent, "label", label);
    }
}
