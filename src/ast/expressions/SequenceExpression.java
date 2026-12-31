package ast.expressions;

import ast.ASTNode;
import java.util.List;

public final class SequenceExpression extends ASTNode {
    private final List<ASTNode> expressions;

    public SequenceExpression(List<ASTNode> expressions) {
        this.expressions = List.copyOf(expressions);
    }

    public List<ASTNode> getExpressions() {
        return expressions;
    }

    @Override
    public String prettyPrint(String indent) {
        return "SequenceExpression"
                + list(indent, "expressions", expressions);
    }
}