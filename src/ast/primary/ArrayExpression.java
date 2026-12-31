package ast.primary;

import ast.ASTNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ArrayExpression extends ASTNode {
    private final List<ASTNode> elements;

    public ArrayExpression(List<ASTNode> elements) {
        this.elements = Collections.unmodifiableList(new ArrayList<>(elements));
    }

    @Override
    public String prettyPrint(String indent) {
        return "ArrayExpression" + list(indent, "elements", elements);
    }
}
