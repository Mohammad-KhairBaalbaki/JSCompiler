package ast.modules;

import ast.ASTNode;
import java.util.List;

public final class ExportNamedDeclaration extends ASTNode {
    private final ASTNode declaration;
    private final List<ASTNode> specifiers;
    private final ASTNode source;

    public ExportNamedDeclaration(ASTNode declaration, List<ASTNode> specifiers, ASTNode source) {
        this.declaration = declaration;
        this.specifiers = List.copyOf(specifiers);
        this.source = source;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ExportNamedDeclaration" + field(indent, "declaration", declaration)
                + list(indent, "specifiers", specifiers) + field(indent, "source", source);
    }
}
