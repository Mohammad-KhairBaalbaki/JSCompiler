package visitor;

import ast.ASTNode;
import ast.declarations.VariableDeclaration;
import ast.declarations.VariableDeclarator;
import ast.statements.*;
import generated.JSParser;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;

import java.util.ArrayList;
import java.util.List;

public class StatementBuilder extends ExpressionBuilder {
    // returns null if the child is missing
    private ASTNode visitOptional(ParserRuleContext ctx) {
        return ctx == null ? null : visit(ctx);
    }

    private List<ASTNode> visitStatements(List<JSParser.StatementContext> statements) {
        List<ASTNode> nodes = new ArrayList<>();
        for (var statement : statements) nodes.add(visit(statement));
        return nodes;
    }

    // pass nodes

    @Override
    public ASTNode visitBlockPassNode(JSParser.BlockPassNodeContext ctx) {
        return visit(ctx.block());
    }

    @Override
    public ASTNode visitClassDeclarationPassNode(JSParser.ClassDeclarationPassNodeContext ctx) {
        return visit(ctx.classDeclaration());
    }

    @Override
    public ASTNode visitLabeledStatementPassNode(JSParser.LabeledStatementPassNodeContext ctx) {
        return visit(ctx.labelledStatement());
    }

    @Override
    public ASTNode visitForEachStatementPassNode(JSParser.ForEachStatementPassNodeContext ctx) {
        return visit(ctx.forEachStatement());
    }

    @Override
    public ASTNode visitFunctionDeclarationPassNode(JSParser.FunctionDeclarationPassNodeContext ctx) {
        return visit(ctx.functionDeclaration());
    }

    @Override
    public ASTNode visitIfStatementPassNode(JSParser.IfStatementPassNodeContext ctx) {
        return visit(ctx.ifStatement());
    }

    @Override
    public ASTNode visitSwitchStatementPassNode(JSParser.SwitchStatementPassNodeContext ctx) {
        return visit(ctx.switchStatement());
    }

    @Override
    public ASTNode visitTryStatementPassNode(JSParser.TryStatementPassNodeContext ctx) {
        return visit(ctx.tryStatement());
    }

    @Override
    public ASTNode visitForStatementPassNode(JSParser.ForStatementPassNodeContext ctx) {
        return visit(ctx.forStatement());
    }

    @Override
    public ASTNode visitWhileStatementPassNode(JSParser.WhileStatementPassNodeContext ctx) {
        return visit(ctx.whileStatement());
    }

    @Override
    public ASTNode visitDoWhileStatementPassNode(JSParser.DoWhileStatementPassNodeContext ctx) {
        return visit(ctx.doWhileStatement());
    }

    @Override
    public ASTNode visitReturnStatementPassNode(JSParser.ReturnStatementPassNodeContext ctx) {
        return visit(ctx.returnStatement());
    }

    @Override
    public ASTNode visitBreakStatementPassNode(JSParser.BreakStatementPassNodeContext ctx) {
        return visit(ctx.breakStatement());
    }

    @Override
    public ASTNode visitContinueStatementPassNode(JSParser.ContinueStatementPassNodeContext ctx) {
        return visit(ctx.continueStatement());
    }

    @Override
    public ASTNode visitEmptyStatementPassNode(JSParser.EmptyStatementPassNodeContext ctx) {
        return visit(ctx.emptyStatement());
    }

    @Override
    public ASTNode visitExpressionStatementPassNode(JSParser.ExpressionStatementPassNodeContext ctx) {
        return visit(ctx.expressionStatement());
    }

    @Override
    public ASTNode visitVariableStatementNode(JSParser.VariableStatementNodeContext ctx) {
        return visit(ctx.variableDeclaration());
    }

    // simple statements

    @Override
    public ASTNode visitThrowStatementNode(JSParser.ThrowStatementNodeContext ctx) {
        return new ThrowStatement(visit(ctx.expression()));
    }

    @Override
    public ASTNode visitDebuggerStatementNode(JSParser.DebuggerStatementNodeContext ctx) {
        return new DebuggerStatement();
    }

    @Override
    public ASTNode visitBlockStatementNode(JSParser.BlockStatementNodeContext ctx) {
        return new BlockStatement(visitStatements(ctx.statement()));
    }

    // no node for the end of a statement
    @Override
    public ASTNode visitSemicolonEndNode(JSParser.SemicolonEndNodeContext ctx) {
        return null;
    }

    @Override
    public ASTNode visitAutomaticEndNode(JSParser.AutomaticEndNodeContext ctx) {
        return null;
    }

    @Override
    public ASTNode visitEmptyStatementNode(JSParser.EmptyStatementNodeContext ctx) {
        return new EmptyStatement();
    }

    @Override
    public ASTNode visitExpressionStatementNode(JSParser.ExpressionStatementNodeContext ctx) {
        return new ExpressionStatement(visit(ctx.expression()));
    }

    @Override
    public ASTNode visitReturnStatementNode(JSParser.ReturnStatementNodeContext ctx) {
        return new ReturnStatement(visitOptional(ctx.expression()));
    }

    @Override
    public ASTNode visitBreakStatementNode(JSParser.BreakStatementNodeContext ctx) {
        return new BreakStatement(visitOptional(ctx.identifier()));
    }

    @Override
    public ASTNode visitContinueStatementNode(JSParser.ContinueStatementNodeContext ctx) {
        return new ContinueStatement(visitOptional(ctx.identifier()));
    }

    @Override
    public ASTNode visitLabeledStatementNode(JSParser.LabeledStatementNodeContext ctx) {
        return new LabeledStatement(visit(ctx.identifier()), visit(ctx.statement()));
    }

    // if and switch

    @Override
    public ASTNode visitIfStatementNode(JSParser.IfStatementNodeContext ctx) {
        ASTNode test = visit(ctx.expression());
        ASTNode consequent = visit(ctx.statement(0));
        ASTNode alternate = visitOptional(ctx.statement(1));
        return new IfStatement(test, consequent, alternate);
    }

    @Override
    public ASTNode visitSwitchStatementNode(JSParser.SwitchStatementNodeContext ctx) {
        List<ASTNode> cases = new ArrayList<>();
        // keep the order, default can be in the middle
        for (ParseTree child : ctx.children) {
            if (child instanceof JSParser.CaseClauseContext || child instanceof JSParser.DefaultClauseContext) {
                cases.add(visit(child));
            }
        }
        return new SwitchStatement(visit(ctx.expression()), cases);
    }

    @Override
    public ASTNode visitSwitchCaseNode(JSParser.SwitchCaseNodeContext ctx) {
        return new SwitchCase(visit(ctx.expression()), visitStatements(ctx.statement()));
    }

    @Override
    public ASTNode visitDefaultCaseNode(JSParser.DefaultCaseNodeContext ctx) {
        return new SwitchCase(null, visitStatements(ctx.statement()));
    }

    // try / catch / finally

    @Override
    public ASTNode visitTryStatementNode(JSParser.TryStatementNodeContext ctx) {
        return new TryStatement(visit(ctx.block()), visitOptional(ctx.catchClause()),
                visitOptional(ctx.finallyClause()));
    }

    @Override
    public ASTNode visitCatchClauseNode(JSParser.CatchClauseNodeContext ctx) {
        return new CatchClause(visitOptional(ctx.bindingTarget()), visit(ctx.block()));
    }

    // finally returns only its block
    @Override
    public ASTNode visitFinallyClauseNode(JSParser.FinallyClauseNodeContext ctx) {
        return visit(ctx.block());
    }

    // loops

    @Override
    public ASTNode visitWhileStatementNode(JSParser.WhileStatementNodeContext ctx) {
        return new WhileStatement(visit(ctx.expression()), visit(ctx.statement()));
    }

    @Override
    public ASTNode visitDoWhileStatementNode(JSParser.DoWhileStatementNodeContext ctx) {
        return new DoWhileStatement(visit(ctx.statement()), visit(ctx.expression()));
    }

    @Override
    public ASTNode visitForStatementNode(JSParser.ForStatementNodeContext ctx) {
        // any part of the for can be empty
        return new ForStatement(visitOptional(ctx.forInit()), visitOptional(ctx.test),
                visitOptional(ctx.update), visit(ctx.statement()));
    }

    @Override
    public ASTNode visitForInitDeclarationNode(JSParser.ForInitDeclarationNodeContext ctx) {
        return visit(ctx.variableDeclaration());
    }

    @Override
    public ASTNode visitForInitExpressionNode(JSParser.ForInitExpressionNodeContext ctx) {
        return visit(ctx.expression());
    }

    @Override
    public ASTNode visitForEachStatementNode(JSParser.ForEachStatementNodeContext ctx) {
        ASTNode left = visit(ctx.iterationTarget());
        ASTNode body = visit(ctx.statement());
        if (ctx.IN() != null) return new ForInStatement(left, visit(ctx.expression()), body);
        return new ForOfStatement(left, visit(ctx.assignmentExpression()), body, false);
    }

    @Override
    public ASTNode visitForAwaitStatementNode(JSParser.ForAwaitStatementNodeContext ctx) {
        return new ForOfStatement(visit(ctx.iterationTarget()), visit(ctx.assignmentExpression()),
                visit(ctx.statement()), true);
    }

    // for (let x of arr)
    @Override
    public ASTNode visitForEachDeclarationNode(JSParser.ForEachDeclarationNodeContext ctx) {
        return new VariableDeclaration(ctx.getStart().getText(),
                List.of(new VariableDeclarator(visit(ctx.bindingTarget()), null)));
    }

    @Override
    public ASTNode visitForEachTargetNode(JSParser.ForEachTargetNodeContext ctx) {
        return visit(ctx.assignmentTarget());
    }

    @Override
    public ASTNode visitForEachPatternNode(JSParser.ForEachPatternNodeContext ctx) {
        return visit(ctx.bindingPattern());
    }
}
