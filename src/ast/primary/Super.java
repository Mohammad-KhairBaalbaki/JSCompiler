package ast.primary;

import ast.ASTNode;

public final class Super extends ASTNode {
    @Override
    public String prettyPrint(String indent) {
        return "Super";
    }
}
