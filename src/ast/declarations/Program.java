package ast.declarations;

import ast.ASTNode;
import java.util.List;

public final class Program extends ASTNode {
    private final List<ASTNode> body;

    public Program(List<ASTNode> body) {
        this.body = List.copyOf(body);
    }

    public List<ASTNode> getBody() {
        return body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "Program" + list(indent, "body", body);
    }
}
