package ast.statements;

import ast.ASTNode;

// if (test) ... else ...
public final class IfStatement extends ASTNode {
    private final ASTNode test;
    private final ASTNode consequent;
    private final ASTNode alternate;

    public IfStatement(ASTNode test, ASTNode consequent, ASTNode alternate) {
        this.test = test;
        this.consequent = consequent;
        this.alternate = alternate;
    }

    @Override
    public String prettyPrint(String indent) {
        return "IfStatement" + field(indent, "test", test) + field(indent, "consequent", consequent)
                + field(indent, "alternate", alternate);
    }
}
