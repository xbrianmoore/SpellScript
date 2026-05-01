// Generated from grammar/SpellScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link SpellScriptParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface SpellScriptVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(SpellScriptParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#statement}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStatement(SpellScriptParser.StatementContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(SpellScriptParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#funcDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncDecl(SpellScriptParser.FuncDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#params}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParams(SpellScriptParser.ParamsContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#ifStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(SpellScriptParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#whileStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(SpellScriptParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#forStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitForStmt(SpellScriptParser.ForStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#exprStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExprStmt(SpellScriptParser.ExprStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExpr(SpellScriptParser.ExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(SpellScriptParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link SpellScriptParser#args}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgs(SpellScriptParser.ArgsContext ctx);
}