package ast.functions;

import ast.ASTNode;
import java.util.List;

/** function f(a, b) {...}  — example: new FunctionDeclaration(id, params, body, false, false) */
public class FunctionDeclaration extends ASTNode {
    private final ASTNode id;
    private final List<ASTNode> params;
    private final ASTNode body;
    private final boolean async;
    private final boolean generator;

    public FunctionDeclaration(ASTNode id, List<ASTNode> params, ASTNode body,
                                boolean async, boolean generator) {
        this.id = id; this.params = params; this.body = body;
        this.async = async; this.generator = generator;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("FunctionDeclaration");
        sb.append(field(indent, "id", id));
        sb.append(list(indent, "params", params));
        sb.append(field(indent, "body", body));
        return sb.toString();
    }
}

