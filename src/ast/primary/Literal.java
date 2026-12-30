package ast.primary;

import ast.ASTNode;

public final class Literal extends ASTNode {
    private final String value;

    public Literal(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String prettyPrint(String indent) {
        return "Literal [" + value + "]";
    }
}
