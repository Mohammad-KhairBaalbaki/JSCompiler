package ast.modules;

import ast.ASTNode;

public final class ExportDefaultDeclaration extends ASTNode {
    private final ASTNode declaration;

    public ExportDefaultDeclaration(ASTNode declaration) {
        this.declaration = declaration;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ExportDefaultDeclaration" + field(indent, "declaration", declaration);
    }
}
