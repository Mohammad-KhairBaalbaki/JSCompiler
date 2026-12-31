package ast.expressions;

import ast.ASTNode;

public final class ConditionalExpression extends ASTNode {
    private final ASTNode test;
    private final ASTNode consequent;
    private final ASTNode alternate;

    public ConditionalExpression(
            ASTNode test,
            ASTNode consequent,
            ASTNode alternate
    ) {
        this.test = test;
        this.consequent = consequent;
        this.alternate = alternate;
    }

    public ASTNode getTest() {
        return test;
    }

    public ASTNode getConsequent() {
        return consequent;
    }

    public ASTNode getAlternate() {
        return alternate;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ConditionalExpression"
                + field(indent, "test", test)
                + field(indent, "consequent", consequent)
                + field(indent, "alternate", alternate);
    }
}