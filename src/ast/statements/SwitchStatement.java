package ast.statements;

import ast.ASTNode;
import java.util.List;

// switch (x) { ... }
public final class SwitchStatement extends ASTNode {
    private final ASTNode discriminant;
    private final List<ASTNode> cases;

    public SwitchStatement(ASTNode discriminant, List<ASTNode> cases) {
        this.discriminant = discriminant;
        this.cases = List.copyOf(cases);
    }

    @Override
    public String prettyPrint(String indent) {
        return "SwitchStatement" + field(indent, "discriminant", discriminant)
                + list(indent, "cases", cases);
    }
}
