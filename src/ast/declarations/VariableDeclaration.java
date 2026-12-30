package ast.declarations;

import ast.ASTNode;
import java.util.List;

public final class VariableDeclaration extends ASTNode {
    private final String kind;
    private final List<ASTNode> declarations;

    public VariableDeclaration(String kind, List<ASTNode> declarations) {
        this.kind = kind;
        this.declarations = List.copyOf(declarations);
    }

    @Override
    public String prettyPrint(String indent) {
        return "VariableDeclaration [" + kind + "]" + list(indent, "declarations", declarations);
    }
}
