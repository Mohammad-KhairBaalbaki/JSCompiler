package ast.statements;

import ast.ASTNode;

// only a semicolon ;
public final class EmptyStatement extends ASTNode {
    @Override
    public String prettyPrint(String indent) {
        return "EmptyStatement";
    }
}
