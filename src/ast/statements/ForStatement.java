package ast.statements;

import ast.ASTNode;

// for (init; test; update) ...
public final class ForStatement extends ASTNode {
    private final ASTNode init;
    private final ASTNode test;
    private final ASTNode update;
    private final ASTNode body;

    public ForStatement(ASTNode init, ASTNode test, ASTNode update, ASTNode body) {
        this.init = init;
        this.test = test;
        this.update = update;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "ForStatement" + field(indent, "init", init) + field(indent, "test", test)
                + field(indent, "update", update) + field(indent, "body", body);
    }
}
