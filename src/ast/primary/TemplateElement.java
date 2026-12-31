package ast.primary;

import ast.ASTNode;

public final class TemplateElement extends ASTNode {
    private final String raw;
    private final boolean tail;

    public TemplateElement(String raw, boolean tail) {
        this.raw = raw;
        this.tail = tail;
    }

    @Override
    public String prettyPrint(String indent) {
        return "TemplateElement [raw=" + raw.replace("\n", "\\n") + ", tail=" + tail + "]";
    }
}
