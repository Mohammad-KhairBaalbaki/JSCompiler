// Generated from C:/Users/ASUS/IdeaProjects/JSCompiler/JSCompiler/src/JSParser.g4 by ANTLR 4.13.2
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
	 * Visit a parse tree produced by {@link JSParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(JSParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#variableDeclaration}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDeclaration(JSParser.VariableDeclarationContext ctx);
	/**
	 * Visit a parse tree produced by {@link JSParser#primaryExpression}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpression(JSParser.PrimaryExpressionContext ctx);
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
	 * Visit a parse tree produced by {@link JSParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(JSParser.ParametersContext ctx);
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
}