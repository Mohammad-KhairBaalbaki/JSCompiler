package visitor;

import ast.ASTNode;
import ast.TodoNode;
import ast.primary.Identifier;
import ast.primary.Literal;
import generated.JSParser;
import generated.JSParserBaseVisitor;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.RuleNode;

public class PrimaryBuilder extends JSParserBaseVisitor<ASTNode> {
    @Override
    public ASTNode visitIdentifier(JSParser.IdentifierContext ctx) {
        return new Identifier(ctx.getText());
    }

    @Override
    public ASTNode visitLiteral(JSParser.LiteralContext ctx) {
        // Keep the source spelling, including quotes and numeric prefixes.
        return new Literal(ctx.getText());
    }

    @Override
    public ASTNode visitPropertyKey(JSParser.PropertyKeyContext ctx) {
        if (ctx.assignmentExpression() != null) return visit(ctx.assignmentExpression());
        if (ctx.propertyName() != null) return new Identifier(ctx.propertyName().getText());
        return new Literal(ctx.getText());
    }

    // Temporary while the other builders are under development.
    @Override
    public ASTNode visitChildren(RuleNode node) {
        var ctx = node.getRuleContext();
        if (ctx.getChildCount() == 1 && ctx instanceof ParserRuleContext rule) {
            var children = rule.getRuleContexts(ParserRuleContext.class);
            if (!children.isEmpty()) return visit(children.get(0));
        }
        return new TodoNode(ctx.getClass().getSimpleName());
    }
}
