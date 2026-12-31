package ast.classes;

import ast.ASTNode;

/** method(){} / get x(){} / set x(v){}  — example: new MethodDefinition("method", key, value, false, false) */
public class MethodDefinition extends ASTNode {
    private final String kind;      // "method" | "get" | "set"
    private final ASTNode key;
    private final ASTNode value;    // FunctionExpression
    private final boolean computed;
    private final boolean isStatic;

    public MethodDefinition(String kind, ASTNode key, ASTNode value, boolean computed, boolean isStatic) {
        this.kind = kind; this.key = key; this.value = value;
        this.computed = computed; this.isStatic = isStatic;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("MethodDefinition [" + kind + "]");
        sb.append(field(indent, "key", key));
        sb.append(field(indent, "value", value));
        return sb.toString();
    }
}

