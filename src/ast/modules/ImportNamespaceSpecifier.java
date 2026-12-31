package ast.modules;

import ast.ASTNode;

public final class ImportNamespaceSpecifier extends ASTNode {
    private final ASTNode local;

    public ImportNamespaceSpecifier(ASTNode local) {
        this.local = local;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ImportNamespaceSpecifier" + field(indent, "local", local);
    }
}
