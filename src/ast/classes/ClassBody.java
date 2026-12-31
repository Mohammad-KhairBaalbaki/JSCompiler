package ast.classes;

import ast.ASTNode;
import java.util.List;

/** { method(){} field = 0; static {} }  — example: new ClassBody(members) */
public class ClassBody extends ASTNode {
    private final List<ASTNode> body;

    public ClassBody(List<ASTNode> body) {
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ClassBody" + list(indent, "body", body);
    }
}

