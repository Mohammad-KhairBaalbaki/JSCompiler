package ast.declarations;

import ast.ASTNode;

public final class VariableDeclarator extends ASTNode {
    private final ASTNode id;
    private final ASTNode init;

    public VariableDeclarator(ASTNode id, ASTNode init) {
        this.id = id;
        this.init = init;
    }

    @Override
    public String prettyPrint(String indent) {
        return "VariableDeclarator" + field(indent, "id", id) + field(indent, "init", init);
    }
}
