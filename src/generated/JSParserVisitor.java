// Generated from src/grammar/JSParser.g4 by ANTLR 4.13.2
package generated;
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link JSParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface JSParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by the {@code Program}
	 * labeled alternative in {@link JSParser#prog}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(JSParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LetVarDeclarationNode}
	 * labeled alternative in {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLetVarDeclarationNode(JSParser.LetVarDeclarationNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstDeclarationNode}
	 * labeled alternative in {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDeclarationNode(JSParser.ConstDeclarationNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IdentifierDeclaratorNode}
	 * labeled alternative in {@link JSParser#variableDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifierDeclaratorNode(JSParser.IdentifierDeclaratorNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PatternDeclaratorNode}
	 * labeled alternative in {@link JSParser#variableDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPatternDeclaratorNode(JSParser.PatternDeclaratorNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ConstDeclaratorNode}
	 * labeled alternative in {@link JSParser#constDeclarator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConstDeclaratorNode(JSParser.ConstDeclaratorNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingIdentifierNode}
	 * labeled alternative in {@link JSParser#bindingTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingIdentifierNode(JSParser.BindingIdentifierNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingPatternNode}
	 * labeled alternative in {@link JSParser#bindingTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingPatternNode(JSParser.BindingPatternNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayPatternNode}
	 * labeled alternative in {@link JSParser#bindingPattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayPatternNode(JSParser.ArrayPatternNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ObjectPatternNode}
	 * labeled alternative in {@link JSParser#bindingPattern}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectPatternNode(JSParser.ObjectPatternNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BindingElementNode}
	 * labeled alternative in {@link JSParser#bindingElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBindingElementNode(JSParser.BindingElementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code KeyedBindingPropertyNode}
	 * labeled alternative in {@link JSParser#bindingProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitKeyedBindingPropertyNode(JSParser.KeyedBindingPropertyNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ShorthandBindingPropertyNode}
	 * labeled alternative in {@link JSParser#bindingProperty}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShorthandBindingPropertyNode(JSParser.ShorthandBindingPropertyNodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(JSParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#identifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIdentifier(JSParser.IdentifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#templateLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTemplateLiteral(JSParser.TemplateLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayLiteral(JSParser.ArrayLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#objectLiteral}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitObjectLiteral(JSParser.ObjectLiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#property}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProperty(JSParser.PropertyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#propertyKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyKey(JSParser.PropertyKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#literal}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLiteral(JSParser.LiteralContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#propertyName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPropertyName(JSParser.PropertyNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#arguments}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArguments(JSParser.ArgumentsContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#argument}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgument(JSParser.ArgumentContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#memberExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMemberExpression(JSParser.MemberExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#updateExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUpdateExpression(JSParser.UpdateExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#unaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryExpression(JSParser.UnaryExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#exponentiationExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExponentiationExpression(JSParser.ExponentiationExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMultiplicativeExpression(JSParser.MultiplicativeExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#additiveExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAdditiveExpression(JSParser.AdditiveExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#shiftExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShiftExpression(JSParser.ShiftExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#relationalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRelationalExpression(JSParser.RelationalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#equalityExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEqualityExpression(JSParser.EqualityExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#bitwiseANDExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitwiseANDExpression(JSParser.BitwiseANDExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#bitwiseXORExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitwiseXORExpression(JSParser.BitwiseXORExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#bitwiseORExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBitwiseORExpression(JSParser.BitwiseORExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#logicalANDExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalANDExpression(JSParser.LogicalANDExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#logicalORExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLogicalORExpression(JSParser.LogicalORExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#coalesceExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCoalesceExpression(JSParser.CoalesceExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#shortCircuitExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitShortCircuitExpression(JSParser.ShortCircuitExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#leftHandSideExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLeftHandSideExpression(JSParser.LeftHandSideExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#assignmentTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentTarget(JSParser.AssignmentTargetContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#updateTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUpdateTarget(JSParser.UpdateTargetContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#conditionalExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitConditionalExpression(JSParser.ConditionalExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#assignmentExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentExpression(JSParser.AssignmentExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignmentOperator(JSParser.AssignmentOperatorContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#awaitExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAwaitExpression(JSParser.AwaitExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#yieldExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitYieldExpression(JSParser.YieldExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#expression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpression(JSParser.ExpressionContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BlockPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockPassNode(JSParser.BlockPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableStatementNode(JSParser.VariableStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ClassDeclarationPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclarationPassNode(JSParser.ClassDeclarationPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LabeledStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabeledStatementPassNode(JSParser.LabeledStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ThrowStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitThrowStatementNode(JSParser.ThrowStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DebuggerStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDebuggerStatementNode(JSParser.DebuggerStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachStatementPassNode(JSParser.ForEachStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunctionDeclarationPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclarationPassNode(JSParser.FunctionDeclarationPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatementPassNode(JSParser.IfStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatementPassNode(JSParser.SwitchStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TryStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStatementPassNode(JSParser.TryStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatementPassNode(JSParser.ForStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatementPassNode(JSParser.WhileStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DoWhileStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStatementPassNode(JSParser.DoWhileStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatementPassNode(JSParser.ReturnStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BreakStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatementPassNode(JSParser.BreakStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ContinueStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatementPassNode(JSParser.ContinueStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EmptyStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStatementPassNode(JSParser.EmptyStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatementPassNode(JSParser.ExpressionStatementPassNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BlockStatementNode}
	 * labeled alternative in {@link JSParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlockStatementNode(JSParser.BlockStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SemicolonEndNode}
	 * labeled alternative in {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSemicolonEndNode(JSParser.SemicolonEndNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AutomaticEndNode}
	 * labeled alternative in {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAutomaticEndNode(JSParser.AutomaticEndNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code EmptyStatementNode}
	 * labeled alternative in {@link JSParser#emptyStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStatementNode(JSParser.EmptyStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ExpressionStatementNode}
	 * labeled alternative in {@link JSParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatementNode(JSParser.ExpressionStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code IfStatementNode}
	 * labeled alternative in {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatementNode(JSParser.IfStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchStatementNode}
	 * labeled alternative in {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatementNode(JSParser.SwitchStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code SwitchCaseNode}
	 * labeled alternative in {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchCaseNode(JSParser.SwitchCaseNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DefaultCaseNode}
	 * labeled alternative in {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultCaseNode(JSParser.DefaultCaseNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code TryStatementNode}
	 * labeled alternative in {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStatementNode(JSParser.TryStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CatchClauseNode}
	 * labeled alternative in {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClauseNode(JSParser.CatchClauseNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FinallyClauseNode}
	 * labeled alternative in {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClauseNode(JSParser.FinallyClauseNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForStatementNode}
	 * labeled alternative in {@link JSParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatementNode(JSParser.ForStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInitDeclarationNode}
	 * labeled alternative in {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInitDeclarationNode(JSParser.ForInitDeclarationNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForInitExpressionNode}
	 * labeled alternative in {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInitExpressionNode(JSParser.ForInitExpressionNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code WhileStatementNode}
	 * labeled alternative in {@link JSParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatementNode(JSParser.WhileStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code DoWhileStatementNode}
	 * labeled alternative in {@link JSParser#doWhileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStatementNode(JSParser.DoWhileStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ReturnStatementNode}
	 * labeled alternative in {@link JSParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatementNode(JSParser.ReturnStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code BreakStatementNode}
	 * labeled alternative in {@link JSParser#breakStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatementNode(JSParser.BreakStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ContinueStatementNode}
	 * labeled alternative in {@link JSParser#continueStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatementNode(JSParser.ContinueStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code LabeledStatementNode}
	 * labeled alternative in {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabeledStatementNode(JSParser.LabeledStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachStatementNode}
	 * labeled alternative in {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachStatementNode(JSParser.ForEachStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForAwaitStatementNode}
	 * labeled alternative in {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForAwaitStatementNode(JSParser.ForAwaitStatementNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachDeclarationNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachDeclarationNode(JSParser.ForEachDeclarationNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachTargetNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachTargetNode(JSParser.ForEachTargetNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ForEachPatternNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachPatternNode(JSParser.ForEachPatternNodeContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(JSParser.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameter(JSParser.ParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestParameter(JSParser.RestParameterContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionDeclaration(JSParser.FunctionDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunctionExpression(JSParser.FunctionExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFunction(JSParser.ArrowFunctionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassDeclaration(JSParser.ClassDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassExpression(JSParser.ClassExpressionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classBody}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassBody(JSParser.ClassBodyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#classElement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitClassElement(JSParser.ClassElementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#fieldDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFieldDefinition(JSParser.FieldDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#methodDefinition}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodDefinition(JSParser.MethodDefinitionContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#methodKey}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMethodKey(JSParser.MethodKeyContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#importDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportDeclaration(JSParser.ImportDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#moduleName}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitModuleName(JSParser.ModuleNameContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#importClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportClause(JSParser.ImportClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#importBindings}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportBindings(JSParser.ImportBindingsContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#importSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitImportSpecifier(JSParser.ImportSpecifierContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#exportDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportDeclaration(JSParser.ExportDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#exportSpecifier}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExportSpecifier(JSParser.ExportSpecifierContext ctx);
}