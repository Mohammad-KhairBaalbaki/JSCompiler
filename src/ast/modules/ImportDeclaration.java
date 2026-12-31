package ast.modules;

import ast.ASTNode;
import java.util.List;

public final class ImportDeclaration extends ASTNode {
    private final List<ASTNode> specifiers;
    private final ASTNode source;

    public ImportDeclaration(List<ASTNode> specifiers, ASTNode source) {
        this.specifiers = List.copyOf(specifiers);
        this.source = source;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ImportDeclaration" + list(indent, "specifiers", specifiers)
                + field(indent, "source", source);
    }
}
