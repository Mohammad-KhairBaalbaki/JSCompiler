package ast;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Carries ordered children between visitors. Unwrap before storing in the AST. */
public final class NodeList extends ASTNode {
    private final List<ASTNode> nodes;

    public NodeList(List<? extends ASTNode> nodes) {
        // Unlike List.copyOf, this preserves null positions in sparse arrays.
        this.nodes = Collections.unmodifiableList(new ArrayList<>(nodes));
    }

    public List<ASTNode> getNodes() {
        return nodes;
    }

    @Override
    public String prettyPrint(String indent) {
        throw new IllegalStateException("Unpack NodeList with visitList before printing the AST");
    }
}
