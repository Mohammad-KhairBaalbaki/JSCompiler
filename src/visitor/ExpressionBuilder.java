
package visitor;

import ast.ASTNode;
import ast.expressions.BinaryExpression;
import generated.JSParser;
import ast.expressions.LogicalExpression;
import ast.expressions.UnaryExpression;
import ast.expressions.UpdateExpression;
import ast.expressions.AwaitExpression;
import ast.expressions.ConditionalExpression;
import ast.expressions.AssignmentExpression;
import ast.expressions.SequenceExpression;
import java.util.ArrayList;
import java.util.List;
import ast.expressions.YieldExpression;
import ast.TodoNode;
import ast.primary.Identifier;
import ast.expressions.MemberExpression;
import ast.expressions.CallExpression;
import ast.expressions.NewExpression;
import ast.expressions.SpreadElement;
import ast.expressions.OptionalCallExpression;


public class ExpressionBuilder extends PrimaryBuilder {

    @Override
    public ASTNode visitAddPassNode(JSParser.AddPassNodeContext ctx) {
        return visit(ctx.multiplicativeExpression());
    }

    @Override
    public ASTNode visitAddNode(JSParser.AddNodeContext ctx) {
        ASTNode left = visit(ctx.additiveExpression());
        ASTNode right = visit(ctx.multiplicativeExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitExponentiationPassNode(JSParser.ExponentiationPassNodeContext ctx) {
        return visit(ctx.unaryExpression());
    }

    @Override
    public ASTNode visitExponentiationNode(JSParser.ExponentiationNodeContext ctx) {
        ASTNode left = visit(ctx.updateExpression());
        ASTNode right = visit(ctx.exponentiationExpression());

        return new BinaryExpression(left, ctx.POW().getText(), right);
    }

    @Override
    public ASTNode visitMultiplicativePassNode(JSParser.MultiplicativePassNodeContext ctx) {
        return visit(ctx.exponentiationExpression());
    }

    @Override
    public ASTNode visitMultiplicativeNode(JSParser.MultiplicativeNodeContext ctx) {
        ASTNode left = visit(ctx.multiplicativeExpression());
        ASTNode right = visit(ctx.exponentiationExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitShiftPassNode(JSParser.ShiftPassNodeContext ctx) {
        return visit(ctx.additiveExpression());
    }

    @Override
    public ASTNode visitShiftNode(JSParser.ShiftNodeContext ctx) {
        ASTNode left = visit(ctx.shiftExpression());
        ASTNode right = visit(ctx.additiveExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitRelationalPassNode(JSParser.RelationalPassNodeContext ctx) {
        return visit(ctx.shiftExpression());
    }

    @Override
    public ASTNode visitRelationalNode(JSParser.RelationalNodeContext ctx) {
        ASTNode left = visit(ctx.relationalExpression());
        ASTNode right = visit(ctx.shiftExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitEqualityPassNode(JSParser.EqualityPassNodeContext ctx) {
        return visit(ctx.relationalExpression());
    }

    @Override
    public ASTNode visitEqualityNode(JSParser.EqualityNodeContext ctx) {
        ASTNode left = visit(ctx.equalityExpression());
        ASTNode right = visit(ctx.relationalExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitBitwiseAndPassNode(JSParser.BitwiseAndPassNodeContext ctx) {
        return visit(ctx.equalityExpression());
    }

    @Override
    public ASTNode visitBitwiseAndNode(JSParser.BitwiseAndNodeContext ctx) {
        ASTNode left = visit(ctx.bitwiseANDExpression());
        ASTNode right = visit(ctx.equalityExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitBitwiseXorPassNode(JSParser.BitwiseXorPassNodeContext ctx) {
        return visit(ctx.bitwiseANDExpression());
    }

    @Override
    public ASTNode visitBitwiseXorNode(JSParser.BitwiseXorNodeContext ctx) {
        ASTNode left = visit(ctx.bitwiseXORExpression());
        ASTNode right = visit(ctx.bitwiseANDExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitBitwiseOrPassNode(JSParser.BitwiseOrPassNodeContext ctx) {
        return visit(ctx.bitwiseXORExpression());
    }

    @Override
    public ASTNode visitBitwiseOrNode(JSParser.BitwiseOrNodeContext ctx) {
        ASTNode left = visit(ctx.bitwiseORExpression());
        ASTNode right = visit(ctx.bitwiseXORExpression());

        return new BinaryExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitLogicalAndPassNode(JSParser.LogicalAndPassNodeContext ctx) {
        return visit(ctx.bitwiseORExpression());
    }

    @Override
    public ASTNode visitLogicalAndNode(JSParser.LogicalAndNodeContext ctx) {
        ASTNode left = visit(ctx.logicalANDExpression());
        ASTNode right = visit(ctx.bitwiseORExpression());

        return new LogicalExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitLogicalOrPassNode(JSParser.LogicalOrPassNodeContext ctx) {
        return visit(ctx.logicalANDExpression());
    }

    @Override
    public ASTNode visitLogicalOrNode(JSParser.LogicalOrNodeContext ctx) {
        ASTNode left = visit(ctx.logicalORExpression());
        ASTNode right = visit(ctx.logicalANDExpression());

        return new LogicalExpression(left, ctx.op.getText(), right);
    }

    @Override
    public ASTNode visitCoalesceShortCircuitPassNode(
            JSParser.CoalesceShortCircuitPassNodeContext ctx) {
        return visit(ctx.coalesceExpression());
    }

    @Override
    public ASTNode visitLogicalOrShortCircuitPassNode(
            JSParser.LogicalOrShortCircuitPassNodeContext ctx) {
        return visit(ctx.logicalORExpression());
    }

    @Override
    public ASTNode visitCoalesceNode(JSParser.CoalesceNodeContext ctx) {
        ASTNode result = visit(ctx.bitwiseORExpression(0));

        for (int i = 1; i < ctx.bitwiseORExpression().size(); i++) {
            ASTNode right = visit(ctx.bitwiseORExpression(i));

            result = new LogicalExpression(
                    result,
                    ctx.NULLISH(i - 1).getText(),
                    right
            );
        }

        return result;
    }

    @Override
    public ASTNode visitUnaryPassNode(JSParser.UnaryPassNodeContext ctx) {
        return visit(ctx.updateExpression());
    }

    @Override
    public ASTNode visitUnaryOperatorNode(JSParser.UnaryOperatorNodeContext ctx) {
        ASTNode argument = visit(ctx.unaryExpression());

        return new UnaryExpression(ctx.op.getText(), argument);
    }

    @Override
    public ASTNode visitUpdatePassNode(JSParser.UpdatePassNodeContext ctx) {
        return visit(ctx.memberExpression());
    }

    @Override
    public ASTNode visitPrefixUpdateNode(JSParser.PrefixUpdateNodeContext ctx) {
        ASTNode argument = visit(ctx.updateTarget());

        String operator = ctx.INCREMENT() != null
                ? ctx.INCREMENT().getText()
                : ctx.DECREMENT().getText();

        return new UpdateExpression(operator, true, argument);
    }

    @Override
    public ASTNode visitPostfixUpdateNode(JSParser.PostfixUpdateNodeContext ctx) {
        ASTNode argument = visit(ctx.updateTarget());

        String operator = ctx.INCREMENT() != null
                ? ctx.INCREMENT().getText()
                : ctx.DECREMENT().getText();

        return new UpdateExpression(operator, false, argument);
    }


    @Override
    public ASTNode visitAwaitPassNode(JSParser.AwaitPassNodeContext ctx) {
        return visit(ctx.awaitExpression());
    }

    @Override
    public ASTNode visitAwaitExpression(JSParser.AwaitExpressionContext ctx) {
        ASTNode argument = visit(ctx.unaryExpression());

        return new AwaitExpression(argument);
    }

    @Override
    public ASTNode visitConditionalPassNode(JSParser.ConditionalPassNodeContext ctx) {
        return visit(ctx.conditionalExpression());
    }

    @Override
    public ASTNode visitConditionalNode(JSParser.ConditionalNodeContext ctx) {
        ASTNode test = visit(ctx.shortCircuitExpression());

        if (ctx.QUESTION() == null) {
            return test;
        }

        ASTNode consequent = visit(ctx.assignmentExpression(0));
        ASTNode alternate = visit(ctx.assignmentExpression(1));

        return new ConditionalExpression(test, consequent, alternate);
    }

    @Override
    public ASTNode visitAssignmentNode(JSParser.AssignmentNodeContext ctx) {
        ASTNode left = visit(ctx.assignmentTarget());
        ASTNode right = visit(ctx.assignmentExpression());

        return new AssignmentExpression(
                left,
                ctx.assignmentOperator().getText(),
                right
        );
    }

    @Override
    public ASTNode visitDestructuringAssignmentNode(
            JSParser.DestructuringAssignmentNodeContext ctx) {

        ASTNode left = visit(ctx.bindingPattern());
        ASTNode right = visit(ctx.assignmentExpression());

        return new AssignmentExpression(left, "=", right);
    }

    @Override
    public ASTNode visitExpression(JSParser.ExpressionContext ctx) {
        List<ASTNode> expressions = new ArrayList<>();

        for (JSParser.AssignmentExpressionContext expression
                : ctx.assignmentExpression()) {
            expressions.add(visit(expression));
        }

        if (expressions.size() == 1) {
            return expressions.get(0);
        }

        return new SequenceExpression(expressions);
    }

    @Override
    public ASTNode visitYieldPassNode(JSParser.YieldPassNodeContext ctx) {
        return visit(ctx.yieldExpression());
    }

    @Override
    public ASTNode visitYieldExpression(JSParser.YieldExpressionContext ctx) {
        ASTNode argument = ctx.assignmentExpression() == null
                ? null
                : visit(ctx.assignmentExpression());

        boolean delegate = ctx.MUL() != null;

        return new YieldExpression(argument, delegate);
    }


    @Override
    public ASTNode visitMemberPrimaryNode(JSParser.MemberPrimaryNodeContext ctx) {
        return visit(ctx.primary());
    }

    @Override
    public ASTNode visitMemberAccessNode(JSParser.MemberAccessNodeContext ctx) {
        ASTNode object = visit(ctx.memberExpression());

        ASTNode property = new Identifier(
                ctx.propertyName() != null
                        ? ctx.propertyName().getText()
                        : ctx.PRIVATE_IDENTIFIER().getText()
        );

        return new MemberExpression(object, property, false, false);
    }

    @Override
    public ASTNode visitComputedMemberExpressionNode(
            JSParser.ComputedMemberExpressionNodeContext ctx) {

        ASTNode object = visit(ctx.memberExpression());
        ASTNode property = visit(ctx.expression());

        return new MemberExpression(object, property, true, false);
    }

    @Override
    public ASTNode visitOptionalMemberExpressionNode(
            JSParser.OptionalMemberExpressionNodeContext ctx) {

        ASTNode object = visit(ctx.memberExpression());

        // Optional call: object?.(...)
        if (ctx.arguments() != null) {
            List<ASTNode> arguments = buildArguments(ctx.arguments());

            return new OptionalCallExpression(object, arguments);
        }

        // Optional property access: object?.property
        if (ctx.propertyName() != null) {
            ASTNode property = new Identifier(ctx.propertyName().getText());

            return new MemberExpression(object, property, false, true);
        }

        // Optional computed access: object?.[expression]
        if (ctx.OPEN_BRACKET() != null) {
            ASTNode property = visit(ctx.expression());

            return new MemberExpression(object, property, true, true);
        }

        return new TodoNode("OptionalMemberExpression");
    }

    private List<ASTNode> buildArguments(JSParser.ArgumentsContext ctx) {
        List<ASTNode> arguments = new ArrayList<>();

        for (JSParser.ArgumentContext argument : ctx.argument()) {
            ASTNode value = visit(argument.assignmentExpression());

            if (argument.ELLIPSIS() != null) {
                value = new SpreadElement(value);
            }

            arguments.add(value);
        }

        return arguments;
    }

    @Override
    public ASTNode visitCallExpressionNode(JSParser.CallExpressionNodeContext ctx) {
        ASTNode callee = visit(ctx.memberExpression());
        List<ASTNode> arguments = buildArguments(ctx.arguments());

        return new CallExpression(callee, arguments);
    }

    @Override
    public ASTNode visitNewExpressionNode(
            JSParser.NewExpressionNodeContext ctx) {

        ASTNode callee = visit(ctx.newExpressionTarget());

        List<ASTNode> arguments = ctx.arguments() == null
                ? new ArrayList<>()
                : buildArguments(ctx.arguments());

        return new NewExpression(callee, arguments);
    }

    @Override
    public ASTNode visitNewTargetPrimaryNode(
            JSParser.NewTargetPrimaryNodeContext ctx) {
        return visit(ctx.primary());
    }

    @Override
    public ASTNode visitNewTargetMemberNode(
            JSParser.NewTargetMemberNodeContext ctx) {

        ASTNode object = visit(ctx.newExpressionTarget());

        ASTNode property = new Identifier(
                ctx.propertyName() != null
                        ? ctx.propertyName().getText()
                        : ctx.PRIVATE_IDENTIFIER().getText()
        );

        return new MemberExpression(object, property, false, false);
    }

    @Override
    public ASTNode visitNewTargetComputedNode(
            JSParser.NewTargetComputedNodeContext ctx) {

        ASTNode object = visit(ctx.newExpressionTarget());
        ASTNode property = visit(ctx.expression());

        return new MemberExpression(object, property, true, false);
    }



}
