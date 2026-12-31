package ast.classes;

import ast.ASTNode;

/** super(...) / super.x  — example: new Super() */
public class Super extends ASTNode {
    @Override
    public String prettyPrint(String indent) {
        return "Super";
    }
}

