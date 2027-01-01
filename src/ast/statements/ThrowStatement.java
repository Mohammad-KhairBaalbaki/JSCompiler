package ast.statements;

import ast.ASTNode;

// throw e;
public final class ThrowStatement extends ASTNode {
    private final ASTNode argument;

    public ThrowStatement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ThrowStatement" + field(indent, "argument", argument);
    }
}
