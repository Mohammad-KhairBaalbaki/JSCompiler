package ast.declarations;

import ast.ASTNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ArrayPattern extends ASTNode {
    private final List<ASTNode> elements;

    public ArrayPattern(List<ASTNode> elements) {
        // List.copyOf rejects nulls, which represent omitted positions here.
        this.elements = Collections.unmodifiableList(new ArrayList<>(elements));
    }

    @Override
    public String prettyPrint(String indent) {
        return "ArrayPattern" + list(indent, "elements", elements);
    }
}
