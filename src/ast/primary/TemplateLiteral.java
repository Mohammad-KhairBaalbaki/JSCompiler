package ast.primary;

import ast.ASTNode;
import java.util.List;

public final class TemplateLiteral extends ASTNode {
    private final List<ASTNode> quasis;
    private final List<ASTNode> expressions;

    public TemplateLiteral(List<ASTNode> quasis, List<ASTNode> expressions) {
        this.quasis = List.copyOf(quasis);
        this.expressions = List.copyOf(expressions);
    }

    @Override
    public String prettyPrint(String indent) {
        return "TemplateLiteral" + list(indent, "quasis", quasis)
                + list(indent, "expressions", expressions);
    }
}
