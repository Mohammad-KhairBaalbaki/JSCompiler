package visitor;

import ast.ASTNode;
import generated.JSParser;

public class StatementBuilder extends ExpressionBuilder {
    @Override
    public ASTNode visitStatement(JSParser.StatementContext ctx) {
        if (ctx.variableDeclaration() != null) return visit(ctx.variableDeclaration());
        return visitChildren(ctx);
    }
}
