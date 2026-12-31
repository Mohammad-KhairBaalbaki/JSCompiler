package ast.classes;

import ast.ASTNode;

/** #x = 0;  /  x = 0;  — example: new PropertyDefinition(key, value, false, false) */
public class PropertyDefinition extends ASTNode {
    private final ASTNode key;
    private final ASTNode value;   // may be null
    private final boolean computed;
    private final boolean isStatic;

    public PropertyDefinition(ASTNode key, ASTNode value, boolean computed, boolean isStatic) {
        this.key = key; this.value = value;
        this.computed = computed; this.isStatic = isStatic;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("PropertyDefinition");
        sb.append(field(indent, "key", key));
        sb.append(field(indent, "value", value));
        return sb.toString();
    }
}

