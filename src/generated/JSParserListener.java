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
	 * Enter a parse tree produced by the {@code BlockPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterBlockPassNode(JSParser.BlockPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BlockPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitBlockPassNode(JSParser.BlockPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterVariableStatementNode(JSParser.VariableStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitVariableStatementNode(JSParser.VariableStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ClassDeclarationPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterClassDeclarationPassNode(JSParser.ClassDeclarationPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ClassDeclarationPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitClassDeclarationPassNode(JSParser.ClassDeclarationPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LabeledStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterLabeledStatementPassNode(JSParser.LabeledStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LabeledStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitLabeledStatementPassNode(JSParser.LabeledStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ThrowStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterThrowStatementNode(JSParser.ThrowStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ThrowStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitThrowStatementNode(JSParser.ThrowStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DebuggerStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterDebuggerStatementNode(JSParser.DebuggerStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DebuggerStatementNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitDebuggerStatementNode(JSParser.DebuggerStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterForEachStatementPassNode(JSParser.ForEachStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitForEachStatementPassNode(JSParser.ForEachStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunctionDeclarationPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclarationPassNode(JSParser.FunctionDeclarationPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunctionDeclarationPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclarationPassNode(JSParser.FunctionDeclarationPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatementPassNode(JSParser.IfStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatementPassNode(JSParser.IfStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatementPassNode(JSParser.SwitchStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatementPassNode(JSParser.SwitchStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TryStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterTryStatementPassNode(JSParser.TryStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TryStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitTryStatementPassNode(JSParser.TryStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterForStatementPassNode(JSParser.ForStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitForStatementPassNode(JSParser.ForStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatementPassNode(JSParser.WhileStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatementPassNode(JSParser.WhileStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DoWhileStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileStatementPassNode(JSParser.DoWhileStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DoWhileStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileStatementPassNode(JSParser.DoWhileStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatementPassNode(JSParser.ReturnStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatementPassNode(JSParser.ReturnStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BreakStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatementPassNode(JSParser.BreakStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BreakStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatementPassNode(JSParser.BreakStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ContinueStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatementPassNode(JSParser.ContinueStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ContinueStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatementPassNode(JSParser.ContinueStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmptyStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatementPassNode(JSParser.EmptyStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmptyStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatementPassNode(JSParser.EmptyStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatementPassNode(JSParser.ExpressionStatementPassNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionStatementPassNode}
	 * labeled alternative in {@link JSParser#statement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatementPassNode(JSParser.ExpressionStatementPassNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BlockStatementNode}
	 * labeled alternative in {@link JSParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlockStatementNode(JSParser.BlockStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BlockStatementNode}
	 * labeled alternative in {@link JSParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlockStatementNode(JSParser.BlockStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SemicolonEndNode}
	 * labeled alternative in {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 */
	void enterSemicolonEndNode(JSParser.SemicolonEndNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SemicolonEndNode}
	 * labeled alternative in {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 */
	void exitSemicolonEndNode(JSParser.SemicolonEndNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AutomaticEndNode}
	 * labeled alternative in {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 */
	void enterAutomaticEndNode(JSParser.AutomaticEndNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AutomaticEndNode}
	 * labeled alternative in {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 */
	void exitAutomaticEndNode(JSParser.AutomaticEndNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code EmptyStatementNode}
	 * labeled alternative in {@link JSParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void enterEmptyStatementNode(JSParser.EmptyStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code EmptyStatementNode}
	 * labeled alternative in {@link JSParser#emptyStatement}.
	 * @param ctx the parse tree
	 */
	void exitEmptyStatementNode(JSParser.EmptyStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ExpressionStatementNode}
	 * labeled alternative in {@link JSParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void enterExpressionStatementNode(JSParser.ExpressionStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ExpressionStatementNode}
	 * labeled alternative in {@link JSParser#expressionStatement}.
	 * @param ctx the parse tree
	 */
	void exitExpressionStatementNode(JSParser.ExpressionStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code IfStatementNode}
	 * labeled alternative in {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void enterIfStatementNode(JSParser.IfStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code IfStatementNode}
	 * labeled alternative in {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 */
	void exitIfStatementNode(JSParser.IfStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchStatementNode}
	 * labeled alternative in {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void enterSwitchStatementNode(JSParser.SwitchStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchStatementNode}
	 * labeled alternative in {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 */
	void exitSwitchStatementNode(JSParser.SwitchStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code SwitchCaseNode}
	 * labeled alternative in {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void enterSwitchCaseNode(JSParser.SwitchCaseNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code SwitchCaseNode}
	 * labeled alternative in {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 */
	void exitSwitchCaseNode(JSParser.SwitchCaseNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DefaultCaseNode}
	 * labeled alternative in {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void enterDefaultCaseNode(JSParser.DefaultCaseNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DefaultCaseNode}
	 * labeled alternative in {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 */
	void exitDefaultCaseNode(JSParser.DefaultCaseNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code TryStatementNode}
	 * labeled alternative in {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void enterTryStatementNode(JSParser.TryStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code TryStatementNode}
	 * labeled alternative in {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 */
	void exitTryStatementNode(JSParser.TryStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CatchClauseNode}
	 * labeled alternative in {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void enterCatchClauseNode(JSParser.CatchClauseNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CatchClauseNode}
	 * labeled alternative in {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 */
	void exitCatchClauseNode(JSParser.CatchClauseNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FinallyClauseNode}
	 * labeled alternative in {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void enterFinallyClauseNode(JSParser.FinallyClauseNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FinallyClauseNode}
	 * labeled alternative in {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 */
	void exitFinallyClauseNode(JSParser.FinallyClauseNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForStatementNode}
	 * labeled alternative in {@link JSParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void enterForStatementNode(JSParser.ForStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForStatementNode}
	 * labeled alternative in {@link JSParser#forStatement}.
	 * @param ctx the parse tree
	 */
	void exitForStatementNode(JSParser.ForStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInitDeclarationNode}
	 * labeled alternative in {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInitDeclarationNode(JSParser.ForInitDeclarationNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInitDeclarationNode}
	 * labeled alternative in {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInitDeclarationNode(JSParser.ForInitDeclarationNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForInitExpressionNode}
	 * labeled alternative in {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void enterForInitExpressionNode(JSParser.ForInitExpressionNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForInitExpressionNode}
	 * labeled alternative in {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 */
	void exitForInitExpressionNode(JSParser.ForInitExpressionNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code WhileStatementNode}
	 * labeled alternative in {@link JSParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void enterWhileStatementNode(JSParser.WhileStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code WhileStatementNode}
	 * labeled alternative in {@link JSParser#whileStatement}.
	 * @param ctx the parse tree
	 */
	void exitWhileStatementNode(JSParser.WhileStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code DoWhileStatementNode}
	 * labeled alternative in {@link JSParser#doWhileStatement}.
	 * @param ctx the parse tree
	 */
	void enterDoWhileStatementNode(JSParser.DoWhileStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code DoWhileStatementNode}
	 * labeled alternative in {@link JSParser#doWhileStatement}.
	 * @param ctx the parse tree
	 */
	void exitDoWhileStatementNode(JSParser.DoWhileStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ReturnStatementNode}
	 * labeled alternative in {@link JSParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void enterReturnStatementNode(JSParser.ReturnStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ReturnStatementNode}
	 * labeled alternative in {@link JSParser#returnStatement}.
	 * @param ctx the parse tree
	 */
	void exitReturnStatementNode(JSParser.ReturnStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code BreakStatementNode}
	 * labeled alternative in {@link JSParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void enterBreakStatementNode(JSParser.BreakStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code BreakStatementNode}
	 * labeled alternative in {@link JSParser#breakStatement}.
	 * @param ctx the parse tree
	 */
	void exitBreakStatementNode(JSParser.BreakStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ContinueStatementNode}
	 * labeled alternative in {@link JSParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void enterContinueStatementNode(JSParser.ContinueStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ContinueStatementNode}
	 * labeled alternative in {@link JSParser#continueStatement}.
	 * @param ctx the parse tree
	 */
	void exitContinueStatementNode(JSParser.ContinueStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code LabeledStatementNode}
	 * labeled alternative in {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void enterLabeledStatementNode(JSParser.LabeledStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code LabeledStatementNode}
	 * labeled alternative in {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 */
	void exitLabeledStatementNode(JSParser.LabeledStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachStatementNode}
	 * labeled alternative in {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 */
	void enterForEachStatementNode(JSParser.ForEachStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachStatementNode}
	 * labeled alternative in {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 */
	void exitForEachStatementNode(JSParser.ForEachStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForAwaitStatementNode}
	 * labeled alternative in {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 */
	void enterForAwaitStatementNode(JSParser.ForAwaitStatementNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForAwaitStatementNode}
	 * labeled alternative in {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 */
	void exitForAwaitStatementNode(JSParser.ForAwaitStatementNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachDeclarationNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void enterForEachDeclarationNode(JSParser.ForEachDeclarationNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachDeclarationNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void exitForEachDeclarationNode(JSParser.ForEachDeclarationNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachTargetNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void enterForEachTargetNode(JSParser.ForEachTargetNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachTargetNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void exitForEachTargetNode(JSParser.ForEachTargetNodeContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ForEachPatternNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void enterForEachPatternNode(JSParser.ForEachPatternNodeContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ForEachPatternNode}
	 * labeled alternative in {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 */
	void exitForEachPatternNode(JSParser.ForEachPatternNodeContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(JSParser.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(JSParser.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void enterParameter(JSParser.ParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 */
	void exitParameter(JSParser.ParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void enterRestParameter(JSParser.RestParameterContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 */
	void exitRestParameter(JSParser.RestParameterContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterFunctionDeclaration(JSParser.FunctionDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitFunctionDeclaration(JSParser.FunctionDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void enterFunctionExpression(JSParser.FunctionExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 */
	void exitFunctionExpression(JSParser.FunctionExpressionContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void enterArrowFunction(JSParser.ArrowFunctionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 */
	void exitArrowFunction(JSParser.ArrowFunctionContext ctx);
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