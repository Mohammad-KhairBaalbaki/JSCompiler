package ast.statements;

import ast.ASTNode;

// return x;
public final class ReturnStatement extends ASTNode {
    private final ASTNode argument;

    public ReturnStatement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ReturnStatement" + field(indent, "argument", argument);
    }
}
