// Generated from src/grammar/JSParser.g4 by ANTLR 4.13.2
package generated;
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JSParser}.
 */
public interface JSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by the {@code Program}
	 * labeled alternative in {@link JSParser#prog}.
	 * @param ctx the parse tree
	 */
	void enterProgram(JSParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Program}
	 * labeled alternative in {@link JSParser#prog}.
	 * @param ctx the parse tree
	 */
	void exitProgram(JSParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LetVarDeclarationNode}
	 * labeled alternative in {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterLetVarDeclarationNode(JSParser.LetVarDeclarationNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LetVarDeclarationNode}
	 * labeled alternative in {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitLetVarDeclarationNode(JSParser.LetVarDeclarationNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstDeclarationNode}
	 * labeled alternative in {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterConstDeclarationNode(JSParser.ConstDeclarationNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstDeclarationNode}
	 * labeled alternative in {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitConstDeclarationNode(JSParser.ConstDeclarationNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IdentifierDeclaratorNode}
	 * labeled alternative in {@link JSParser#variableDeclarator}.
	 * @param ctx the parse tree
	 */
	void enterIdentifierDeclaratorNode(JSParser.IdentifierDeclaratorNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IdentifierDeclaratorNode}
	 * labeled alternative in {@link JSParser#variableDeclarator}.
	 * @param ctx the parse tree
	 */
	void exitIdentifierDeclaratorNode(JSParser.IdentifierDeclaratorNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PatternDeclaratorNode}
	 * labeled alternative in {@link JSParser#variableDeclarator}.
	 * @param ctx the parse tree
	 */
	void enterPatternDeclaratorNode(JSParser.PatternDeclaratorNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PatternDeclaratorNode}
	 * labeled alternative in {@link JSParser#variableDeclarator}.
	 * @param ctx the parse tree
	 */
	void exitPatternDeclaratorNode(JSParser.PatternDeclaratorNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ConstDeclaratorNode}
	 * labeled alternative in {@link JSParser#constDeclarator}.
	 * @param ctx the parse tree
	 */
	void enterConstDeclaratorNode(JSParser.ConstDeclaratorNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ConstDeclaratorNode}
	 * labeled alternative in {@link JSParser#constDeclarator}.
	 * @param ctx the parse tree
	 */
	void exitConstDeclaratorNode(JSParser.ConstDeclaratorNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BindingIdentifierNode}
	 * labeled alternative in {@link JSParser#bindingTarget}.
	 * @param ctx the parse tree
	 */
	void enterBindingIdentifierNode(JSParser.BindingIdentifierNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BindingIdentifierNode}
	 * labeled alternative in {@link JSParser#bindingTarget}.
	 * @param ctx the parse tree
	 */
	void exitBindingIdentifierNode(JSParser.BindingIdentifierNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BindingPatternNode}
	 * labeled alternative in {@link JSParser#bindingTarget}.
	 * @param ctx the parse tree
	 */
	void enterBindingPatternNode(JSParser.BindingPatternNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BindingPatternNode}
	 * labeled alternative in {@link JSParser#bindingTarget}.
	 * @param ctx the parse tree
	 */
	void exitBindingPatternNode(JSParser.BindingPatternNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayPatternNode}
	 * labeled alternative in {@link JSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void enterArrayPatternNode(JSParser.ArrayPatternNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayPatternNode}
	 * labeled alternative in {@link JSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void exitArrayPatternNode(JSParser.ArrayPatternNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ObjectPatternNode}
	 * labeled alternative in {@link JSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void enterObjectPatternNode(JSParser.ObjectPatternNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ObjectPatternNode}
	 * labeled alternative in {@link JSParser#bindingPattern}.
	 * @param ctx the parse tree
	 */
	void exitObjectPatternNode(JSParser.ObjectPatternNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BindingElementNode}
	 * labeled alternative in {@link JSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void enterBindingElementNode(JSParser.BindingElementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BindingElementNode}
	 * labeled alternative in {@link JSParser#bindingElement}.
	 * @param ctx the parse tree
	 */
	void exitBindingElementNode(JSParser.BindingElementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code KeyedBindingPropertyNode}
	 * labeled alternative in {@link JSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void enterKeyedBindingPropertyNode(JSParser.KeyedBindingPropertyNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code KeyedBindingPropertyNode}
	 * labeled alternative in {@link JSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void exitKeyedBindingPropertyNode(JSParser.KeyedBindingPropertyNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ShorthandBindingPropertyNode}
	 * labeled alternative in {@link JSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void enterShorthandBindingPropertyNode(JSParser.ShorthandBindingPropertyNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ShorthandBindingPropertyNode}
	 * labeled alternative in {@link JSParser#bindingProperty}.
	 * @param ctx the parse tree
	 */
	void exitShorthandBindingPropertyNode(JSParser.ShorthandBindingPropertyNodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(JSParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(JSParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#identifier}.
	 * @param ctx the parse tree
	 */
	void enterIdentifier(JSParser.IdentifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#identifier}.
	 * @param ctx the parse tree
	 */
	void exitIdentifier(JSParser.IdentifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void enterTemplateLiteral(JSParser.TemplateLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#templateLiteral}.
	 * @param ctx the parse tree
	 */
	void exitTemplateLiteral(JSParser.TemplateLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void enterArrayLiteral(JSParser.ArrayLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#arrayLiteral}.
	 * @param ctx the parse tree
	 */
	void exitArrayLiteral(JSParser.ArrayLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void enterObjectLiteral(JSParser.ObjectLiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#objectLiteral}.
	 * @param ctx the parse tree
	 */
	void exitObjectLiteral(JSParser.ObjectLiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void enterProperty(JSParser.PropertyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#property}.
	 * @param ctx the parse tree
	 */
	void exitProperty(JSParser.PropertyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#propertyKey}.
	 * @param ctx the parse tree
	 */
	void enterPropertyKey(JSParser.PropertyKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#propertyKey}.
	 * @param ctx the parse tree
	 */
	void exitPropertyKey(JSParser.PropertyKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#literal}.
	 * @param ctx the parse tree
	 */
	void enterLiteral(JSParser.LiteralContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#literal}.
	 * @param ctx the parse tree
	 */
	void exitLiteral(JSParser.LiteralContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void enterPropertyName(JSParser.PropertyNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#propertyName}.
	 * @param ctx the parse tree
	 */
	void exitPropertyName(JSParser.PropertyNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void enterArguments(JSParser.ArgumentsContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#arguments}.
	 * @param ctx the parse tree
	 */
	void exitArguments(JSParser.ArgumentsContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#argument}.
	 * @param ctx the parse tree
	 */
	void enterArgument(JSParser.ArgumentContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#argument}.
	 * @param ctx the parse tree
	 */
	void exitArgument(JSParser.ArgumentContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#memberExpression}.
	 * @param ctx the parse tree
	 */
	void enterMemberExpression(JSParser.MemberExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#memberExpression}.
	 * @param ctx the parse tree
	 */
	void exitMemberExpression(JSParser.MemberExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#updateExpression}.
	 * @param ctx the parse tree
	 */
	void enterUpdateExpression(JSParser.UpdateExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#updateExpression}.
	 * @param ctx the parse tree
	 */
	void exitUpdateExpression(JSParser.UpdateExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterUnaryExpression(JSParser.UnaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#unaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitUnaryExpression(JSParser.UnaryExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#exponentiationExpression}.
	 * @param ctx the parse tree
	 */
	void enterExponentiationExpression(JSParser.ExponentiationExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#exponentiationExpression}.
	 * @param ctx the parse tree
	 */
	void exitExponentiationExpression(JSParser.ExponentiationExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void enterMultiplicativeExpression(JSParser.MultiplicativeExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#multiplicativeExpression}.
	 * @param ctx the parse tree
	 */
	void exitMultiplicativeExpression(JSParser.MultiplicativeExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void enterAdditiveExpression(JSParser.AdditiveExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#additiveExpression}.
	 * @param ctx the parse tree
	 */
	void exitAdditiveExpression(JSParser.AdditiveExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#shiftExpression}.
	 * @param ctx the parse tree
	 */
	void enterShiftExpression(JSParser.ShiftExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#shiftExpression}.
	 * @param ctx the parse tree
	 */
	void exitShiftExpression(JSParser.ShiftExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void enterRelationalExpression(JSParser.RelationalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#relationalExpression}.
	 * @param ctx the parse tree
	 */
	void exitRelationalExpression(JSParser.RelationalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#equalityExpression}.
	 * @param ctx the parse tree
	 */
	void enterEqualityExpression(JSParser.EqualityExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#equalityExpression}.
	 * @param ctx the parse tree
	 */
	void exitEqualityExpression(JSParser.EqualityExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#bitwiseANDExpression}.
	 * @param ctx the parse tree
	 */
	void enterBitwiseANDExpression(JSParser.BitwiseANDExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#bitwiseANDExpression}.
	 * @param ctx the parse tree
	 */
	void exitBitwiseANDExpression(JSParser.BitwiseANDExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#bitwiseXORExpression}.
	 * @param ctx the parse tree
	 */
	void enterBitwiseXORExpression(JSParser.BitwiseXORExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#bitwiseXORExpression}.
	 * @param ctx the parse tree
	 */
	void exitBitwiseXORExpression(JSParser.BitwiseXORExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#bitwiseORExpression}.
	 * @param ctx the parse tree
	 */
	void enterBitwiseORExpression(JSParser.BitwiseORExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#bitwiseORExpression}.
	 * @param ctx the parse tree
	 */
	void exitBitwiseORExpression(JSParser.BitwiseORExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#logicalANDExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalANDExpression(JSParser.LogicalANDExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#logicalANDExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalANDExpression(JSParser.LogicalANDExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#logicalORExpression}.
	 * @param ctx the parse tree
	 */
	void enterLogicalORExpression(JSParser.LogicalORExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#logicalORExpression}.
	 * @param ctx the parse tree
	 */
	void exitLogicalORExpression(JSParser.LogicalORExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#coalesceExpression}.
	 * @param ctx the parse tree
	 */
	void enterCoalesceExpression(JSParser.CoalesceExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#coalesceExpression}.
	 * @param ctx the parse tree
	 */
	void exitCoalesceExpression(JSParser.CoalesceExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#shortCircuitExpression}.
	 * @param ctx the parse tree
	 */
	void enterShortCircuitExpression(JSParser.ShortCircuitExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#shortCircuitExpression}.
	 * @param ctx the parse tree
	 */
	void exitShortCircuitExpression(JSParser.ShortCircuitExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#leftHandSideExpression}.
	 * @param ctx the parse tree
	 */
	void enterLeftHandSideExpression(JSParser.LeftHandSideExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#leftHandSideExpression}.
	 * @param ctx the parse tree
	 */
	void exitLeftHandSideExpression(JSParser.LeftHandSideExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#assignmentTarget}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentTarget(JSParser.AssignmentTargetContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#assignmentTarget}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentTarget(JSParser.AssignmentTargetContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#updateTarget}.
	 * @param ctx the parse tree
	 */
	void enterUpdateTarget(JSParser.UpdateTargetContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#updateTarget}.
	 * @param ctx the parse tree
	 */
	void exitUpdateTarget(JSParser.UpdateTargetContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#conditionalExpression}.
	 * @param ctx the parse tree
	 */
	void enterConditionalExpression(JSParser.ConditionalExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#conditionalExpression}.
	 * @param ctx the parse tree
	 */
	void exitConditionalExpression(JSParser.ConditionalExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#assignmentExpression}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentExpression(JSParser.AssignmentExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#assignmentExpression}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentExpression(JSParser.AssignmentExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 */
	void enterAssignmentOperator(JSParser.AssignmentOperatorContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#assignmentOperator}.
	 * @param ctx the parse tree
	 */
	void exitAssignmentOperator(JSParser.AssignmentOperatorContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#awaitExpression}.
	 * @param ctx the parse tree
	 */
	void enterAwaitExpression(JSParser.AwaitExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#awaitExpression}.
	 * @param ctx the parse tree
	 */
	void exitAwaitExpression(JSParser.AwaitExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#yieldExpression}.
	 * @param ctx the parse tree
	 */
	void enterYieldExpression(JSParser.YieldExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#yieldExpression}.
	 * @param ctx the parse tree
	 */
	void exitYieldExpression(JSParser.YieldExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void enterExpression(JSParser.ExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#expression}.
	 * @param ctx the parse tree
	 */
	void exitExpression(JSParser.ExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterStatement(JSParser.StatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitStatement(JSParser.StatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(JSParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(JSParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 */
	void enterStatementEnd(JSParser.StatementEndContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 */
	void exitStatementEnd(JSParser.StatementEndContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatement(JSParser.EmptyStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatement(JSParser.EmptyStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatement(JSParser.ExpressionStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatement(JSParser.ExpressionStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatement(JSParser.IfStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatement(JSParser.IfStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatement(JSParser.SwitchStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatement(JSParser.SwitchStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void enterCaseClause(JSParser.CaseClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void exitCaseClause(JSParser.CaseClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultClause(JSParser.DefaultClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultClause(JSParser.DefaultClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void enterTryStatement(JSParser.TryStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void exitTryStatement(JSParser.TryStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClause(JSParser.CatchClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClause(JSParser.CatchClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClause(JSParser.FinallyClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClause(JSParser.FinallyClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatement(JSParser.ForStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatement(JSParser.ForStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInit(JSParser.ForInitContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInit(JSParser.ForInitContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatement(JSParser.WhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatement(JSParser.WhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#doWhileStatement}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileStatement(JSParser.DoWhileStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#doWhileStatement}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileStatement(JSParser.DoWhileStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatement(JSParser.ReturnStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatement(JSParser.ReturnStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatement(JSParser.BreakStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatement(JSParser.BreakStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatement(JSParser.ContinueStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatement(JSParser.ContinueStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void enterLabelledStatement(JSParser.LabelledStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void exitLabelledStatement(JSParser.LabelledStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 */
	void enterForEachStatement(JSParser.ForEachStatementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 */
	void exitForEachStatement(JSParser.ForEachStatementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void enterIterationTarget(JSParser.IterationTargetContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void exitIterationTarget(JSParser.IterationTargetContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParametersNode}
	 * labeled alternative in {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParametersNode(JSParser.ParametersNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParametersNode}
	 * labeled alternative in {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParametersNode(JSParser.ParametersNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ParamNode}
	 * labeled alternative in {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParamNode(JSParser.ParamNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ParamNode}
	 * labeled alternative in {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParamNode(JSParser.ParamNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code RestParamNode}
	 * labeled alternative in {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void enterRestParamNode(JSParser.RestParamNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code RestParamNode}
	 * labeled alternative in {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void exitRestParamNode(JSParser.RestParamNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FuncDeclNode}
	 * labeled alternative in {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFuncDeclNode(JSParser.FuncDeclNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FuncDeclNode}
	 * labeled alternative in {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFuncDeclNode(JSParser.FuncDeclNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FuncExprNode}
	 * labeled alternative in {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void enterFuncExprNode(JSParser.FuncExprNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FuncExprNode}
	 * labeled alternative in {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void exitFuncExprNode(JSParser.FuncExprNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrowFuncNode}
	 * labeled alternative in {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFuncNode(JSParser.ArrowFuncNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrowFuncNode}
	 * labeled alternative in {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFuncNode(JSParser.ArrowFuncNodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclaration(JSParser.ClassDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclaration(JSParser.ClassDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classExpression}.
	 * @param ctx the parse tree
	 */
	void enterClassExpression(JSParser.ClassExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classExpression}.
	 * @param ctx the parse tree
	 */
	void exitClassExpression(JSParser.ClassExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void enterClassBody(JSParser.ClassBodyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classBody}.
	 * @param ctx the parse tree
	 */
	void exitClassBody(JSParser.ClassBodyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void enterClassElement(JSParser.ClassElementContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#classElement}.
	 * @param ctx the parse tree
	 */
	void exitClassElement(JSParser.ClassElementContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void enterFieldDefinition(JSParser.FieldDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#fieldDefinition}.
	 * @param ctx the parse tree
	 */
	void exitFieldDefinition(JSParser.FieldDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void enterMethodDefinition(JSParser.MethodDefinitionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#methodDefinition}.
	 * @param ctx the parse tree
	 */
	void exitMethodDefinition(JSParser.MethodDefinitionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#methodKey}.
	 * @param ctx the parse tree
	 */
	void enterMethodKey(JSParser.MethodKeyContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#methodKey}.
	 * @param ctx the parse tree
	 */
	void exitMethodKey(JSParser.MethodKeyContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#importDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterImportDeclaration(JSParser.ImportDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#importDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitImportDeclaration(JSParser.ImportDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#moduleName}.
	 * @param ctx the parse tree
	 */
	void enterModuleName(JSParser.ModuleNameContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#moduleName}.
	 * @param ctx the parse tree
	 */
	void exitModuleName(JSParser.ModuleNameContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void enterImportClause(JSParser.ImportClauseContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#importClause}.
	 * @param ctx the parse tree
	 */
	void exitImportClause(JSParser.ImportClauseContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#importBindings}.
	 * @param ctx the parse tree
	 */
	void enterImportBindings(JSParser.ImportBindingsContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#importBindings}.
	 * @param ctx the parse tree
	 */
	void exitImportBindings(JSParser.ImportBindingsContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterImportSpecifier(JSParser.ImportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#importSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitImportSpecifier(JSParser.ImportSpecifierContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#exportDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterExportDeclaration(JSParser.ExportDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#exportDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitExportDeclaration(JSParser.ExportDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#exportSpecifier}.
	 * @param ctx the parse tree
	 */
	void enterExportSpecifier(JSParser.ExportSpecifierContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#exportSpecifier}.
	 * @param ctx the parse tree
	 */
	void exitExportSpecifier(JSParser.ExportSpecifierContext ctx);
}