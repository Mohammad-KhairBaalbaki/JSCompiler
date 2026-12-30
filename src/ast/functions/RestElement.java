package ast.functions;

import ast.ASTNode;

public final class RestElement extends ASTNode {
    private final ASTNode argument;

    public RestElement(ASTNode argument) {
        this.argument = argument;
    }

    @Override
    public String prettyPrint(String indent) {
        return "RestElement" + field(indent, "argument", argument);
    }
}
