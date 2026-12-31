package ast.primary;

import ast.ASTNode;

public final class Property extends ASTNode {
    private final ASTNode key;
    private final ASTNode value;
    private final boolean computed;
    private final boolean shorthand;

    private final boolean method;
    private final String kind; // "init", "get" or "set"

    public Property(ASTNode key, ASTNode value, boolean computed, boolean shorthand) {
        this(key, value, computed, shorthand, false, "init");
    }

    // Object methods and accessors: called by the methodDefinition visitor.
    public Property(ASTNode key, ASTNode value, boolean computed, boolean shorthand,
                    boolean method, String kind) {
        this.key = key;
        this.value = value;
        this.computed = computed;
        this.shorthand = shorthand;
        this.method = method;
        this.kind = kind;
    }

    @Override
    public String prettyPrint(String indent) {
        String extra = (method ? ", method=true" : "") + (kind.equals("init") ? "" : ", kind=" + kind);
        return "Property [computed=" + computed + ", shorthand=" + shorthand + extra + "]"
                + field(indent, "key", key) + field(indent, "value", value);
    }
}
