package visitor;

import ast.ASTNode;
import ast.declarations.ArrayPattern;
import ast.declarations.ObjectPattern;
import ast.declarations.Program;
import ast.declarations.VariableDeclaration;
import ast.declarations.VariableDeclarator;
import ast.functions.AssignmentPattern;
import ast.functions.RestElement;
import ast.primary.Property;
import generated.JSParser;
import org.antlr.v4.runtime.ParserRuleContext;

import java.util.ArrayList;
import java.util.List;

public class ASTBuilder extends ModuleBuilder {
    @Override
    public Program visitProgram(JSParser.ProgramContext ctx) {
        List<ASTNode> body = new ArrayList<>();
        // Iterate rules in source order so imports and exports stay interleaved.
        for (ParserRuleContext item : ctx.getRuleContexts(ParserRuleContext.class)) {
            body.add(visit(item));
        }
        return new Program(body);
    }

    @Override
    public ASTNode visitLetVarDeclarationNode(JSParser.LetVarDeclarationNodeContext ctx) {
        List<ASTNode> declarations = new ArrayList<>();
        for (var item : ctx.variableDeclarator()) declarations.add(visit(item));
        return new VariableDeclaration(ctx.getStart().getText(), declarations);
    }

    @Override
    public ASTNode visitConstDeclarationNode(JSParser.ConstDeclarationNodeContext ctx) {
        List<ASTNode> declarations = new ArrayList<>();
        for (var item : ctx.constDeclarator()) declarations.add(visit(item));
        return new VariableDeclaration(ctx.CONST().getText(), declarations);
    }

    @Override
    public ASTNode visitIdentifierDeclaratorNode(JSParser.IdentifierDeclaratorNodeContext ctx) {
        ASTNode init = ctx.assignmentExpression() == null ? null : visit(ctx.assignmentExpression());
        return new VariableDeclarator(visit(ctx.identifier()), init);
    }

    @Override
    public ASTNode visitPatternDeclaratorNode(JSParser.PatternDeclaratorNodeContext ctx) {
        return new VariableDeclarator(visit(ctx.bindingPattern()), visit(ctx.assignmentExpression()));
    }

    @Override
    public ASTNode visitConstDeclaratorNode(JSParser.ConstDeclaratorNodeContext ctx) {
        return new VariableDeclarator(visit(ctx.bindingTarget()), visit(ctx.assignmentExpression()));
    }

    @Override
    public ASTNode visitBindingIdentifierNode(JSParser.BindingIdentifierNodeContext ctx) {
        return visit(ctx.identifier());
    }

    @Override
    public ASTNode visitBindingPatternNode(JSParser.BindingPatternNodeContext ctx) {
        return visit(ctx.bindingPattern());
    }

    @Override
    public ASTNode visitArrayPatternNode(JSParser.ArrayPatternNodeContext ctx) {
        List<ASTNode> elements = new ArrayList<>();
        var bindings = ctx.bindingElement();
        int index = 0;
        // Only direct commas end slots. A trailing comma creates no extra slot.
        for (var comma : ctx.COMMA()) {
            if (index < bindings.size() && bindings.get(index).getStart().getTokenIndex()
                    < comma.getSymbol().getTokenIndex()) {
                elements.add(visit(bindings.get(index++)));
            } else {
                elements.add(null);
            }
        }
        if (index < bindings.size()) elements.add(visit(bindings.get(index)));
        if (ctx.ELLIPSIS() != null) elements.add(new RestElement(visit(ctx.bindingTarget())));
        return new ArrayPattern(elements);
    }

    @Override
    public ASTNode visitObjectPatternNode(JSParser.ObjectPatternNodeContext ctx) {
        List<ASTNode> properties = new ArrayList<>();
        for (var property : ctx.bindingProperty()) properties.add(visit(property));
        if (ctx.ELLIPSIS() != null) properties.add(new RestElement(visit(ctx.identifier())));
        return new ObjectPattern(properties);
    }

    @Override
    public ASTNode visitBindingElementNode(JSParser.BindingElementNodeContext ctx) {
        ASTNode target = visit(ctx.bindingTarget());
        return ctx.assignmentExpression() == null ? target
                : new AssignmentPattern(target, visit(ctx.assignmentExpression()));
    }

    @Override
    public ASTNode visitKeyedBindingPropertyNode(JSParser.KeyedBindingPropertyNodeContext ctx) {
        boolean computed = ctx.propertyKey() instanceof JSParser.ComputedPropertyKeyNodeContext;
        return new Property(visit(ctx.propertyKey()), visit(ctx.bindingElement()), computed, false);
    }

    @Override
    public ASTNode visitShorthandBindingPropertyNode(JSParser.ShorthandBindingPropertyNodeContext ctx) {
        ASTNode key = visit(ctx.identifier());
        ASTNode value = ctx.assignmentExpression() == null ? key
                : new AssignmentPattern(key, visit(ctx.assignmentExpression()));
        return new Property(key, value, false, true);
    }
}
