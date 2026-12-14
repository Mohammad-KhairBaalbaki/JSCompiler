// Generated from C:/Users/ASUS/IdeaProjects/JSCompiler/JSCompiler/src/JSParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link JSParser}.
 */
public interface JSParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link JSParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(JSParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(JSParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void enterVariableDeclaration(JSParser.VariableDeclarationContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 */
	void exitVariableDeclaration(JSParser.VariableDeclarationContext ctx);
	/**
	 * Enter a parse tree produced by {@link JSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpression(JSParser.PrimaryExpressionContext ctx);
	/**
	 * Exit a parse tree produced by {@link JSParser#primaryExpression}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpression(JSParser.PrimaryExpressionContext ctx);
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
}