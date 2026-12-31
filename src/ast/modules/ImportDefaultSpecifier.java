package ast.modules;

import ast.ASTNode;

public final class ImportDefaultSpecifier extends ASTNode {
    private final ASTNode local;

    public ImportDefaultSpecifier(ASTNode local) {
        this.local = local;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ImportDefaultSpecifier" + field(indent, "local", local);
    }
}
