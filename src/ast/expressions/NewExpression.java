package ast.expressions;

import ast.ASTNode;
import java.util.List;

public final class NewExpression extends ASTNode {
    private final ASTNode callee;
    private final List<ASTNode> arguments;

    public NewExpression(ASTNode callee, List<ASTNode> arguments) {
        this.callee = callee;
        this.arguments = List.copyOf(arguments);
    }

    public ASTNode getCallee() {
        return callee;
    }

    public List<ASTNode> getArguments() {
        return arguments;
    }

    @Override
    public String prettyPrint(String indent) {
        return "NewExpression"
                + field(indent, "callee", callee)
                + list(indent, "arguments", arguments);
    }
}