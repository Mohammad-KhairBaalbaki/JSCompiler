package visitor;

import ast.ASTNode;
import ast.NodeList;
import ast.TodoNode;
import ast.primary.ArrayExpression;
import ast.primary.Identifier;
import ast.primary.ImportExpression;
import ast.primary.Literal;
import ast.primary.ObjectExpression;
import ast.primary.Property;
import ast.primary.SpreadElement;
import ast.primary.Super;
import ast.primary.TemplateElement;
import ast.primary.TemplateLiteral;
import ast.primary.ThisExpression;
import generated.JSLexer;
import generated.JSParser;
import generated.JSParserBaseVisitor;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.RuleNode;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PrimaryBuilder extends JSParserBaseVisitor<ASTNode> {
    /** Visit a list-producing rule. Callers handle absent optional rules separately. */
    protected List<ASTNode> visitList(ParseTree ctx) {
        Objects.requireNonNull(ctx, "visitList requires a present parse-tree context");
        ASTNode result = visit(ctx);
        if (result instanceof NodeList list) return list.getNodes();
        String actual = result == null ? "null" : result.getClass().getSimpleName();
        throw new IllegalStateException("Expected NodeList from " + ctx.getClass().getSimpleName()
                + ", got " + actual);
    }

    // ---------- leaves ----------

    @Override
    public ASTNode visitIdentifierNameNode(JSParser.IdentifierNameNodeContext ctx) {
        return new Identifier(ctx.getText());
    }

    @Override
    public ASTNode visitPropertyNameNode(JSParser.PropertyNameNodeContext ctx) {
        return new Identifier(ctx.getText());
    }

    @Override
    public ASTNode visitLiteralValueNode(JSParser.LiteralValueNodeContext ctx) {
        // Keep the source spelling, including quotes and numeric prefixes.
        return new Literal(ctx.getText());
    }

    // ---------- primary ----------

    @Override
    public ASTNode visitLiteralPrimaryNode(JSParser.LiteralPrimaryNodeContext ctx) {
        return visit(ctx.literal());
    }

    @Override
    public ASTNode visitFunctionPrimaryNode(JSParser.FunctionPrimaryNodeContext ctx) {
        return visit(ctx.functionExpression());
    }

    @Override
    public ASTNode visitIdentifierPrimaryNode(JSParser.IdentifierPrimaryNodeContext ctx) {
        return visit(ctx.identifier());
    }

    @Override
    public ASTNode visitThisPrimaryNode(JSParser.ThisPrimaryNodeContext ctx) {
        return new ThisExpression();
    }

    @Override
    public ASTNode visitSuperPrimaryNode(JSParser.SuperPrimaryNodeContext ctx) {
        return new Super();
    }

    @Override
    public ASTNode visitClassPrimaryNode(JSParser.ClassPrimaryNodeContext ctx) {
        return visit(ctx.classExpression());
    }

    @Override
    public ASTNode visitTemplatePrimaryNode(JSParser.TemplatePrimaryNodeContext ctx) {
        return visit(ctx.templateLiteral());
    }

    @Override
    public ASTNode visitRegexPrimaryNode(JSParser.RegexPrimaryNodeContext ctx) {
        return new Literal(ctx.REGEX_LITERAL().getText());
    }

    @Override
    public ASTNode visitImportPrimaryNode(JSParser.ImportPrimaryNodeContext ctx) {
        return new ImportExpression(visit(ctx.assignmentExpression()));
    }

    @Override
    public ASTNode visitParenthesizedPrimaryNode(JSParser.ParenthesizedPrimaryNodeContext ctx) {
        // Parentheses only group; the tree shape already records that.
        return visit(ctx.expression());
    }

    @Override
    public ASTNode visitArrayPrimaryNode(JSParser.ArrayPrimaryNodeContext ctx) {
        return visit(ctx.arrayLiteral());
    }

    @Override
    public ASTNode visitObjectPrimaryNode(JSParser.ObjectPrimaryNodeContext ctx) {
        return visit(ctx.objectLiteral());
    }

    // ---------- arrays ----------

    @Override
    public ASTNode visitArrayLiteralNode(JSParser.ArrayLiteralNodeContext ctx) {
        List<ASTNode> elements = new ArrayList<>();
        ASTNode pending = null;
        for (ParseTree child : ctx.children) {
            if (child instanceof JSParser.ArgumentContext) {
                pending = visit(child);
            } else if (child instanceof TerminalNode token
                    && token.getSymbol().getType() == JSLexer.COMMA) {
                elements.add(pending); // null here means a hole
                pending = null;
            }
        }
        if (pending != null) elements.add(pending); // a trailing comma adds nothing
        return new ArrayExpression(elements);
    }

    // ---------- objects ----------

    @Override
    public ASTNode visitObjectLiteralNode(JSParser.ObjectLiteralNodeContext ctx) {
        List<ASTNode> properties = new ArrayList<>();
        for (var property : ctx.property()) properties.add(visit(property));
        return new ObjectExpression(properties);
    }

    @Override
    public ASTNode visitKeyValuePropertyNode(JSParser.KeyValuePropertyNodeContext ctx) {
        boolean computed = ctx.propertyKey() instanceof JSParser.ComputedPropertyKeyNodeContext;
        return new Property(visit(ctx.propertyKey()), visit(ctx.assignmentExpression()), computed, false);
    }

    @Override
    public ASTNode visitShorthandPropertyNode(JSParser.ShorthandPropertyNodeContext ctx) {
        ASTNode name = visit(ctx.identifier());
        return new Property(name, name, false, true);
    }

    @Override
    public ASTNode visitSpreadPropertyNode(JSParser.SpreadPropertyNodeContext ctx) {
        return new SpreadElement(visit(ctx.assignmentExpression()));
    }

    @Override
    public ASTNode visitMethodPropertyNode(JSParser.MethodPropertyNodeContext ctx) {
        // Contract: the methodDefinition visitor (Omar) returns a Property here.
        return visit(ctx.methodDefinition());
    }

    @Override
    public ASTNode visitNamedPropertyKeyNode(JSParser.NamedPropertyKeyNodeContext ctx) {
        return visit(ctx.propertyName());
    }

    @Override
    public ASTNode visitLiteralPropertyKeyNode(JSParser.LiteralPropertyKeyNodeContext ctx) {
        return new Literal(ctx.getText());
    }

    @Override
    public ASTNode visitComputedPropertyKeyNode(JSParser.ComputedPropertyKeyNodeContext ctx) {
        return visit(ctx.assignmentExpression());
    }

    // ---------- templates ----------

    @Override
    public ASTNode visitTemplateLiteralNode(JSParser.TemplateLiteralNodeContext ctx) {
        List<ASTNode> quasis = new ArrayList<>();
        List<ASTNode> expressions = new ArrayList<>();
        StringBuilder raw = new StringBuilder();
        for (ParseTree child : ctx.children) {
            if (child instanceof JSParser.ExpressionContext) {
                expressions.add(visit(child));
                continue;
            }
            switch (((TerminalNode) child).getSymbol().getType()) {
                case JSLexer.TEMPLATE_TEXT, JSLexer.TEMPLATE_ESCAPE, JSLexer.TEMPLATE_DOLLAR ->
                        raw.append(child.getText());
                case JSLexer.TEMPLATE_INTERPOLATION_START -> {
                    quasis.add(templateElement(raw, false));
                    raw.setLength(0);
                }
                default -> { } // the backticks and the closing }
            }
        }
        quasis.add(templateElement(raw, true)); // always one more quasi than expressions
        return new TemplateLiteral(quasis, expressions);
    }

    private static TemplateElement templateElement(StringBuilder raw, boolean tail) {
        return new TemplateElement(raw.toString().replace("\r\n", "\n").replace('\r', '\n'), tail);
    }

    // ---------- arguments (used by Masa's call / new visitors) ----------

    @Override
    public ASTNode visitArgumentsNode(JSParser.ArgumentsNodeContext ctx) {
        List<ASTNode> arguments = new ArrayList<>();
        for (var argument : ctx.argument()) arguments.add(visit(argument));
        return new NodeList(arguments);
    }

    @Override
    public ASTNode visitArgumentNode(JSParser.ArgumentNodeContext ctx) {
        ASTNode value = visit(ctx.assignmentExpression());
        return ctx.ELLIPSIS() == null ? value : new SpreadElement(value);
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
