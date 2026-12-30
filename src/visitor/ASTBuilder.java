package visitor;

import ast.ASTNode;
import ast.declarations.Program;
import ast.declarations.VariableDeclaration;
import ast.declarations.VariableDeclarator;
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
    public ASTNode visitVariableDeclaration(JSParser.VariableDeclarationContext ctx) {
        List<ASTNode> declarations = new ArrayList<>();
        for (var item : ctx.variableDeclarator()) declarations.add(visit(item));
        for (var item : ctx.constDeclarator()) declarations.add(visit(item));
        return new VariableDeclaration(ctx.getStart().getText(), declarations);
    }

    @Override
    public ASTNode visitVariableDeclarator(JSParser.VariableDeclaratorContext ctx) {
        ASTNode id = ctx.identifier() != null ? visit(ctx.identifier()) : visit(ctx.bindingPattern());
        ASTNode init = ctx.assignmentExpression() == null ? null : visit(ctx.assignmentExpression());
        return new VariableDeclarator(id, init);
    }

    @Override
    public ASTNode visitConstDeclarator(JSParser.ConstDeclaratorContext ctx) {
        return new VariableDeclarator(visit(ctx.bindingTarget()), visit(ctx.assignmentExpression()));
    }
}
