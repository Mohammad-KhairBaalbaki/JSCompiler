package ast.functions;

import ast.ASTNode;
import java.util.List;

/** const f = function(a, b) {...}  — example: new FunctionExpression(id, params, body, false, false); id may be null */
public class FunctionExpression extends ASTNode {
    private final ASTNode id;
    private final List<ASTNode> params;
    private final ASTNode body;
    private final boolean async;
    private final boolean generator;

    public FunctionExpression(ASTNode id, List<ASTNode> params, ASTNode body,
                               boolean async, boolean generator) {
        this.id = id; this.params = params; this.body = body;
        this.async = async; this.generator = generator;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("FunctionExpression");
        sb.append(field(indent, "id", id));
        sb.append(list(indent, "params", params));
        sb.append(field(indent, "body", body));
        return sb.toString();
    }
}

