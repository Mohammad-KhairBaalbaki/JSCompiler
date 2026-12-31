package ast.modules;

import ast.ASTNode;

public final class ExportSpecifier extends ASTNode {
    private final ASTNode local;
    private final ASTNode exported;

    public ExportSpecifier(ASTNode local, ASTNode exported) {
        this.local = local;
        this.exported = exported;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ExportSpecifier" + field(indent, "local", local)
                + field(indent, "exported", exported);
    }
}
