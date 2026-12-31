package ast.primary;

import ast.ASTNode;

public final class ThisExpression extends ASTNode {
    @Override
    public String prettyPrint(String indent) {
        return "ThisExpression";
    }
}
