package ast.primary;

import ast.ASTNode;

public final class Property extends ASTNode {
    private final ASTNode key;
    private final ASTNode value;
    private final boolean computed;
    private final boolean shorthand;

    public Property(ASTNode key, ASTNode value, boolean computed, boolean shorthand) {
        this.key = key;
        this.value = value;
        this.computed = computed;
        this.shorthand = shorthand;
    }

    @Override
    public String prettyPrint(String indent) {
        return "Property [computed=" + computed + ", shorthand=" + shorthand + "]"
                + field(indent, "key", key) + field(indent, "value", value);
    }
}
