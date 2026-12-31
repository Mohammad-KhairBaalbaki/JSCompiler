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
	 * Visit a parse tree produced by {@link JSParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(JSParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(JSParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#statementEnd}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatementEnd(JSParser.StatementEndContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#emptyStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitEmptyStatement(JSParser.EmptyStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#expressionStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpressionStatement(JSParser.ExpressionStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#ifStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStatement(JSParser.IfStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#switchStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSwitchStatement(JSParser.SwitchStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#caseClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCaseClause(JSParser.CaseClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#defaultClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDefaultClause(JSParser.DefaultClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#tryStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitTryStatement(JSParser.TryStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#catchClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCatchClause(JSParser.CatchClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#finallyClause}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFinallyClause(JSParser.FinallyClauseContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#forStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStatement(JSParser.ForStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#forInit}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForInit(JSParser.ForInitContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#whileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStatement(JSParser.WhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#doWhileStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDoWhileStatement(JSParser.DoWhileStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#returnStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStatement(JSParser.ReturnStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#breakStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBreakStatement(JSParser.BreakStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#continueStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitContinueStatement(JSParser.ContinueStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#labelledStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitLabelledStatement(JSParser.LabelledStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#forEachStatement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForEachStatement(JSParser.ForEachStatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#iterationTarget}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIterationTarget(JSParser.IterationTargetContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParametersNode}
	 * labeled alternative in {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParametersNode(JSParser.ParametersNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ParamNode}
	 * labeled alternative in {@link JSParser#parameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamNode(JSParser.ParamNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code RestParamNode}
	 * labeled alternative in {@link JSParser#restParameter}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitRestParamNode(JSParser.RestParamNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FuncDeclNode}
	 * labeled alternative in {@link JSParser#functionDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncDeclNode(JSParser.FuncDeclNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FuncExprNode}
	 * labeled alternative in {@link JSParser#functionExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncExprNode(JSParser.FuncExprNodeContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrowFuncNode}
	 * labeled alternative in {@link JSParser#arrowFunction}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrowFuncNode(JSParser.ArrowFuncNodeContext ctx);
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