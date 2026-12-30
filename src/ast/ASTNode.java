package ast;

import java.util.List;

public abstract class ASTNode {
    public abstract String prettyPrint(String indent);

    protected static String field(String indent, String name, ASTNode child) {
        if (child == null) return "";
        String next = indent + "  ";
        return "\n" + next + name + ": " + child.prettyPrint(next);
    }

    protected static String list(String indent, String name, List<? extends ASTNode> items) {
        StringBuilder out = new StringBuilder("\n").append(indent).append("  ").append(name).append(':');
        String next = indent + "    ";
        for (ASTNode item : items) {
            // A missing array element still occupies a position.
            out.append('\n').append(next).append(item == null ? "null" : item.prettyPrint(next));
        }
        return out.toString();
    }
}
