package ast.statements;

import ast.ASTNode;
import java.util.List;

// { ... }
public final class BlockStatement extends ASTNode {
    private final List<ASTNode> body;

    public BlockStatement(List<ASTNode> body) {
        this.body = List.copyOf(body);
    }

    @Override
    public String prettyPrint(String indent) {
        return "BlockStatement" + list(indent, "body", body);
    }
}
