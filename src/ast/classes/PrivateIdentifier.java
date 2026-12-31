package ast.classes;

import ast.ASTNode;

/** #x  — example: new PrivateIdentifier("x") */
public class PrivateIdentifier extends ASTNode {
    private final String name;

    public PrivateIdentifier(String name) {
        this.name = name;
    }

    @Override
    public String prettyPrint(String indent) {
        return "PrivateIdentifier [" + name + "]";
    }
}

