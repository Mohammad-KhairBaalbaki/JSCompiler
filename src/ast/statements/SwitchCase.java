package ast.statements;

import ast.ASTNode;
import java.util.List;

// case x: ... (test is null for default)
public final class SwitchCase extends ASTNode {
    private final ASTNode test;
    private final List<ASTNode> consequent;

    public SwitchCase(ASTNode test, List<ASTNode> consequent) {
        this.test = test;
        this.consequent = List.copyOf(consequent);
    }

    @Override
    public String prettyPrint(String indent) {
        return "SwitchCase" + field(indent, "test", test) + list(indent, "consequent", consequent);
    }
}
