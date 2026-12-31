package ast.primary;

import ast.ASTNode;

public final class ImportExpression extends ASTNode {
    private final ASTNode source;

    public ImportExpression(ASTNode source) {
        this.source = source;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ImportExpression" + field(indent, "source", source);
    }
}
