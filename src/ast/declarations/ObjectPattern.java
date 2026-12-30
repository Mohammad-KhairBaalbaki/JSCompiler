package ast.declarations;

import ast.ASTNode;
import java.util.List;

public final class ObjectPattern extends ASTNode {
    private final List<ASTNode> properties;

    public ObjectPattern(List<ASTNode> properties) {
        this.properties = List.copyOf(properties);
    }

    @Override
    public String prettyPrint(String indent) {
        return "ObjectPattern" + list(indent, "properties", properties);
    }
}
