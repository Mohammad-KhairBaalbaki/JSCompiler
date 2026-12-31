package ast.modules;

import ast.ASTNode;

public final class ExportAllDeclaration extends ASTNode {
    private final ASTNode exported;
    private final ASTNode source;

    public ExportAllDeclaration(ASTNode exported, ASTNode source) {
        this.exported = exported;
        this.source = source;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ExportAllDeclaration" + field(indent, "exported", exported)
                + field(indent, "source", source);
    }
}
