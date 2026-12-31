package ast.classes;

import ast.ASTNode;
import java.util.List;

/** static { init(); }  — example: new StaticBlock(body) */
public class StaticBlock extends ASTNode {
    private final List<ASTNode> body;

    public StaticBlock(List<ASTNode> body) {
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "StaticBlock" + list(indent, "body", body);
    }
}

