package ast.modules;

import ast.ASTNode;

public final class ImportSpecifier extends ASTNode {
    private final ASTNode imported;
    private final ASTNode local;

    public ImportSpecifier(ASTNode imported, ASTNode local) {
        this.imported = imported;
        this.local = local;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ImportSpecifier" + field(indent, "imported", imported)
                + field(indent, "local", local);
    }
}
