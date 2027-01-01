package ast.statements;

import ast.ASTNode;

// do ... while (test);
public final class DoWhileStatement extends ASTNode {
    private final ASTNode body;
    private final ASTNode test;

    public DoWhileStatement(ASTNode body, ASTNode test) {
        this.body = body;
        this.test = test;
    }

    @Override
    public String prettyPrint(String indent) {
        return "DoWhileStatement" + field(indent, "body", body) + field(indent, "test", test);
    }
}
