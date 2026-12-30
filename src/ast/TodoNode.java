package ast;

// Temporary marker for grammar rules that still need a visitor.
public final class TodoNode extends ASTNode {
    private final String context;

    public TodoNode(String context) {
        this.context = context;
    }

    public String getContext() {
        return context;
    }

    @Override
    public String prettyPrint(String indent) {
        return "TodoNode [" + context + "]";
    }
}
