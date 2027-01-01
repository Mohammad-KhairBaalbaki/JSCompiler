package ast.statements;

import ast.ASTNode;

// while (test) ...
public final class WhileStatement extends ASTNode {
    private final ASTNode test;
    private final ASTNode body;

    public WhileStatement(ASTNode test, ASTNode body) {
        this.test = test;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "WhileStatement" + field(indent, "test", test) + field(indent, "body", body);
    }
}
