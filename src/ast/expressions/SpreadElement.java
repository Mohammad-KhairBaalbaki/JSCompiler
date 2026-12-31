package ast.expressions;

import ast.ASTNode;

public final class SpreadElement extends ASTNode {
    private final ASTNode argument;

    public SpreadElement(ASTNode argument) {
        this.argument = argument;
    }

    public ASTNode getArgument() {
        return argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return "SpreadElement"
                + field(indent, "argument", argument);
    }
}