package ast.statements;

import ast.ASTNode;

// catch (e) { ... }
public final class CatchClause extends ASTNode {
    private final ASTNode param;
    private final ASTNode body;

    public CatchClause(ASTNode param, ASTNode body) {
        this.param = param;
        this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        return "CatchClause" + field(indent, "param", param) + field(indent, "body", body);
    }
}
