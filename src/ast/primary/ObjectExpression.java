package ast.primary;

import ast.ASTNode;
import java.util.List;

public final class ObjectExpression extends ASTNode {
    private final List<ASTNode> properties;

    public ObjectExpression(List<ASTNode> properties) {
        this.properties = List.copyOf(properties);
    }

    @Override
    public String prettyPrint(String indent) {
        return "ObjectExpression" + list(indent, "properties", properties);
    }
}
