package ast.statements;

import ast.ASTNode;

// break; or break label;
public final class BreakStatement extends ASTNode {
    private final ASTNode label;

    public BreakStatement(ASTNode label) {
        this.label = label;
    }

    @Override
    public String prettyPrint(String indent) {
        return "BreakStatement" + field(indent, "label", label);
    }
}
