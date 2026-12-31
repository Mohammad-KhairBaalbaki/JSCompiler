package ast.functions;

import ast.ASTNode;
import java.util.List;

/** (a, b) => a + b  — example: new ArrowFunctionExpression(params, body, false) */
public class ArrowFunctionExpression extends ASTNode {
    private final List<ASTNode> params;
    private final ASTNode body;
    private final boolean async;

    public ArrowFunctionExpression(List<ASTNode> params, ASTNode body, boolean async) {
        this.params = params; this.body = body; this.async = async;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ArrowFunctionExpression");
        sb.append(list(indent, "params", params));
        sb.append(field(indent, "body", body));
        return sb.toString();
    }
}

