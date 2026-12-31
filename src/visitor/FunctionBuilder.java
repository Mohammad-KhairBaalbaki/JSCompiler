package visitor;

import ast.*;
import generated.JSParser;
import java.util.List;
import java.util.ArrayList;
import ast.functions.*;

public class FunctionBuilder extends StatementBuilder {

    @Override
    public ASTNode visitParametersNode(JSParser.ParametersNodeContext ctx) {
        List<ASTNode> params = new ArrayList<>();
        for (var p : ctx.parameter()) params.add(visit(p));
        if (ctx.restParameter() != null) params.add(visit(ctx.restParameter()));
        return new NodeList(params);
    }

    @Override
    public ASTNode visitParamNode(JSParser.ParamNodeContext ctx) {
        ASTNode target = visit(ctx.bindingTarget());
        if (ctx.assignmentExpression() != null) {
            return new AssignmentPattern(target, visit(ctx.assignmentExpression()));
        }
        return target;
    }

    @Override
    public ASTNode visitRestParamNode(JSParser.RestParamNodeContext ctx) {
        return new RestElement(visit(ctx.bindingTarget()));
    }

    @Override
    public ASTNode visitFuncDeclNode(JSParser.FuncDeclNodeContext ctx) {
        ASTNode id = visit(ctx.identifier());
        List<ASTNode> params = visitList(ctx.parameters());
        ASTNode body = visit(ctx.block());
        return new FunctionDeclaration(id, params, body,
                ctx.ASYNC() != null, ctx.MUL() != null);
    }

    @Override
    public ASTNode visitFuncExprNode(JSParser.FuncExprNodeContext ctx) {
        ASTNode id = ctx.identifier() != null ? visit(ctx.identifier()) : null;
        List<ASTNode> params = visitList(ctx.parameters());
        ASTNode body = visit(ctx.block());
        return new FunctionExpression(id, params, body,
                ctx.ASYNC() != null, ctx.MUL() != null);
    }

    @Override
    public ASTNode visitArrowFuncNode(JSParser.ArrowFuncNodeContext ctx) {
        List<ASTNode> params;
        if (ctx.identifier() != null) {
            params = List.of(visit(ctx.identifier()));
        } else {
            params = visitList(ctx.parameters());
        }
        ASTNode body = ctx.block() != null
                ? visit(ctx.block())
                : visit(ctx.assignmentExpression());
        return new ArrowFunctionExpression(params, body, ctx.ASYNC() != null);
    }
}