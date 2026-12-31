
package ast.expressions;

import ast.ASTNode;

public final class MemberExpression extends ASTNode {
    private final ASTNode object;
    private final ASTNode property;
    private final boolean computed;
    private final boolean optional;

    public MemberExpression(
            ASTNode object,
            ASTNode property,
            boolean computed,
            boolean optional
    ) {
        this.object = object;
        this.property = property;
        this.computed = computed;
        this.optional = optional;
    }

    public ASTNode getObject() {
        return object;
    }

    public ASTNode getProperty() {
        return property;
    }

    public boolean isComputed() {
        return computed;
    }

    public boolean isOptional() {
        return optional;
    }

    @Override
    public String prettyPrint(String indent) {
        return "MemberExpression [computed=" + computed
                + ", optional=" + optional + "]"
                + field(indent, "object", object)
                + field(indent, "property", property);
    }
}
