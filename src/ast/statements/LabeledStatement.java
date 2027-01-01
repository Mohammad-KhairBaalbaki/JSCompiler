package ast.statements;

import ast.ASTNode;

// label: statement
public final class LabeledStatement extends ASTNode {
    private final ASTNode label;
    private final ASTNode body;

    public LabeledStatement(ASTNode label, ASTNode body) {
        this.label = label;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "LabeledStatement" + field(indent, "label", label) + field(indent, "body", body);
    }
}
