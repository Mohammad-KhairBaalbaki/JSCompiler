// Generated from src/grammar/JSParser.g4 by ANTLR 4.13.2
package generated;
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class JSParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		UNTERMINATED_TEMPLATE=1, HASHBANG=2, VAR=3, LET=4, CONST=5, TRUE=6, FALSE=7, 
		IF=8, ELSE=9, FOR=10, WHILE=11, DO=12, BREAK=13, CONTINUE=14, RETURN=15, 
		SWITCH=16, CASE=17, DEFAULT=18, FUNCTION=19, ASYNC=20, AWAIT=21, YIELD=22, 
		CLASS=23, EXTENDS=24, SUPER=25, THIS=26, NEW=27, DELETE=28, STATIC=29, 
		TRY=30, CATCH=31, FINALLY=32, THROW=33, IMPORT=34, EXPORT=35, FROM=36, 
		AS=37, OF=38, WITH=39, TYPEOF=40, INSTANCEOF=41, VOID=42, IN=43, DEBUGGER=44, 
		NULL_LITERAL=45, ENUM=46, IMPLEMENTS=47, INTERFACE=48, PACKAGE=49, PRIVATE=50, 
		PROTECTED=51, PUBLIC=52, BIGINT=53, HEX_NUMBER=54, OCTAL_NUMBER=55, BINARY_NUMBER=56, 
		FLOAT=57, INTEGER=58, DOUBLE_STRING=59, SINGLE_STRING=60, TEMPLATE_LITERAL=61, 
		SINGLE_LINE_COMMENT=62, MULTI_LINE_COMMENT=63, REGEX_LITERAL=64, ELLIPSIS=65, 
		OPTIONAL_CHAIN=66, URSHIFT_ASSIGN=67, LEFT_SHIFT_ASSIGN=68, RIGHT_SHIFT_ASSIGN=69, 
		POW_ASSIGN=70, NULLISH_ASSIGN=71, AND_ASSIGN=72, OR_ASSIGN=73, STRICT_EQ=74, 
		STRICT_NEQ=75, URSHIFT=76, PLUS_ASSIGN=77, MINUS_ASSIGN=78, MUL_ASSIGN=79, 
		DIV_ASSIGN=80, MOD_ASSIGN=81, AND_BIT_ASSIGN=82, OR_BIT_ASSIGN=83, XOR_ASSIGN=84, 
		EQ=85, NEQ=86, LTE=87, GTE=88, ARROW=89, INCREMENT=90, DECREMENT=91, POW=92, 
		LEFT_SHIFT=93, RIGHT_SHIFT=94, LOGICAL_AND=95, LOGICAL_OR=96, NULLISH=97, 
		ASSIGN=98, LT=99, GT=100, PLUS=101, MINUS=102, MUL=103, DIV=104, MOD=105, 
		BIT_AND=106, BIT_OR=107, BIT_XOR=108, BIT_NOT=109, LOGICAL_NOT=110, QUESTION=111, 
		COLON=112, DOT=113, OPEN_PAREN=114, CLOSE_PAREN=115, OPEN_BRACE=116, CLOSE_BRACE=117, 
		OPEN_BRACKET=118, CLOSE_BRACKET=119, SEMICOLON=120, COMMA=121, IDENTIFIER=122, 
		PRIVATE_IDENTIFIER=123, WS=124, UNTERMINATED_STRING=125, UNTERMINATED_COMMENT=126, 
		MALFORMED_NUMBER=127, UNKNOWN=128, TEMPLATE_END=129, TEMPLATE_INTERPOLATION_START=130, 
		TEMPLATE_ESCAPE=131, TEMPLATE_TEXT=132, TEMPLATE_DOLLAR=133;
	public static final int
		RULE_prog = 0, RULE_variableDeclaration = 1, RULE_variableDeclarator = 2, 
		RULE_constDeclarator = 3, RULE_bindingTarget = 4, RULE_bindingPattern = 5, 
		RULE_bindingElement = 6, RULE_bindingProperty = 7, RULE_primary = 8, RULE_identifier = 9, 
		RULE_templateLiteral = 10, RULE_arrayLiteral = 11, RULE_objectLiteral = 12, 
		RULE_property = 13, RULE_propertyKey = 14, RULE_literal = 15, RULE_propertyName = 16, 
		RULE_arguments = 17, RULE_argument = 18, RULE_memberExpression = 19, RULE_updateExpression = 20, 
		RULE_unaryExpression = 21, RULE_exponentiationExpression = 22, RULE_multiplicativeExpression = 23, 
		RULE_additiveExpression = 24, RULE_shiftExpression = 25, RULE_relationalExpression = 26, 
		RULE_equalityExpression = 27, RULE_bitwiseANDExpression = 28, RULE_bitwiseXORExpression = 29, 
		RULE_bitwiseORExpression = 30, RULE_logicalANDExpression = 31, RULE_logicalORExpression = 32, 
		RULE_coalesceExpression = 33, RULE_shortCircuitExpression = 34, RULE_leftHandSideExpression = 35, 
		RULE_assignmentTarget = 36, RULE_updateTarget = 37, RULE_conditionalExpression = 38, 
		RULE_assignmentExpression = 39, RULE_assignmentOperator = 40, RULE_awaitExpression = 41, 
		RULE_yieldExpression = 42, RULE_expression = 43, RULE_statement = 44, 
		RULE_block = 45, RULE_statementEnd = 46, RULE_emptyStatement = 47, RULE_expressionStatement = 48, 
		RULE_ifStatement = 49, RULE_switchStatement = 50, RULE_caseClause = 51, 
		RULE_defaultClause = 52, RULE_tryStatement = 53, RULE_catchClause = 54, 
		RULE_finallyClause = 55, RULE_forStatement = 56, RULE_forInit = 57, RULE_whileStatement = 58, 
		RULE_doWhileStatement = 59, RULE_returnStatement = 60, RULE_breakStatement = 61, 
		RULE_continueStatement = 62, RULE_labelledStatement = 63, RULE_forEachStatement = 64, 
		RULE_iterationTarget = 65, RULE_parameters = 66, RULE_parameter = 67, 
		RULE_restParameter = 68, RULE_functionDeclaration = 69, RULE_functionExpression = 70, 
		RULE_arrowFunction = 71, RULE_classDeclaration = 72, RULE_classExpression = 73, 
		RULE_classBody = 74, RULE_classElement = 75, RULE_fieldDefinition = 76, 
		RULE_methodDefinition = 77, RULE_methodKey = 78, RULE_importDeclaration = 79, 
		RULE_moduleName = 80, RULE_importClause = 81, RULE_importBindings = 82, 
		RULE_importSpecifier = 83, RULE_exportDeclaration = 84, RULE_exportSpecifier = 85;
	private static String[] makeRuleNames() {
		return new String[] {
			"prog", "variableDeclaration", "variableDeclarator", "constDeclarator", 
			"bindingTarget", "bindingPattern", "bindingElement", "bindingProperty", 
			"primary", "identifier", "templateLiteral", "arrayLiteral", "objectLiteral", 
			"property", "propertyKey", "literal", "propertyName", "arguments", "argument", 
			"memberExpression", "updateExpression", "unaryExpression", "exponentiationExpression", 
			"multiplicativeExpression", "additiveExpression", "shiftExpression", 
			"relationalExpression", "equalityExpression", "bitwiseANDExpression", 
			"bitwiseXORExpression", "bitwiseORExpression", "logicalANDExpression", 
			"logicalORExpression", "coalesceExpression", "shortCircuitExpression", 
			"leftHandSideExpression", "assignmentTarget", "updateTarget", "conditionalExpression", 
			"assignmentExpression", "assignmentOperator", "awaitExpression", "yieldExpression", 
			"expression", "statement", "block", "statementEnd", "emptyStatement", 
			"expressionStatement", "ifStatement", "switchStatement", "caseClause", 
			"defaultClause", "tryStatement", "catchClause", "finallyClause", "forStatement", 
			"forInit", "whileStatement", "doWhileStatement", "returnStatement", "breakStatement", 
			"continueStatement", "labelledStatement", "forEachStatement", "iterationTarget", 
			"parameters", "parameter", "restParameter", "functionDeclaration", "functionExpression", 
			"arrowFunction", "classDeclaration", "classExpression", "classBody", 
			"classElement", "fieldDefinition", "methodDefinition", "methodKey", "importDeclaration", 
			"moduleName", "importClause", "importBindings", "importSpecifier", "exportDeclaration", 
			"exportSpecifier"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, null, null, "'var'", "'let'", "'const'", "'true'", "'false'", "'if'", 
			"'else'", "'for'", "'while'", "'do'", "'break'", "'continue'", "'return'", 
			"'switch'", "'case'", "'default'", "'function'", "'async'", "'await'", 
			"'yield'", "'class'", "'extends'", "'super'", "'this'", "'new'", "'delete'", 
			"'static'", "'try'", "'catch'", "'finally'", "'throw'", "'import'", "'export'", 
			"'from'", "'as'", "'of'", "'with'", "'typeof'", "'instanceof'", "'void'", 
			"'in'", "'debugger'", "'null'", "'enum'", "'implements'", "'interface'", 
			"'package'", "'private'", "'protected'", "'public'", null, null, null, 
			null, null, null, null, null, null, null, null, null, "'...'", "'?.'", 
			"'>>>='", "'<<='", "'>>='", "'**='", "'??='", "'&&='", "'||='", "'==='", 
			"'!=='", "'>>>'", "'+='", "'-='", "'*='", "'/='", "'%='", "'&='", "'|='", 
			"'^='", "'=='", "'!='", "'<='", "'>='", "'=>'", "'++'", "'--'", "'**'", 
			"'<<'", "'>>'", "'&&'", "'||'", "'??'", "'='", "'<'", "'>'", "'+'", "'-'", 
			"'*'", "'/'", "'%'", "'&'", "'|'", "'^'", "'~'", "'!'", "'?'", "':'", 
			"'.'", "'('", "')'", "'{'", "'}'", "'['", "']'", "';'", "','", null, 
			null, null, null, null, null, null, null, "'${'", null, null, "'$'"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "UNTERMINATED_TEMPLATE", "HASHBANG", "VAR", "LET", "CONST", "TRUE", 
			"FALSE", "IF", "ELSE", "FOR", "WHILE", "DO", "BREAK", "CONTINUE", "RETURN", 
			"SWITCH", "CASE", "DEFAULT", "FUNCTION", "ASYNC", "AWAIT", "YIELD", "CLASS", 
			"EXTENDS", "SUPER", "THIS", "NEW", "DELETE", "STATIC", "TRY", "CATCH", 
			"FINALLY", "THROW", "IMPORT", "EXPORT", "FROM", "AS", "OF", "WITH", "TYPEOF", 
			"INSTANCEOF", "VOID", "IN", "DEBUGGER", "NULL_LITERAL", "ENUM", "IMPLEMENTS", 
			"INTERFACE", "PACKAGE", "PRIVATE", "PROTECTED", "PUBLIC", "BIGINT", "HEX_NUMBER", 
			"OCTAL_NUMBER", "BINARY_NUMBER", "FLOAT", "INTEGER", "DOUBLE_STRING", 
			"SINGLE_STRING", "TEMPLATE_LITERAL", "SINGLE_LINE_COMMENT", "MULTI_LINE_COMMENT", 
			"REGEX_LITERAL", "ELLIPSIS", "OPTIONAL_CHAIN", "URSHIFT_ASSIGN", "LEFT_SHIFT_ASSIGN", 
			"RIGHT_SHIFT_ASSIGN", "POW_ASSIGN", "NULLISH_ASSIGN", "AND_ASSIGN", "OR_ASSIGN", 
			"STRICT_EQ", "STRICT_NEQ", "URSHIFT", "PLUS_ASSIGN", "MINUS_ASSIGN", 
			"MUL_ASSIGN", "DIV_ASSIGN", "MOD_ASSIGN", "AND_BIT_ASSIGN", "OR_BIT_ASSIGN", 
			"XOR_ASSIGN", "EQ", "NEQ", "LTE", "GTE", "ARROW", "INCREMENT", "DECREMENT", 
			"POW", "LEFT_SHIFT", "RIGHT_SHIFT", "LOGICAL_AND", "LOGICAL_OR", "NULLISH", 
			"ASSIGN", "LT", "GT", "PLUS", "MINUS", "MUL", "DIV", "MOD", "BIT_AND", 
			"BIT_OR", "BIT_XOR", "BIT_NOT", "LOGICAL_NOT", "QUESTION", "COLON", "DOT", 
			"OPEN_PAREN", "CLOSE_PAREN", "OPEN_BRACE", "CLOSE_BRACE", "OPEN_BRACKET", 
			"CLOSE_BRACKET", "SEMICOLON", "COMMA", "IDENTIFIER", "PRIVATE_IDENTIFIER", 
			"WS", "UNTERMINATED_STRING", "UNTERMINATED_COMMENT", "MALFORMED_NUMBER", 
			"UNKNOWN", "TEMPLATE_END", "TEMPLATE_INTERPOLATION_START", "TEMPLATE_ESCAPE", 
			"TEMPLATE_TEXT", "TEMPLATE_DOLLAR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "JSParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }


	    // Whitespace and comments
	    private boolean lineBreak() {
	        Token left = _input.LT(-1), right = _input.LT(1);
	        if (left == null || left.getInputStream() == null) return false;
	        int from = left.getStopIndex() + 1, to = right.getStartIndex() - 1;
	        if (from > to) return false;
	        String gap = left.getInputStream().getText(org.antlr.v4.runtime.misc.Interval.of(from, to));
	        return gap.indexOf('\n') >= 0 || gap.indexOf('\r') >= 0
	            || gap.indexOf(0x2028) >= 0 || gap.indexOf(0x2029) >= 0;
	    }

	    private boolean functionBoundary(ParserRuleContext p) {
	        return p instanceof FunctionDeclarationContext || p instanceof FunctionExpressionContext
	            || p instanceof ArrowFunctionContext || p instanceof MethodDefinitionContext;
	    }

	    // Only the innermost function determines which operators its body permits.
	    private void checkFunction(Token keyword) {
	        int kind = keyword.getType();
	        for (ParserRuleContext p = _ctx; p != null; p = p.getParent()) {
	            if (p instanceof ParametersContext || p instanceof ClassBodyContext) break;
	            if (functionBoundary(p)) {
	                if (kind == RETURN || kind == AWAIT && p.getToken(ASYNC, 0) != null
	                        || kind == YIELD && p.getToken(MUL, 0) != null) return;
	                break;
	            }
	            if (p instanceof ProgramContext && kind == AWAIT) return; // module code
	        }
	        notifyErrorListeners(keyword, "Invalid function context for " + keyword.getText(), null);
	    }

	    private void checkJump(Token keyword, String name) {
	        for (ParserRuleContext p = _ctx; p != null; p = p.getParent()) {
	            if (functionBoundary(p) || p instanceof ClassBodyContext) break;
	            if (name == null) {
	                if (p instanceof ForStatementContext || p instanceof WhileStatementContext
	                        || p instanceof DoWhileStatementContext || p instanceof ForEachStatementContext
	                        || keyword.getType() == BREAK && p instanceof SwitchStatementContext) return;
	            } else if (p instanceof LabelledStatementContext && p.start.getText().equals(name)) {
	                int i = p.start.getTokenIndex() + 2;
	                while (i + 1 < _input.size() && _input.get(i + 1).getType() == COLON) i += 2;
	                int target = _input.get(i).getType();
	                if (keyword.getType() == BREAK || target == FOR || target == WHILE || target == DO) return;
	                break;
	            }
	        }
	        notifyErrorListeners(keyword, "No matching target for " + keyword.getText(), null);
	    }

	    private void checkSuper(Token keyword) {
	        int next = _input.LA(1);
	        boolean access = next == DOT || next == OPEN_BRACKET;
	        for (ParserRuleContext p = _ctx; p != null; p = p.getParent()) {
	            if (p instanceof MethodDefinitionContext method) {
	                if (access) return;
	                if (next == OPEN_PAREN && method.methodKey() != null
	                        && method.methodKey().getText().equals("constructor")
	                        && method.getParent() instanceof ClassElementContext element
	                        && element.STATIC() == null
	                        && ((ClassBodyContext) element.getParent()).EXTENDS() != null) return;
	                break;
	            }
	            if (p instanceof ClassElementContext && access) return;
	            if (p instanceof FunctionDeclarationContext || p instanceof FunctionExpressionContext) break;
	        }
	        notifyErrorListeners(keyword, "Invalid use of super", null);
	    }

	    private void checkDeclaration() {
	        ParserRuleContext p = _ctx.getParent();
	        if (!(p instanceof ProgramContext || p instanceof BlockContext
	                || p instanceof CaseClauseContext || p instanceof DefaultClauseContext))
	            notifyErrorListeners(_ctx.start, "Declaration requires a block here", null);
	    }

	public JSParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgContext extends ParserRuleContext {
		public ProgContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_prog; }
	 
		public ProgContext() { }
		public void copyFrom(ProgContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ProgContext {
		public TerminalNode EOF() { return getToken(JSParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public List<ImportDeclarationContext> importDeclaration() {
			return getRuleContexts(ImportDeclarationContext.class);
		}
		public ImportDeclarationContext importDeclaration(int i) {
			return getRuleContext(ImportDeclarationContext.class,i);
		}
		public List<ExportDeclarationContext> exportDeclaration() {
			return getRuleContexts(ExportDeclarationContext.class);
		}
		public ExportDeclarationContext exportDeclaration(int i) {
			return getRuleContext(ExportDeclarationContext.class,i);
		}
		public ProgramContext(ProgContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgContext prog() throws RecognitionException {
		ProgContext _localctx = new ProgContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_prog);
		try {
			int _alt;
			_localctx = new ProgramContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(177);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					setState(175);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
					case 1:
						{
						setState(172);
						statement();
						}
						break;
					case 2:
						{
						setState(173);
						importDeclaration();
						}
						break;
					case 3:
						{
						setState(174);
						exportDeclaration();
						}
						break;
					}
					} 
				}
				setState(179);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,1,_ctx);
			}
			setState(180);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclarationContext extends ParserRuleContext {
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
	 
		public VariableDeclarationContext() { }
		public void copyFrom(VariableDeclarationContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclarationNodeContext extends VariableDeclarationContext {
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public List<ConstDeclaratorContext> constDeclarator() {
			return getRuleContexts(ConstDeclaratorContext.class);
		}
		public ConstDeclaratorContext constDeclarator(int i) {
			return getRuleContext(ConstDeclaratorContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ConstDeclarationNodeContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterConstDeclarationNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitConstDeclarationNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitConstDeclarationNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LetVarDeclarationNodeContext extends VariableDeclarationContext {
		public List<VariableDeclaratorContext> variableDeclarator() {
			return getRuleContexts(VariableDeclaratorContext.class);
		}
		public VariableDeclaratorContext variableDeclarator(int i) {
			return getRuleContext(VariableDeclaratorContext.class,i);
		}
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public LetVarDeclarationNodeContext(VariableDeclarationContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLetVarDeclarationNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLetVarDeclarationNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLetVarDeclarationNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variableDeclaration);
		int _la;
		try {
			int _alt;
			setState(200);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
				_localctx = new LetVarDeclarationNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(182);
				_la = _input.LA(1);
				if ( !(_la==VAR || _la==LET) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(183);
				variableDeclarator();
				setState(188);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(184);
						match(COMMA);
						setState(185);
						variableDeclarator();
						}
						} 
					}
					setState(190);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,2,_ctx);
				}
				}
				break;
			case CONST:
				_localctx = new ConstDeclarationNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(191);
				match(CONST);
				setState(192);
				constDeclarator();
				setState(197);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(193);
						match(COMMA);
						setState(194);
						constDeclarator();
						}
						} 
					}
					setState(199);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,3,_ctx);
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VariableDeclaratorContext extends ParserRuleContext {
		public VariableDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclarator; }
	 
		public VariableDeclaratorContext() { }
		public void copyFrom(VariableDeclaratorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierDeclaratorNodeContext extends VariableDeclaratorContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public IdentifierDeclaratorNodeContext(VariableDeclaratorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterIdentifierDeclaratorNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitIdentifierDeclaratorNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitIdentifierDeclaratorNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class PatternDeclaratorNodeContext extends VariableDeclaratorContext {
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public PatternDeclaratorNodeContext(VariableDeclaratorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPatternDeclaratorNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPatternDeclaratorNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPatternDeclaratorNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclaratorContext variableDeclarator() throws RecognitionException {
		VariableDeclaratorContext _localctx = new VariableDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_variableDeclarator);
		try {
			setState(211);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case STATIC:
			case FROM:
			case AS:
			case OF:
			case IDENTIFIER:
				_localctx = new IdentifierDeclaratorNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(202);
				identifier();
				setState(205);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,5,_ctx) ) {
				case 1:
					{
					setState(203);
					match(ASSIGN);
					setState(204);
					assignmentExpression();
					}
					break;
				}
				}
				break;
			case OPEN_BRACE:
			case OPEN_BRACKET:
				_localctx = new PatternDeclaratorNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(207);
				bindingPattern();
				setState(208);
				match(ASSIGN);
				setState(209);
				assignmentExpression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclaratorContext extends ParserRuleContext {
		public ConstDeclaratorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_constDeclarator; }
	 
		public ConstDeclaratorContext() { }
		public void copyFrom(ConstDeclaratorContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ConstDeclaratorNodeContext extends ConstDeclaratorContext {
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public ConstDeclaratorNodeContext(ConstDeclaratorContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterConstDeclaratorNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitConstDeclaratorNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitConstDeclaratorNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConstDeclaratorContext constDeclarator() throws RecognitionException {
		ConstDeclaratorContext _localctx = new ConstDeclaratorContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_constDeclarator);
		try {
			_localctx = new ConstDeclaratorNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(213);
			bindingTarget();
			setState(214);
			match(ASSIGN);
			setState(215);
			assignmentExpression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingTargetContext extends ParserRuleContext {
		public BindingTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingTarget; }
	 
		public BindingTargetContext() { }
		public void copyFrom(BindingTargetContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingPatternNodeContext extends BindingTargetContext {
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public BindingPatternNodeContext(BindingTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBindingPatternNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBindingPatternNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBindingPatternNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingIdentifierNodeContext extends BindingTargetContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BindingIdentifierNodeContext(BindingTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBindingIdentifierNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBindingIdentifierNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBindingIdentifierNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingTargetContext bindingTarget() throws RecognitionException {
		BindingTargetContext _localctx = new BindingTargetContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_bindingTarget);
		try {
			setState(219);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case STATIC:
			case FROM:
			case AS:
			case OF:
			case IDENTIFIER:
				_localctx = new BindingIdentifierNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(217);
				identifier();
				}
				break;
			case OPEN_BRACE:
			case OPEN_BRACKET:
				_localctx = new BindingPatternNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(218);
				bindingPattern();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingPatternContext extends ParserRuleContext {
		public BindingPatternContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingPattern; }
	 
		public BindingPatternContext() { }
		public void copyFrom(BindingPatternContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ObjectPatternNodeContext extends BindingPatternContext {
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<BindingPropertyContext> bindingProperty() {
			return getRuleContexts(BindingPropertyContext.class);
		}
		public BindingPropertyContext bindingProperty(int i) {
			return getRuleContext(BindingPropertyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ObjectPatternNodeContext(BindingPatternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterObjectPatternNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitObjectPatternNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitObjectPatternNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ArrayPatternNodeContext extends BindingPatternContext {
		public TerminalNode OPEN_BRACKET() { return getToken(JSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(JSParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public List<BindingElementContext> bindingElement() {
			return getRuleContexts(BindingElementContext.class);
		}
		public BindingElementContext bindingElement(int i) {
			return getRuleContext(BindingElementContext.class,i);
		}
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public ArrayPatternNodeContext(BindingPatternContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArrayPatternNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArrayPatternNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArrayPatternNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingPatternContext bindingPattern() throws RecognitionException {
		BindingPatternContext _localctx = new BindingPatternContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_bindingPattern);
		int _la;
		try {
			int _alt;
			setState(252);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case OPEN_BRACKET:
				_localctx = new ArrayPatternNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(221);
				match(OPEN_BRACKET);
				setState(228);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(223);
						_errHandler.sync(this);
						_la = _input.LA(1);
						if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 481574256640L) != 0) || ((((_la - 116)) & ~0x3f) == 0 && ((1L << (_la - 116)) & 69L) != 0)) {
							{
							setState(222);
							bindingElement();
							}
						}

						setState(225);
						match(COMMA);
						}
						} 
					}
					setState(230);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,9,_ctx);
				}
				setState(234);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case ASYNC:
				case STATIC:
				case FROM:
				case AS:
				case OF:
				case OPEN_BRACE:
				case OPEN_BRACKET:
				case IDENTIFIER:
					{
					setState(231);
					bindingElement();
					}
					break;
				case ELLIPSIS:
					{
					setState(232);
					match(ELLIPSIS);
					setState(233);
					bindingTarget();
					}
					break;
				case CLOSE_BRACKET:
					break;
				default:
					break;
				}
				setState(236);
				match(CLOSE_BRACKET);
				}
				break;
			case OPEN_BRACE:
				_localctx = new ObjectPatternNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(237);
				match(OPEN_BRACE);
				setState(243);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(238);
						bindingProperty();
						setState(239);
						match(COMMA);
						}
						} 
					}
					setState(245);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,11,_ctx);
				}
				setState(249);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case VAR:
				case LET:
				case CONST:
				case TRUE:
				case FALSE:
				case IF:
				case ELSE:
				case FOR:
				case WHILE:
				case DO:
				case BREAK:
				case CONTINUE:
				case RETURN:
				case SWITCH:
				case CASE:
				case DEFAULT:
				case FUNCTION:
				case ASYNC:
				case AWAIT:
				case YIELD:
				case CLASS:
				case EXTENDS:
				case SUPER:
				case THIS:
				case NEW:
				case DELETE:
				case STATIC:
				case TRY:
				case CATCH:
				case FINALLY:
				case THROW:
				case IMPORT:
				case EXPORT:
				case FROM:
				case AS:
				case OF:
				case WITH:
				case TYPEOF:
				case INSTANCEOF:
				case VOID:
				case IN:
				case DEBUGGER:
				case NULL_LITERAL:
				case ENUM:
				case IMPLEMENTS:
				case INTERFACE:
				case PACKAGE:
				case PRIVATE:
				case PROTECTED:
				case PUBLIC:
				case BIGINT:
				case HEX_NUMBER:
				case OCTAL_NUMBER:
				case BINARY_NUMBER:
				case FLOAT:
				case INTEGER:
				case DOUBLE_STRING:
				case SINGLE_STRING:
				case OPEN_BRACKET:
				case IDENTIFIER:
					{
					setState(246);
					bindingProperty();
					}
					break;
				case ELLIPSIS:
					{
					setState(247);
					match(ELLIPSIS);
					setState(248);
					identifier();
					}
					break;
				case CLOSE_BRACE:
					break;
				default:
					break;
				}
				setState(251);
				match(CLOSE_BRACE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingElementContext extends ParserRuleContext {
		public BindingElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingElement; }
	 
		public BindingElementContext() { }
		public void copyFrom(BindingElementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BindingElementNodeContext extends BindingElementContext {
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public BindingElementNodeContext(BindingElementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBindingElementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBindingElementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBindingElementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingElementContext bindingElement() throws RecognitionException {
		BindingElementContext _localctx = new BindingElementContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_bindingElement);
		int _la;
		try {
			_localctx = new BindingElementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(254);
			bindingTarget();
			setState(257);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(255);
				match(ASSIGN);
				setState(256);
				assignmentExpression();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BindingPropertyContext extends ParserRuleContext {
		public BindingPropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bindingProperty; }
	 
		public BindingPropertyContext() { }
		public void copyFrom(BindingPropertyContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class KeyedBindingPropertyNodeContext extends BindingPropertyContext {
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public BindingElementContext bindingElement() {
			return getRuleContext(BindingElementContext.class,0);
		}
		public KeyedBindingPropertyNodeContext(BindingPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterKeyedBindingPropertyNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitKeyedBindingPropertyNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitKeyedBindingPropertyNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ShorthandBindingPropertyNodeContext extends BindingPropertyContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public ShorthandBindingPropertyNodeContext(BindingPropertyContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterShorthandBindingPropertyNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitShorthandBindingPropertyNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitShorthandBindingPropertyNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BindingPropertyContext bindingProperty() throws RecognitionException {
		BindingPropertyContext _localctx = new BindingPropertyContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_bindingProperty);
		int _la;
		try {
			setState(268);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,16,_ctx) ) {
			case 1:
				_localctx = new KeyedBindingPropertyNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(259);
				propertyKey();
				setState(260);
				match(COLON);
				setState(261);
				bindingElement();
				}
				break;
			case 2:
				_localctx = new ShorthandBindingPropertyNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(263);
				identifier();
				setState(266);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==ASSIGN) {
					{
					setState(264);
					match(ASSIGN);
					setState(265);
					assignmentExpression();
					}
				}

				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PrimaryContext extends ParserRuleContext {
		public Token SUPER;
		public LiteralContext literal() {
			return getRuleContext(LiteralContext.class,0);
		}
		public FunctionExpressionContext functionExpression() {
			return getRuleContext(FunctionExpressionContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode THIS() { return getToken(JSParser.THIS, 0); }
		public TerminalNode SUPER() { return getToken(JSParser.SUPER, 0); }
		public ClassExpressionContext classExpression() {
			return getRuleContext(ClassExpressionContext.class,0);
		}
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public TerminalNode REGEX_LITERAL() { return getToken(JSParser.REGEX_LITERAL, 0); }
		public TerminalNode IMPORT() { return getToken(JSParser.IMPORT, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ArrayLiteralContext arrayLiteral() {
			return getRuleContext(ArrayLiteralContext.class,0);
		}
		public ObjectLiteralContext objectLiteral() {
			return getRuleContext(ObjectLiteralContext.class,0);
		}
		public PrimaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primary; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPrimary(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPrimary(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPrimary(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryContext primary() throws RecognitionException {
		PrimaryContext _localctx = new PrimaryContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_primary);
		try {
			setState(290);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,17,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(270);
				literal();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(271);
				functionExpression();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(272);
				identifier();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(273);
				match(THIS);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(274);
				((PrimaryContext)_localctx).SUPER = match(SUPER);
				checkSuper(((PrimaryContext)_localctx).SUPER);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(276);
				classExpression();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(277);
				templateLiteral();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(278);
				match(REGEX_LITERAL);
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(279);
				match(IMPORT);
				setState(280);
				match(OPEN_PAREN);
				setState(281);
				assignmentExpression();
				setState(282);
				match(CLOSE_PAREN);
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(284);
				match(OPEN_PAREN);
				setState(285);
				expression();
				setState(286);
				match(CLOSE_PAREN);
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(288);
				arrayLiteral();
				}
				break;
			case 12:
				enterOuterAlt(_localctx, 12);
				{
				setState(289);
				objectLiteral();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdentifierContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public TerminalNode OF() { return getToken(JSParser.OF, 0); }
		public TerminalNode FROM() { return getToken(JSParser.FROM, 0); }
		public TerminalNode AS() { return getToken(JSParser.AS, 0); }
		public IdentifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_identifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterIdentifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitIdentifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitIdentifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdentifierContext identifier() throws RecognitionException {
		IdentifierContext _localctx = new IdentifierContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_identifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(292);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 481574256640L) != 0) || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TemplateLiteralContext extends ParserRuleContext {
		public TerminalNode TEMPLATE_LITERAL() { return getToken(JSParser.TEMPLATE_LITERAL, 0); }
		public TerminalNode TEMPLATE_END() { return getToken(JSParser.TEMPLATE_END, 0); }
		public List<TerminalNode> TEMPLATE_TEXT() { return getTokens(JSParser.TEMPLATE_TEXT); }
		public TerminalNode TEMPLATE_TEXT(int i) {
			return getToken(JSParser.TEMPLATE_TEXT, i);
		}
		public List<TerminalNode> TEMPLATE_ESCAPE() { return getTokens(JSParser.TEMPLATE_ESCAPE); }
		public TerminalNode TEMPLATE_ESCAPE(int i) {
			return getToken(JSParser.TEMPLATE_ESCAPE, i);
		}
		public List<TerminalNode> TEMPLATE_DOLLAR() { return getTokens(JSParser.TEMPLATE_DOLLAR); }
		public TerminalNode TEMPLATE_DOLLAR(int i) {
			return getToken(JSParser.TEMPLATE_DOLLAR, i);
		}
		public List<TerminalNode> TEMPLATE_INTERPOLATION_START() { return getTokens(JSParser.TEMPLATE_INTERPOLATION_START); }
		public TerminalNode TEMPLATE_INTERPOLATION_START(int i) {
			return getToken(JSParser.TEMPLATE_INTERPOLATION_START, i);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public List<TerminalNode> CLOSE_BRACE() { return getTokens(JSParser.CLOSE_BRACE); }
		public TerminalNode CLOSE_BRACE(int i) {
			return getToken(JSParser.CLOSE_BRACE, i);
		}
		public TemplateLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_templateLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTemplateLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTemplateLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTemplateLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TemplateLiteralContext templateLiteral() throws RecognitionException {
		TemplateLiteralContext _localctx = new TemplateLiteralContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_templateLiteral);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(294);
			match(TEMPLATE_LITERAL);
			setState(304);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (((((_la - 130)) & ~0x3f) == 0 && ((1L << (_la - 130)) & 15L) != 0)) {
				{
				setState(302);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case TEMPLATE_TEXT:
					{
					setState(295);
					match(TEMPLATE_TEXT);
					}
					break;
				case TEMPLATE_ESCAPE:
					{
					setState(296);
					match(TEMPLATE_ESCAPE);
					}
					break;
				case TEMPLATE_DOLLAR:
					{
					setState(297);
					match(TEMPLATE_DOLLAR);
					}
					break;
				case TEMPLATE_INTERPOLATION_START:
					{
					setState(298);
					match(TEMPLATE_INTERPOLATION_START);
					setState(299);
					expression();
					setState(300);
					match(CLOSE_BRACE);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				setState(306);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(307);
			match(TEMPLATE_END);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrayLiteralContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACKET() { return getToken(JSParser.OPEN_BRACKET, 0); }
		public TerminalNode CLOSE_BRACKET() { return getToken(JSParser.CLOSE_BRACKET, 0); }
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public ArrayLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrayLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArrayLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArrayLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArrayLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrayLiteralContext arrayLiteral() throws RecognitionException {
		ArrayLiteralContext _localctx = new ArrayLiteralContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_arrayLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(309);
			match(OPEN_BRACKET);
			setState(316);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(311);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4602720000375521472L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 311980239829860355L) != 0)) {
						{
						setState(310);
						argument();
						}
					}

					setState(313);
					match(COMMA);
					}
					} 
				}
				setState(318);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,21,_ctx);
			}
			setState(320);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4602720000375521472L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 311980239829860355L) != 0)) {
				{
				setState(319);
				argument();
				}
			}

			setState(322);
			match(CLOSE_BRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ObjectLiteralContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<PropertyContext> property() {
			return getRuleContexts(PropertyContext.class);
		}
		public PropertyContext property(int i) {
			return getRuleContext(PropertyContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ObjectLiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_objectLiteral; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterObjectLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitObjectLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitObjectLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ObjectLiteralContext objectLiteral() throws RecognitionException {
		ObjectLiteralContext _localctx = new ObjectLiteralContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_objectLiteral);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(324);
			match(OPEN_BRACE);
			setState(336);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,25,_ctx) ) {
			case 1:
				{
				setState(325);
				property();
				setState(330);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(326);
						match(COMMA);
						setState(327);
						property();
						}
						} 
					}
					setState(332);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,23,_ctx);
				}
				setState(334);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(333);
					match(COMMA);
					}
				}

				}
				break;
			}
			setState(338);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyContext extends ParserRuleContext {
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public PropertyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_property; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterProperty(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitProperty(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitProperty(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyContext property() throws RecognitionException {
		PropertyContext _localctx = new PropertyContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_property);
		try {
			setState(348);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,26,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(340);
				propertyKey();
				setState(341);
				match(COLON);
				setState(342);
				assignmentExpression();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(344);
				identifier();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(345);
				match(ELLIPSIS);
				setState(346);
				assignmentExpression();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(347);
				methodDefinition();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyKeyContext extends ParserRuleContext {
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode DOUBLE_STRING() { return getToken(JSParser.DOUBLE_STRING, 0); }
		public TerminalNode SINGLE_STRING() { return getToken(JSParser.SINGLE_STRING, 0); }
		public TerminalNode INTEGER() { return getToken(JSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JSParser.FLOAT, 0); }
		public TerminalNode BIGINT() { return getToken(JSParser.BIGINT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(JSParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(JSParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(JSParser.BINARY_NUMBER, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(JSParser.OPEN_BRACKET, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(JSParser.CLOSE_BRACKET, 0); }
		public PropertyKeyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyKey; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPropertyKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPropertyKey(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPropertyKey(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyKeyContext propertyKey() throws RecognitionException {
		PropertyKeyContext _localctx = new PropertyKeyContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_propertyKey);
		try {
			setState(363);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
			case CONST:
			case TRUE:
			case FALSE:
			case IF:
			case ELSE:
			case FOR:
			case WHILE:
			case DO:
			case BREAK:
			case CONTINUE:
			case RETURN:
			case SWITCH:
			case CASE:
			case DEFAULT:
			case FUNCTION:
			case ASYNC:
			case AWAIT:
			case YIELD:
			case CLASS:
			case EXTENDS:
			case SUPER:
			case THIS:
			case NEW:
			case DELETE:
			case STATIC:
			case TRY:
			case CATCH:
			case FINALLY:
			case THROW:
			case IMPORT:
			case EXPORT:
			case FROM:
			case AS:
			case OF:
			case WITH:
			case TYPEOF:
			case INSTANCEOF:
			case VOID:
			case IN:
			case DEBUGGER:
			case NULL_LITERAL:
			case ENUM:
			case IMPLEMENTS:
			case INTERFACE:
			case PACKAGE:
			case PRIVATE:
			case PROTECTED:
			case PUBLIC:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(350);
				propertyName();
				}
				break;
			case DOUBLE_STRING:
				enterOuterAlt(_localctx, 2);
				{
				setState(351);
				match(DOUBLE_STRING);
				}
				break;
			case SINGLE_STRING:
				enterOuterAlt(_localctx, 3);
				{
				setState(352);
				match(SINGLE_STRING);
				}
				break;
			case INTEGER:
				enterOuterAlt(_localctx, 4);
				{
				setState(353);
				match(INTEGER);
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 5);
				{
				setState(354);
				match(FLOAT);
				}
				break;
			case BIGINT:
				enterOuterAlt(_localctx, 6);
				{
				setState(355);
				match(BIGINT);
				}
				break;
			case HEX_NUMBER:
				enterOuterAlt(_localctx, 7);
				{
				setState(356);
				match(HEX_NUMBER);
				}
				break;
			case OCTAL_NUMBER:
				enterOuterAlt(_localctx, 8);
				{
				setState(357);
				match(OCTAL_NUMBER);
				}
				break;
			case BINARY_NUMBER:
				enterOuterAlt(_localctx, 9);
				{
				setState(358);
				match(BINARY_NUMBER);
				}
				break;
			case OPEN_BRACKET:
				enterOuterAlt(_localctx, 10);
				{
				setState(359);
				match(OPEN_BRACKET);
				setState(360);
				assignmentExpression();
				setState(361);
				match(CLOSE_BRACKET);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LiteralContext extends ParserRuleContext {
		public TerminalNode INTEGER() { return getToken(JSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JSParser.FLOAT, 0); }
		public TerminalNode BIGINT() { return getToken(JSParser.BIGINT, 0); }
		public TerminalNode HEX_NUMBER() { return getToken(JSParser.HEX_NUMBER, 0); }
		public TerminalNode OCTAL_NUMBER() { return getToken(JSParser.OCTAL_NUMBER, 0); }
		public TerminalNode BINARY_NUMBER() { return getToken(JSParser.BINARY_NUMBER, 0); }
		public TerminalNode DOUBLE_STRING() { return getToken(JSParser.DOUBLE_STRING, 0); }
		public TerminalNode SINGLE_STRING() { return getToken(JSParser.SINGLE_STRING, 0); }
		public TerminalNode TRUE() { return getToken(JSParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JSParser.FALSE, 0); }
		public TerminalNode NULL_LITERAL() { return getToken(JSParser.NULL_LITERAL, 0); }
		public LiteralContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_literal; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLiteral(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLiteral(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLiteral(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LiteralContext literal() throws RecognitionException {
		LiteralContext _localctx = new LiteralContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_literal);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(365);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 2296870994331041984L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class PropertyNameContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public TerminalNode TRUE() { return getToken(JSParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JSParser.FALSE, 0); }
		public TerminalNode NULL_LITERAL() { return getToken(JSParser.NULL_LITERAL, 0); }
		public TerminalNode IF() { return getToken(JSParser.IF, 0); }
		public TerminalNode ELSE() { return getToken(JSParser.ELSE, 0); }
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode WHILE() { return getToken(JSParser.WHILE, 0); }
		public TerminalNode DO() { return getToken(JSParser.DO, 0); }
		public TerminalNode BREAK() { return getToken(JSParser.BREAK, 0); }
		public TerminalNode CONTINUE() { return getToken(JSParser.CONTINUE, 0); }
		public TerminalNode RETURN() { return getToken(JSParser.RETURN, 0); }
		public TerminalNode SWITCH() { return getToken(JSParser.SWITCH, 0); }
		public TerminalNode CASE() { return getToken(JSParser.CASE, 0); }
		public TerminalNode DEFAULT() { return getToken(JSParser.DEFAULT, 0); }
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode AWAIT() { return getToken(JSParser.AWAIT, 0); }
		public TerminalNode YIELD() { return getToken(JSParser.YIELD, 0); }
		public TerminalNode CLASS() { return getToken(JSParser.CLASS, 0); }
		public TerminalNode EXTENDS() { return getToken(JSParser.EXTENDS, 0); }
		public TerminalNode SUPER() { return getToken(JSParser.SUPER, 0); }
		public TerminalNode THIS() { return getToken(JSParser.THIS, 0); }
		public TerminalNode NEW() { return getToken(JSParser.NEW, 0); }
		public TerminalNode DELETE() { return getToken(JSParser.DELETE, 0); }
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public TerminalNode TRY() { return getToken(JSParser.TRY, 0); }
		public TerminalNode CATCH() { return getToken(JSParser.CATCH, 0); }
		public TerminalNode FINALLY() { return getToken(JSParser.FINALLY, 0); }
		public TerminalNode THROW() { return getToken(JSParser.THROW, 0); }
		public TerminalNode IMPORT() { return getToken(JSParser.IMPORT, 0); }
		public TerminalNode EXPORT() { return getToken(JSParser.EXPORT, 0); }
		public TerminalNode FROM() { return getToken(JSParser.FROM, 0); }
		public TerminalNode AS() { return getToken(JSParser.AS, 0); }
		public TerminalNode OF() { return getToken(JSParser.OF, 0); }
		public TerminalNode WITH() { return getToken(JSParser.WITH, 0); }
		public TerminalNode TYPEOF() { return getToken(JSParser.TYPEOF, 0); }
		public TerminalNode INSTANCEOF() { return getToken(JSParser.INSTANCEOF, 0); }
		public TerminalNode VOID() { return getToken(JSParser.VOID, 0); }
		public TerminalNode IN() { return getToken(JSParser.IN, 0); }
		public TerminalNode DEBUGGER() { return getToken(JSParser.DEBUGGER, 0); }
		public TerminalNode ENUM() { return getToken(JSParser.ENUM, 0); }
		public TerminalNode IMPLEMENTS() { return getToken(JSParser.IMPLEMENTS, 0); }
		public TerminalNode INTERFACE() { return getToken(JSParser.INTERFACE, 0); }
		public TerminalNode PACKAGE() { return getToken(JSParser.PACKAGE, 0); }
		public TerminalNode PRIVATE() { return getToken(JSParser.PRIVATE, 0); }
		public TerminalNode PROTECTED() { return getToken(JSParser.PROTECTED, 0); }
		public TerminalNode PUBLIC() { return getToken(JSParser.PUBLIC, 0); }
		public PropertyNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_propertyName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPropertyName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPropertyName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPropertyName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PropertyNameContext propertyName() throws RecognitionException {
		PropertyNameContext _localctx = new PropertyNameContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_propertyName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(367);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 9007199254740984L) != 0) || _la==IDENTIFIER) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentsContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public List<ArgumentContext> argument() {
			return getRuleContexts(ArgumentContext.class);
		}
		public ArgumentContext argument(int i) {
			return getRuleContext(ArgumentContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ArgumentsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arguments; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArguments(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArguments(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArguments(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentsContext arguments() throws RecognitionException {
		ArgumentsContext _localctx = new ArgumentsContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_arguments);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(369);
			match(OPEN_PAREN);
			setState(381);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4602720000375521472L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 311980239829860355L) != 0)) {
				{
				setState(370);
				argument();
				setState(375);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(371);
						match(COMMA);
						setState(372);
						argument();
						}
						} 
					}
					setState(377);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,28,_ctx);
				}
				setState(379);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(378);
					match(COMMA);
					}
				}

				}
			}

			setState(383);
			match(CLOSE_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArgumentContext extends ParserRuleContext {
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public ArgumentContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_argument; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArgument(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArgument(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArgument(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgumentContext argument() throws RecognitionException {
		ArgumentContext _localctx = new ArgumentContext(_ctx, getState());
		enterRule(_localctx, 36, RULE_argument);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(386);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ELLIPSIS) {
				{
				setState(385);
				match(ELLIPSIS);
				}
			}

			setState(388);
			assignmentExpression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MemberExpressionContext extends ParserRuleContext {
		public PrimaryContext primary() {
			return getRuleContext(PrimaryContext.class,0);
		}
		public TerminalNode NEW() { return getToken(JSParser.NEW, 0); }
		public MemberExpressionContext memberExpression() {
			return getRuleContext(MemberExpressionContext.class,0);
		}
		public ArgumentsContext arguments() {
			return getRuleContext(ArgumentsContext.class,0);
		}
		public TerminalNode DOT() { return getToken(JSParser.DOT, 0); }
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(JSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode OPTIONAL_CHAIN() { return getToken(JSParser.OPTIONAL_CHAIN, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(JSParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(JSParser.CLOSE_BRACKET, 0); }
		public TemplateLiteralContext templateLiteral() {
			return getRuleContext(TemplateLiteralContext.class,0);
		}
		public MemberExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_memberExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMemberExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMemberExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMemberExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MemberExpressionContext memberExpression() throws RecognitionException {
		return memberExpression(0);
	}

	private MemberExpressionContext memberExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		MemberExpressionContext _localctx = new MemberExpressionContext(_ctx, _parentState);
		MemberExpressionContext _prevctx = _localctx;
		int _startState = 38;
		enterRecursionRule(_localctx, 38, RULE_memberExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(397);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
			case FUNCTION:
			case ASYNC:
			case CLASS:
			case SUPER:
			case THIS:
			case STATIC:
			case IMPORT:
			case FROM:
			case AS:
			case OF:
			case NULL_LITERAL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case DOUBLE_STRING:
			case SINGLE_STRING:
			case TEMPLATE_LITERAL:
			case REGEX_LITERAL:
			case OPEN_PAREN:
			case OPEN_BRACE:
			case OPEN_BRACKET:
			case IDENTIFIER:
				{
				setState(391);
				primary();
				}
				break;
			case NEW:
				{
				setState(392);
				match(NEW);
				setState(393);
				memberExpression(0);
				setState(395);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,32,_ctx) ) {
				case 1:
					{
					setState(394);
					arguments();
					}
					break;
				}
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(426);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(424);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,36,_ctx) ) {
					case 1:
						{
						_localctx = new MemberExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_memberExpression);
						setState(399);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(400);
						match(DOT);
						setState(403);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case VAR:
						case LET:
						case CONST:
						case TRUE:
						case FALSE:
						case IF:
						case ELSE:
						case FOR:
						case WHILE:
						case DO:
						case BREAK:
						case CONTINUE:
						case RETURN:
						case SWITCH:
						case CASE:
						case DEFAULT:
						case FUNCTION:
						case ASYNC:
						case AWAIT:
						case YIELD:
						case CLASS:
						case EXTENDS:
						case SUPER:
						case THIS:
						case NEW:
						case DELETE:
						case STATIC:
						case TRY:
						case CATCH:
						case FINALLY:
						case THROW:
						case IMPORT:
						case EXPORT:
						case FROM:
						case AS:
						case OF:
						case WITH:
						case TYPEOF:
						case INSTANCEOF:
						case VOID:
						case IN:
						case DEBUGGER:
						case NULL_LITERAL:
						case ENUM:
						case IMPLEMENTS:
						case INTERFACE:
						case PACKAGE:
						case PRIVATE:
						case PROTECTED:
						case PUBLIC:
						case IDENTIFIER:
							{
							setState(401);
							propertyName();
							}
							break;
						case PRIVATE_IDENTIFIER:
							{
							setState(402);
							match(PRIVATE_IDENTIFIER);
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						}
						break;
					case 2:
						{
						_localctx = new MemberExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_memberExpression);
						setState(405);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(406);
						match(OPTIONAL_CHAIN);
						setState(413);
						_errHandler.sync(this);
						switch (_input.LA(1)) {
						case VAR:
						case LET:
						case CONST:
						case TRUE:
						case FALSE:
						case IF:
						case ELSE:
						case FOR:
						case WHILE:
						case DO:
						case BREAK:
						case CONTINUE:
						case RETURN:
						case SWITCH:
						case CASE:
						case DEFAULT:
						case FUNCTION:
						case ASYNC:
						case AWAIT:
						case YIELD:
						case CLASS:
						case EXTENDS:
						case SUPER:
						case THIS:
						case NEW:
						case DELETE:
						case STATIC:
						case TRY:
						case CATCH:
						case FINALLY:
						case THROW:
						case IMPORT:
						case EXPORT:
						case FROM:
						case AS:
						case OF:
						case WITH:
						case TYPEOF:
						case INSTANCEOF:
						case VOID:
						case IN:
						case DEBUGGER:
						case NULL_LITERAL:
						case ENUM:
						case IMPLEMENTS:
						case INTERFACE:
						case PACKAGE:
						case PRIVATE:
						case PROTECTED:
						case PUBLIC:
						case IDENTIFIER:
							{
							setState(407);
							propertyName();
							}
							break;
						case OPEN_BRACKET:
							{
							setState(408);
							match(OPEN_BRACKET);
							setState(409);
							expression();
							setState(410);
							match(CLOSE_BRACKET);
							}
							break;
						case OPEN_PAREN:
							{
							setState(412);
							arguments();
							}
							break;
						default:
							throw new NoViableAltException(this);
						}
						}
						break;
					case 3:
						{
						_localctx = new MemberExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_memberExpression);
						setState(415);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(416);
						templateLiteral();
						}
						break;
					case 4:
						{
						_localctx = new MemberExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_memberExpression);
						setState(417);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(418);
						match(OPEN_BRACKET);
						setState(419);
						expression();
						setState(420);
						match(CLOSE_BRACKET);
						}
						break;
					case 5:
						{
						_localctx = new MemberExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_memberExpression);
						setState(422);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(423);
						arguments();
						}
						break;
					}
					} 
				}
				setState(428);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,37,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UpdateExpressionContext extends ParserRuleContext {
		public MemberExpressionContext memberExpression() {
			return getRuleContext(MemberExpressionContext.class,0);
		}
		public UpdateTargetContext updateTarget() {
			return getRuleContext(UpdateTargetContext.class,0);
		}
		public TerminalNode INCREMENT() { return getToken(JSParser.INCREMENT, 0); }
		public TerminalNode DECREMENT() { return getToken(JSParser.DECREMENT, 0); }
		public UpdateExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_updateExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterUpdateExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitUpdateExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitUpdateExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UpdateExpressionContext updateExpression() throws RecognitionException {
		UpdateExpressionContext _localctx = new UpdateExpressionContext(_ctx, getState());
		enterRule(_localctx, 40, RULE_updateExpression);
		int _la;
		try {
			setState(436);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,38,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(429);
				memberExpression(0);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(430);
				_la = _input.LA(1);
				if ( !(_la==INCREMENT || _la==DECREMENT) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(431);
				updateTarget();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(432);
				updateTarget();
				setState(433);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				setState(434);
				_la = _input.LA(1);
				if ( !(_la==INCREMENT || _la==DECREMENT) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UnaryExpressionContext extends ParserRuleContext {
		public UpdateExpressionContext updateExpression() {
			return getRuleContext(UpdateExpressionContext.class,0);
		}
		public UnaryExpressionContext unaryExpression() {
			return getRuleContext(UnaryExpressionContext.class,0);
		}
		public TerminalNode DELETE() { return getToken(JSParser.DELETE, 0); }
		public TerminalNode VOID() { return getToken(JSParser.VOID, 0); }
		public TerminalNode TYPEOF() { return getToken(JSParser.TYPEOF, 0); }
		public TerminalNode PLUS() { return getToken(JSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JSParser.MINUS, 0); }
		public TerminalNode BIT_NOT() { return getToken(JSParser.BIT_NOT, 0); }
		public TerminalNode LOGICAL_NOT() { return getToken(JSParser.LOGICAL_NOT, 0); }
		public AwaitExpressionContext awaitExpression() {
			return getRuleContext(AwaitExpressionContext.class,0);
		}
		public UnaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_unaryExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterUnaryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitUnaryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitUnaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UnaryExpressionContext unaryExpression() throws RecognitionException {
		UnaryExpressionContext _localctx = new UnaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 42, RULE_unaryExpression);
		int _la;
		try {
			setState(442);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUE:
			case FALSE:
			case FUNCTION:
			case ASYNC:
			case CLASS:
			case SUPER:
			case THIS:
			case NEW:
			case STATIC:
			case IMPORT:
			case FROM:
			case AS:
			case OF:
			case NULL_LITERAL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case DOUBLE_STRING:
			case SINGLE_STRING:
			case TEMPLATE_LITERAL:
			case REGEX_LITERAL:
			case INCREMENT:
			case DECREMENT:
			case OPEN_PAREN:
			case OPEN_BRACE:
			case OPEN_BRACKET:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(438);
				updateExpression();
				}
				break;
			case DELETE:
			case TYPEOF:
			case VOID:
			case PLUS:
			case MINUS:
			case BIT_NOT:
			case LOGICAL_NOT:
				enterOuterAlt(_localctx, 2);
				{
				setState(439);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 5497826574336L) != 0) || ((((_la - 101)) & ~0x3f) == 0 && ((1L << (_la - 101)) & 771L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(440);
				unaryExpression();
				}
				break;
			case AWAIT:
				enterOuterAlt(_localctx, 3);
				{
				setState(441);
				awaitExpression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExponentiationExpressionContext extends ParserRuleContext {
		public UnaryExpressionContext unaryExpression() {
			return getRuleContext(UnaryExpressionContext.class,0);
		}
		public UpdateExpressionContext updateExpression() {
			return getRuleContext(UpdateExpressionContext.class,0);
		}
		public TerminalNode POW() { return getToken(JSParser.POW, 0); }
		public ExponentiationExpressionContext exponentiationExpression() {
			return getRuleContext(ExponentiationExpressionContext.class,0);
		}
		public ExponentiationExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exponentiationExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExponentiationExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExponentiationExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExponentiationExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExponentiationExpressionContext exponentiationExpression() throws RecognitionException {
		ExponentiationExpressionContext _localctx = new ExponentiationExpressionContext(_ctx, getState());
		enterRule(_localctx, 44, RULE_exponentiationExpression);
		try {
			setState(449);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,40,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(444);
				unaryExpression();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(445);
				updateExpression();
				setState(446);
				match(POW);
				setState(447);
				exponentiationExpression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MultiplicativeExpressionContext extends ParserRuleContext {
		public ExponentiationExpressionContext exponentiationExpression() {
			return getRuleContext(ExponentiationExpressionContext.class,0);
		}
		public MultiplicativeExpressionContext multiplicativeExpression() {
			return getRuleContext(MultiplicativeExpressionContext.class,0);
		}
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(JSParser.DIV, 0); }
		public TerminalNode MOD() { return getToken(JSParser.MOD, 0); }
		public MultiplicativeExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_multiplicativeExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMultiplicativeExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMultiplicativeExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMultiplicativeExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MultiplicativeExpressionContext multiplicativeExpression() throws RecognitionException {
		return multiplicativeExpression(0);
	}

	private MultiplicativeExpressionContext multiplicativeExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		MultiplicativeExpressionContext _localctx = new MultiplicativeExpressionContext(_ctx, _parentState);
		MultiplicativeExpressionContext _prevctx = _localctx;
		int _startState = 46;
		enterRecursionRule(_localctx, 46, RULE_multiplicativeExpression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(452);
			exponentiationExpression();
			}
			_ctx.stop = _input.LT(-1);
			setState(459);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,41,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new MultiplicativeExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_multiplicativeExpression);
					setState(454);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(455);
					_la = _input.LA(1);
					if ( !(((((_la - 103)) & ~0x3f) == 0 && ((1L << (_la - 103)) & 7L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(456);
					exponentiationExpression();
					}
					} 
				}
				setState(461);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,41,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AdditiveExpressionContext extends ParserRuleContext {
		public MultiplicativeExpressionContext multiplicativeExpression() {
			return getRuleContext(MultiplicativeExpressionContext.class,0);
		}
		public AdditiveExpressionContext additiveExpression() {
			return getRuleContext(AdditiveExpressionContext.class,0);
		}
		public TerminalNode PLUS() { return getToken(JSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JSParser.MINUS, 0); }
		public AdditiveExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_additiveExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAdditiveExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAdditiveExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAdditiveExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AdditiveExpressionContext additiveExpression() throws RecognitionException {
		return additiveExpression(0);
	}

	private AdditiveExpressionContext additiveExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		AdditiveExpressionContext _localctx = new AdditiveExpressionContext(_ctx, _parentState);
		AdditiveExpressionContext _prevctx = _localctx;
		int _startState = 48;
		enterRecursionRule(_localctx, 48, RULE_additiveExpression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(463);
			multiplicativeExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(470);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,42,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new AdditiveExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_additiveExpression);
					setState(465);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(466);
					_la = _input.LA(1);
					if ( !(_la==PLUS || _la==MINUS) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(467);
					multiplicativeExpression(0);
					}
					} 
				}
				setState(472);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,42,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ShiftExpressionContext extends ParserRuleContext {
		public AdditiveExpressionContext additiveExpression() {
			return getRuleContext(AdditiveExpressionContext.class,0);
		}
		public ShiftExpressionContext shiftExpression() {
			return getRuleContext(ShiftExpressionContext.class,0);
		}
		public TerminalNode LEFT_SHIFT() { return getToken(JSParser.LEFT_SHIFT, 0); }
		public TerminalNode RIGHT_SHIFT() { return getToken(JSParser.RIGHT_SHIFT, 0); }
		public TerminalNode URSHIFT() { return getToken(JSParser.URSHIFT, 0); }
		public ShiftExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_shiftExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterShiftExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitShiftExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitShiftExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ShiftExpressionContext shiftExpression() throws RecognitionException {
		return shiftExpression(0);
	}

	private ShiftExpressionContext shiftExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ShiftExpressionContext _localctx = new ShiftExpressionContext(_ctx, _parentState);
		ShiftExpressionContext _prevctx = _localctx;
		int _startState = 50;
		enterRecursionRule(_localctx, 50, RULE_shiftExpression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(474);
			additiveExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(481);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,43,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new ShiftExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_shiftExpression);
					setState(476);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(477);
					_la = _input.LA(1);
					if ( !(((((_la - 76)) & ~0x3f) == 0 && ((1L << (_la - 76)) & 393217L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(478);
					additiveExpression(0);
					}
					} 
				}
				setState(483);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,43,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RelationalExpressionContext extends ParserRuleContext {
		public ShiftExpressionContext shiftExpression() {
			return getRuleContext(ShiftExpressionContext.class,0);
		}
		public RelationalExpressionContext relationalExpression() {
			return getRuleContext(RelationalExpressionContext.class,0);
		}
		public TerminalNode LT() { return getToken(JSParser.LT, 0); }
		public TerminalNode GT() { return getToken(JSParser.GT, 0); }
		public TerminalNode LTE() { return getToken(JSParser.LTE, 0); }
		public TerminalNode GTE() { return getToken(JSParser.GTE, 0); }
		public TerminalNode IN() { return getToken(JSParser.IN, 0); }
		public TerminalNode INSTANCEOF() { return getToken(JSParser.INSTANCEOF, 0); }
		public RelationalExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_relationalExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterRelationalExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitRelationalExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitRelationalExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RelationalExpressionContext relationalExpression() throws RecognitionException {
		return relationalExpression(0);
	}

	private RelationalExpressionContext relationalExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		RelationalExpressionContext _localctx = new RelationalExpressionContext(_ctx, _parentState);
		RelationalExpressionContext _prevctx = _localctx;
		int _startState = 52;
		enterRecursionRule(_localctx, 52, RULE_relationalExpression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(485);
			shiftExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(492);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new RelationalExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_relationalExpression);
					setState(487);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(488);
					_la = _input.LA(1);
					if ( !(((((_la - 41)) & ~0x3f) == 0 && ((1L << (_la - 41)) & 864902234687668229L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(489);
					shiftExpression(0);
					}
					} 
				}
				setState(494);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,44,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EqualityExpressionContext extends ParserRuleContext {
		public RelationalExpressionContext relationalExpression() {
			return getRuleContext(RelationalExpressionContext.class,0);
		}
		public EqualityExpressionContext equalityExpression() {
			return getRuleContext(EqualityExpressionContext.class,0);
		}
		public TerminalNode EQ() { return getToken(JSParser.EQ, 0); }
		public TerminalNode NEQ() { return getToken(JSParser.NEQ, 0); }
		public TerminalNode STRICT_EQ() { return getToken(JSParser.STRICT_EQ, 0); }
		public TerminalNode STRICT_NEQ() { return getToken(JSParser.STRICT_NEQ, 0); }
		public EqualityExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_equalityExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterEqualityExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitEqualityExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitEqualityExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EqualityExpressionContext equalityExpression() throws RecognitionException {
		return equalityExpression(0);
	}

	private EqualityExpressionContext equalityExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		EqualityExpressionContext _localctx = new EqualityExpressionContext(_ctx, _parentState);
		EqualityExpressionContext _prevctx = _localctx;
		int _startState = 54;
		enterRecursionRule(_localctx, 54, RULE_equalityExpression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(496);
			relationalExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(503);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,45,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new EqualityExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_equalityExpression);
					setState(498);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(499);
					_la = _input.LA(1);
					if ( !(((((_la - 74)) & ~0x3f) == 0 && ((1L << (_la - 74)) & 6147L) != 0)) ) {
					_errHandler.recoverInline(this);
					}
					else {
						if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
						_errHandler.reportMatch(this);
						consume();
					}
					setState(500);
					relationalExpression(0);
					}
					} 
				}
				setState(505);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,45,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BitwiseANDExpressionContext extends ParserRuleContext {
		public EqualityExpressionContext equalityExpression() {
			return getRuleContext(EqualityExpressionContext.class,0);
		}
		public BitwiseANDExpressionContext bitwiseANDExpression() {
			return getRuleContext(BitwiseANDExpressionContext.class,0);
		}
		public TerminalNode BIT_AND() { return getToken(JSParser.BIT_AND, 0); }
		public BitwiseANDExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bitwiseANDExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBitwiseANDExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBitwiseANDExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBitwiseANDExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BitwiseANDExpressionContext bitwiseANDExpression() throws RecognitionException {
		return bitwiseANDExpression(0);
	}

	private BitwiseANDExpressionContext bitwiseANDExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		BitwiseANDExpressionContext _localctx = new BitwiseANDExpressionContext(_ctx, _parentState);
		BitwiseANDExpressionContext _prevctx = _localctx;
		int _startState = 56;
		enterRecursionRule(_localctx, 56, RULE_bitwiseANDExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(507);
			equalityExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(514);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,46,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new BitwiseANDExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_bitwiseANDExpression);
					setState(509);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(510);
					match(BIT_AND);
					setState(511);
					equalityExpression(0);
					}
					} 
				}
				setState(516);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,46,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BitwiseXORExpressionContext extends ParserRuleContext {
		public BitwiseANDExpressionContext bitwiseANDExpression() {
			return getRuleContext(BitwiseANDExpressionContext.class,0);
		}
		public BitwiseXORExpressionContext bitwiseXORExpression() {
			return getRuleContext(BitwiseXORExpressionContext.class,0);
		}
		public TerminalNode BIT_XOR() { return getToken(JSParser.BIT_XOR, 0); }
		public BitwiseXORExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bitwiseXORExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBitwiseXORExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBitwiseXORExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBitwiseXORExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BitwiseXORExpressionContext bitwiseXORExpression() throws RecognitionException {
		return bitwiseXORExpression(0);
	}

	private BitwiseXORExpressionContext bitwiseXORExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		BitwiseXORExpressionContext _localctx = new BitwiseXORExpressionContext(_ctx, _parentState);
		BitwiseXORExpressionContext _prevctx = _localctx;
		int _startState = 58;
		enterRecursionRule(_localctx, 58, RULE_bitwiseXORExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(518);
			bitwiseANDExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(525);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new BitwiseXORExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_bitwiseXORExpression);
					setState(520);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(521);
					match(BIT_XOR);
					setState(522);
					bitwiseANDExpression(0);
					}
					} 
				}
				setState(527);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,47,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BitwiseORExpressionContext extends ParserRuleContext {
		public BitwiseXORExpressionContext bitwiseXORExpression() {
			return getRuleContext(BitwiseXORExpressionContext.class,0);
		}
		public BitwiseORExpressionContext bitwiseORExpression() {
			return getRuleContext(BitwiseORExpressionContext.class,0);
		}
		public TerminalNode BIT_OR() { return getToken(JSParser.BIT_OR, 0); }
		public BitwiseORExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_bitwiseORExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBitwiseORExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBitwiseORExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBitwiseORExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BitwiseORExpressionContext bitwiseORExpression() throws RecognitionException {
		return bitwiseORExpression(0);
	}

	private BitwiseORExpressionContext bitwiseORExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		BitwiseORExpressionContext _localctx = new BitwiseORExpressionContext(_ctx, _parentState);
		BitwiseORExpressionContext _prevctx = _localctx;
		int _startState = 60;
		enterRecursionRule(_localctx, 60, RULE_bitwiseORExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(529);
			bitwiseXORExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(536);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,48,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new BitwiseORExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_bitwiseORExpression);
					setState(531);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(532);
					match(BIT_OR);
					setState(533);
					bitwiseXORExpression(0);
					}
					} 
				}
				setState(538);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,48,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicalANDExpressionContext extends ParserRuleContext {
		public BitwiseORExpressionContext bitwiseORExpression() {
			return getRuleContext(BitwiseORExpressionContext.class,0);
		}
		public LogicalANDExpressionContext logicalANDExpression() {
			return getRuleContext(LogicalANDExpressionContext.class,0);
		}
		public TerminalNode LOGICAL_AND() { return getToken(JSParser.LOGICAL_AND, 0); }
		public LogicalANDExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicalANDExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLogicalANDExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLogicalANDExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLogicalANDExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogicalANDExpressionContext logicalANDExpression() throws RecognitionException {
		return logicalANDExpression(0);
	}

	private LogicalANDExpressionContext logicalANDExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		LogicalANDExpressionContext _localctx = new LogicalANDExpressionContext(_ctx, _parentState);
		LogicalANDExpressionContext _prevctx = _localctx;
		int _startState = 62;
		enterRecursionRule(_localctx, 62, RULE_logicalANDExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(540);
			bitwiseORExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(547);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new LogicalANDExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_logicalANDExpression);
					setState(542);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(543);
					match(LOGICAL_AND);
					setState(544);
					bitwiseORExpression(0);
					}
					} 
				}
				setState(549);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,49,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LogicalORExpressionContext extends ParserRuleContext {
		public LogicalANDExpressionContext logicalANDExpression() {
			return getRuleContext(LogicalANDExpressionContext.class,0);
		}
		public LogicalORExpressionContext logicalORExpression() {
			return getRuleContext(LogicalORExpressionContext.class,0);
		}
		public TerminalNode LOGICAL_OR() { return getToken(JSParser.LOGICAL_OR, 0); }
		public LogicalORExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_logicalORExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLogicalORExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLogicalORExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLogicalORExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LogicalORExpressionContext logicalORExpression() throws RecognitionException {
		return logicalORExpression(0);
	}

	private LogicalORExpressionContext logicalORExpression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		LogicalORExpressionContext _localctx = new LogicalORExpressionContext(_ctx, _parentState);
		LogicalORExpressionContext _prevctx = _localctx;
		int _startState = 64;
		enterRecursionRule(_localctx, 64, RULE_logicalORExpression, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(551);
			logicalANDExpression(0);
			}
			_ctx.stop = _input.LT(-1);
			setState(558);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					{
					_localctx = new LogicalORExpressionContext(_parentctx, _parentState);
					pushNewRecursionContext(_localctx, _startState, RULE_logicalORExpression);
					setState(553);
					if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
					setState(554);
					match(LOGICAL_OR);
					setState(555);
					logicalANDExpression(0);
					}
					} 
				}
				setState(560);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,50,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CoalesceExpressionContext extends ParserRuleContext {
		public List<BitwiseORExpressionContext> bitwiseORExpression() {
			return getRuleContexts(BitwiseORExpressionContext.class);
		}
		public BitwiseORExpressionContext bitwiseORExpression(int i) {
			return getRuleContext(BitwiseORExpressionContext.class,i);
		}
		public List<TerminalNode> NULLISH() { return getTokens(JSParser.NULLISH); }
		public TerminalNode NULLISH(int i) {
			return getToken(JSParser.NULLISH, i);
		}
		public CoalesceExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_coalesceExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterCoalesceExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitCoalesceExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitCoalesceExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CoalesceExpressionContext coalesceExpression() throws RecognitionException {
		CoalesceExpressionContext _localctx = new CoalesceExpressionContext(_ctx, getState());
		enterRule(_localctx, 66, RULE_coalesceExpression);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(561);
			bitwiseORExpression(0);
			setState(564); 
			_errHandler.sync(this);
			_alt = 1;
			do {
				switch (_alt) {
				case 1:
					{
					{
					setState(562);
					match(NULLISH);
					setState(563);
					bitwiseORExpression(0);
					}
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(566); 
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,51,_ctx);
			} while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER );
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ShortCircuitExpressionContext extends ParserRuleContext {
		public CoalesceExpressionContext coalesceExpression() {
			return getRuleContext(CoalesceExpressionContext.class,0);
		}
		public LogicalORExpressionContext logicalORExpression() {
			return getRuleContext(LogicalORExpressionContext.class,0);
		}
		public ShortCircuitExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_shortCircuitExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterShortCircuitExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitShortCircuitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitShortCircuitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ShortCircuitExpressionContext shortCircuitExpression() throws RecognitionException {
		ShortCircuitExpressionContext _localctx = new ShortCircuitExpressionContext(_ctx, getState());
		enterRule(_localctx, 68, RULE_shortCircuitExpression);
		try {
			setState(570);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,52,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(568);
				coalesceExpression();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(569);
				logicalORExpression(0);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LeftHandSideExpressionContext extends ParserRuleContext {
		public MemberExpressionContext memberExpression() {
			return getRuleContext(MemberExpressionContext.class,0);
		}
		public LeftHandSideExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_leftHandSideExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLeftHandSideExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLeftHandSideExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLeftHandSideExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LeftHandSideExpressionContext leftHandSideExpression() throws RecognitionException {
		LeftHandSideExpressionContext _localctx = new LeftHandSideExpressionContext(_ctx, getState());
		enterRule(_localctx, 70, RULE_leftHandSideExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(572);
			memberExpression(0);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentTargetContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public AssignmentTargetContext assignmentTarget() {
			return getRuleContext(AssignmentTargetContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public MemberExpressionContext memberExpression() {
			return getRuleContext(MemberExpressionContext.class,0);
		}
		public TerminalNode DOT() { return getToken(JSParser.DOT, 0); }
		public TerminalNode OPEN_BRACKET() { return getToken(JSParser.OPEN_BRACKET, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_BRACKET() { return getToken(JSParser.CLOSE_BRACKET, 0); }
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(JSParser.PRIVATE_IDENTIFIER, 0); }
		public AssignmentTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentTarget; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAssignmentTarget(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAssignmentTarget(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAssignmentTarget(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentTargetContext assignmentTarget() throws RecognitionException {
		AssignmentTargetContext _localctx = new AssignmentTargetContext(_ctx, getState());
		enterRule(_localctx, 72, RULE_assignmentTarget);
		try {
			setState(593);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,55,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(574);
				identifier();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(575);
				match(OPEN_PAREN);
				setState(576);
				assignmentTarget();
				setState(577);
				match(CLOSE_PAREN);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(579);
				memberExpression(0);
				setState(589);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case DOT:
					{
					setState(580);
					match(DOT);
					setState(583);
					_errHandler.sync(this);
					switch (_input.LA(1)) {
					case VAR:
					case LET:
					case CONST:
					case TRUE:
					case FALSE:
					case IF:
					case ELSE:
					case FOR:
					case WHILE:
					case DO:
					case BREAK:
					case CONTINUE:
					case RETURN:
					case SWITCH:
					case CASE:
					case DEFAULT:
					case FUNCTION:
					case ASYNC:
					case AWAIT:
					case YIELD:
					case CLASS:
					case EXTENDS:
					case SUPER:
					case THIS:
					case NEW:
					case DELETE:
					case STATIC:
					case TRY:
					case CATCH:
					case FINALLY:
					case THROW:
					case IMPORT:
					case EXPORT:
					case FROM:
					case AS:
					case OF:
					case WITH:
					case TYPEOF:
					case INSTANCEOF:
					case VOID:
					case IN:
					case DEBUGGER:
					case NULL_LITERAL:
					case ENUM:
					case IMPLEMENTS:
					case INTERFACE:
					case PACKAGE:
					case PRIVATE:
					case PROTECTED:
					case PUBLIC:
					case IDENTIFIER:
						{
						setState(581);
						propertyName();
						}
						break;
					case PRIVATE_IDENTIFIER:
						{
						setState(582);
						match(PRIVATE_IDENTIFIER);
						}
						break;
					default:
						throw new NoViableAltException(this);
					}
					}
					break;
				case OPEN_BRACKET:
					{
					setState(585);
					match(OPEN_BRACKET);
					setState(586);
					expression();
					setState(587);
					match(CLOSE_BRACKET);
					}
					break;
				default:
					throw new NoViableAltException(this);
				}

				          for (MemberExpressionContext base = _localctx.memberExpression(); base != null; base = base.memberExpression()) {
				              if (base.OPTIONAL_CHAIN() != null) {
				                  notifyErrorListeners(base.start, "Invalid optional chain assignment", null);
				                  break;
				              }
				          }
				      
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class UpdateTargetContext extends ParserRuleContext {
		public AssignmentTargetContext assignmentTarget() {
			return getRuleContext(AssignmentTargetContext.class,0);
		}
		public UpdateTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_updateTarget; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterUpdateTarget(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitUpdateTarget(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitUpdateTarget(this);
			else return visitor.visitChildren(this);
		}
	}

	public final UpdateTargetContext updateTarget() throws RecognitionException {
		UpdateTargetContext _localctx = new UpdateTargetContext(_ctx, getState());
		enterRule(_localctx, 74, RULE_updateTarget);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(595);
			assignmentTarget();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ConditionalExpressionContext extends ParserRuleContext {
		public ShortCircuitExpressionContext shortCircuitExpression() {
			return getRuleContext(ShortCircuitExpressionContext.class,0);
		}
		public TerminalNode QUESTION() { return getToken(JSParser.QUESTION, 0); }
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public ConditionalExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_conditionalExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterConditionalExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitConditionalExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitConditionalExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ConditionalExpressionContext conditionalExpression() throws RecognitionException {
		ConditionalExpressionContext _localctx = new ConditionalExpressionContext(_ctx, getState());
		enterRule(_localctx, 76, RULE_conditionalExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(597);
			shortCircuitExpression();
			setState(603);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,56,_ctx) ) {
			case 1:
				{
				setState(598);
				match(QUESTION);
				setState(599);
				assignmentExpression();
				setState(600);
				match(COLON);
				setState(601);
				assignmentExpression();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentExpressionContext extends ParserRuleContext {
		public ArrowFunctionContext arrowFunction() {
			return getRuleContext(ArrowFunctionContext.class,0);
		}
		public AssignmentTargetContext assignmentTarget() {
			return getRuleContext(AssignmentTargetContext.class,0);
		}
		public AssignmentOperatorContext assignmentOperator() {
			return getRuleContext(AssignmentOperatorContext.class,0);
		}
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ConditionalExpressionContext conditionalExpression() {
			return getRuleContext(ConditionalExpressionContext.class,0);
		}
		public YieldExpressionContext yieldExpression() {
			return getRuleContext(YieldExpressionContext.class,0);
		}
		public AssignmentExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAssignmentExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAssignmentExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAssignmentExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentExpressionContext assignmentExpression() throws RecognitionException {
		AssignmentExpressionContext _localctx = new AssignmentExpressionContext(_ctx, getState());
		enterRule(_localctx, 78, RULE_assignmentExpression);
		try {
			setState(616);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,57,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(605);
				arrowFunction();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(606);
				assignmentTarget();
				setState(607);
				assignmentOperator();
				setState(608);
				assignmentExpression();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(610);
				bindingPattern();
				setState(611);
				match(ASSIGN);
				setState(612);
				assignmentExpression();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(614);
				conditionalExpression();
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(615);
				yieldExpression();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AssignmentOperatorContext extends ParserRuleContext {
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public TerminalNode PLUS_ASSIGN() { return getToken(JSParser.PLUS_ASSIGN, 0); }
		public TerminalNode MINUS_ASSIGN() { return getToken(JSParser.MINUS_ASSIGN, 0); }
		public TerminalNode MUL_ASSIGN() { return getToken(JSParser.MUL_ASSIGN, 0); }
		public TerminalNode DIV_ASSIGN() { return getToken(JSParser.DIV_ASSIGN, 0); }
		public TerminalNode MOD_ASSIGN() { return getToken(JSParser.MOD_ASSIGN, 0); }
		public TerminalNode AND_BIT_ASSIGN() { return getToken(JSParser.AND_BIT_ASSIGN, 0); }
		public TerminalNode OR_BIT_ASSIGN() { return getToken(JSParser.OR_BIT_ASSIGN, 0); }
		public TerminalNode XOR_ASSIGN() { return getToken(JSParser.XOR_ASSIGN, 0); }
		public TerminalNode LEFT_SHIFT_ASSIGN() { return getToken(JSParser.LEFT_SHIFT_ASSIGN, 0); }
		public TerminalNode RIGHT_SHIFT_ASSIGN() { return getToken(JSParser.RIGHT_SHIFT_ASSIGN, 0); }
		public TerminalNode URSHIFT_ASSIGN() { return getToken(JSParser.URSHIFT_ASSIGN, 0); }
		public TerminalNode POW_ASSIGN() { return getToken(JSParser.POW_ASSIGN, 0); }
		public TerminalNode NULLISH_ASSIGN() { return getToken(JSParser.NULLISH_ASSIGN, 0); }
		public TerminalNode AND_ASSIGN() { return getToken(JSParser.AND_ASSIGN, 0); }
		public TerminalNode OR_ASSIGN() { return getToken(JSParser.OR_ASSIGN, 0); }
		public AssignmentOperatorContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_assignmentOperator; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAssignmentOperator(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAssignmentOperator(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAssignmentOperator(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AssignmentOperatorContext assignmentOperator() throws RecognitionException {
		AssignmentOperatorContext _localctx = new AssignmentOperatorContext(_ctx, getState());
		enterRule(_localctx, 80, RULE_assignmentOperator);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(618);
			_la = _input.LA(1);
			if ( !(((((_la - 67)) & ~0x3f) == 0 && ((1L << (_la - 67)) & 2147744895L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AwaitExpressionContext extends ParserRuleContext {
		public Token AWAIT;
		public TerminalNode AWAIT() { return getToken(JSParser.AWAIT, 0); }
		public UnaryExpressionContext unaryExpression() {
			return getRuleContext(UnaryExpressionContext.class,0);
		}
		public AwaitExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_awaitExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAwaitExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAwaitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAwaitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AwaitExpressionContext awaitExpression() throws RecognitionException {
		AwaitExpressionContext _localctx = new AwaitExpressionContext(_ctx, getState());
		enterRule(_localctx, 82, RULE_awaitExpression);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(620);
			((AwaitExpressionContext)_localctx).AWAIT = match(AWAIT);
			checkFunction(((AwaitExpressionContext)_localctx).AWAIT);
			setState(622);
			unaryExpression();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class YieldExpressionContext extends ParserRuleContext {
		public Token YIELD;
		public TerminalNode YIELD() { return getToken(JSParser.YIELD, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public YieldExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_yieldExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterYieldExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitYieldExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitYieldExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final YieldExpressionContext yieldExpression() throws RecognitionException {
		YieldExpressionContext _localctx = new YieldExpressionContext(_ctx, getState());
		enterRule(_localctx, 84, RULE_yieldExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(624);
			((YieldExpressionContext)_localctx).YIELD = match(YIELD);
			checkFunction(((YieldExpressionContext)_localctx).YIELD);
			setState(631);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,59,_ctx) ) {
			case 1:
				{
				setState(626);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				setState(628);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MUL) {
					{
					setState(627);
					match(MUL);
					}
				}

				setState(630);
				assignmentExpression();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionContext extends ParserRuleContext {
		public List<AssignmentExpressionContext> assignmentExpression() {
			return getRuleContexts(AssignmentExpressionContext.class);
		}
		public AssignmentExpressionContext assignmentExpression(int i) {
			return getRuleContext(AssignmentExpressionContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionContext expression() throws RecognitionException {
		ExpressionContext _localctx = new ExpressionContext(_ctx, getState());
		enterRule(_localctx, 86, RULE_expression);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(633);
			assignmentExpression();
			setState(638);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,60,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(634);
					match(COMMA);
					setState(635);
					assignmentExpression();
					}
					} 
				}
				setState(640);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,60,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementContext extends ParserRuleContext {
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
	 
		public StatementContext() { }
		public void copyFrom(StatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ThrowStatementNodeContext extends StatementContext {
		public TerminalNode THROW() { return getToken(JSParser.THROW, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public ThrowStatementNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterThrowStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitThrowStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitThrowStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LabeledStatementPassNodeContext extends StatementContext {
		public LabelledStatementContext labelledStatement() {
			return getRuleContext(LabelledStatementContext.class,0);
		}
		public LabeledStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLabeledStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLabeledStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLabeledStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationPassNodeContext extends StatementContext {
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public FunctionDeclarationPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFunctionDeclarationPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFunctionDeclarationPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFunctionDeclarationPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementPassNodeContext extends StatementContext {
		public ReturnStatementContext returnStatement() {
			return getRuleContext(ReturnStatementContext.class,0);
		}
		public ReturnStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterReturnStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitReturnStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitReturnStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DebuggerStatementNodeContext extends StatementContext {
		public TerminalNode DEBUGGER() { return getToken(JSParser.DEBUGGER, 0); }
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public DebuggerStatementNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDebuggerStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDebuggerStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDebuggerStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TryStatementPassNodeContext extends StatementContext {
		public TryStatementContext tryStatement() {
			return getRuleContext(TryStatementContext.class,0);
		}
		public TryStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTryStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTryStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTryStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationPassNodeContext extends StatementContext {
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public ClassDeclarationPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassDeclarationPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassDeclarationPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassDeclarationPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStatementPassNodeContext extends StatementContext {
		public DoWhileStatementContext doWhileStatement() {
			return getRuleContext(DoWhileStatementContext.class,0);
		}
		public DoWhileStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDoWhileStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDoWhileStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDoWhileStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementPassNodeContext extends StatementContext {
		public ForStatementContext forStatement() {
			return getRuleContext(ForStatementContext.class,0);
		}
		public ForStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementPassNodeContext extends StatementContext {
		public IfStatementContext ifStatement() {
			return getRuleContext(IfStatementContext.class,0);
		}
		public IfStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterIfStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitIfStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitIfStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStatementPassNodeContext extends StatementContext {
		public EmptyStatementContext emptyStatement() {
			return getRuleContext(EmptyStatementContext.class,0);
		}
		public EmptyStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterEmptyStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitEmptyStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitEmptyStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockPassNodeContext extends StatementContext {
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public BlockPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBlockPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBlockPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBlockPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStatementPassNodeContext extends StatementContext {
		public ContinueStatementContext continueStatement() {
			return getRuleContext(ContinueStatementContext.class,0);
		}
		public ContinueStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterContinueStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitContinueStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitContinueStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachStatementPassNodeContext extends StatementContext {
		public ForEachStatementContext forEachStatement() {
			return getRuleContext(ForEachStatementContext.class,0);
		}
		public ForEachStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForEachStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForEachStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForEachStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementPassNodeContext extends StatementContext {
		public WhileStatementContext whileStatement() {
			return getRuleContext(WhileStatementContext.class,0);
		}
		public WhileStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterWhileStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitWhileStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitWhileStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementPassNodeContext extends StatementContext {
		public SwitchStatementContext switchStatement() {
			return getRuleContext(SwitchStatementContext.class,0);
		}
		public SwitchStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterSwitchStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitSwitchStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitSwitchStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BreakStatementPassNodeContext extends StatementContext {
		public BreakStatementContext breakStatement() {
			return getRuleContext(BreakStatementContext.class,0);
		}
		public BreakStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBreakStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBreakStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBreakStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementPassNodeContext extends StatementContext {
		public ExpressionStatementContext expressionStatement() {
			return getRuleContext(ExpressionStatementContext.class,0);
		}
		public ExpressionStatementPassNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExpressionStatementPassNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExpressionStatementPassNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExpressionStatementPassNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class VariableStatementNodeContext extends StatementContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public VariableStatementNodeContext(StatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterVariableStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitVariableStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitVariableStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 88, RULE_statement);
		try {
			setState(669);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,61,_ctx) ) {
			case 1:
				_localctx = new BlockPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(641);
				block();
				}
				break;
			case 2:
				_localctx = new VariableStatementNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				if (_input.LA(1) != VAR) checkDeclaration();
				setState(643);
				variableDeclaration();
				setState(644);
				statementEnd();
				}
				break;
			case 3:
				_localctx = new ClassDeclarationPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				checkDeclaration();
				setState(647);
				classDeclaration();
				}
				break;
			case 4:
				_localctx = new LabeledStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 4);
				{
				setState(648);
				labelledStatement();
				}
				break;
			case 5:
				_localctx = new ThrowStatementNodeContext(_localctx);
				enterOuterAlt(_localctx, 5);
				{
				setState(649);
				match(THROW);
				setState(650);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				setState(651);
				expression();
				setState(652);
				statementEnd();
				}
				break;
			case 6:
				_localctx = new DebuggerStatementNodeContext(_localctx);
				enterOuterAlt(_localctx, 6);
				{
				setState(654);
				match(DEBUGGER);
				setState(655);
				statementEnd();
				}
				break;
			case 7:
				_localctx = new ForEachStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 7);
				{
				setState(656);
				forEachStatement();
				}
				break;
			case 8:
				_localctx = new FunctionDeclarationPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 8);
				{
				setState(657);
				functionDeclaration();
				}
				break;
			case 9:
				_localctx = new IfStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 9);
				{
				setState(658);
				ifStatement();
				}
				break;
			case 10:
				_localctx = new SwitchStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 10);
				{
				setState(659);
				switchStatement();
				}
				break;
			case 11:
				_localctx = new TryStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 11);
				{
				setState(660);
				tryStatement();
				}
				break;
			case 12:
				_localctx = new ForStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 12);
				{
				setState(661);
				forStatement();
				}
				break;
			case 13:
				_localctx = new WhileStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 13);
				{
				setState(662);
				whileStatement();
				}
				break;
			case 14:
				_localctx = new DoWhileStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 14);
				{
				setState(663);
				doWhileStatement();
				}
				break;
			case 15:
				_localctx = new ReturnStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 15);
				{
				setState(664);
				returnStatement();
				}
				break;
			case 16:
				_localctx = new BreakStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 16);
				{
				setState(665);
				breakStatement();
				}
				break;
			case 17:
				_localctx = new ContinueStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 17);
				{
				setState(666);
				continueStatement();
				}
				break;
			case 18:
				_localctx = new EmptyStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 18);
				{
				setState(667);
				emptyStatement();
				}
				break;
			case 19:
				_localctx = new ExpressionStatementPassNodeContext(_localctx);
				enterOuterAlt(_localctx, 19);
				{
				setState(668);
				expressionStatement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
	 
		public BlockContext() { }
		public void copyFrom(BlockContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BlockStatementNodeContext extends BlockContext {
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockStatementNodeContext(BlockContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBlockStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBlockStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBlockStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 90, RULE_block);
		try {
			int _alt;
			_localctx = new BlockStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(671);
			match(OPEN_BRACE);
			setState(675);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,62,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(672);
					statement();
					}
					} 
				}
				setState(677);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,62,_ctx);
			}
			setState(678);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StatementEndContext extends ParserRuleContext {
		public StatementEndContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statementEnd; }
	 
		public StatementEndContext() { }
		public void copyFrom(StatementEndContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class AutomaticEndNodeContext extends StatementEndContext {
		public AutomaticEndNodeContext(StatementEndContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterAutomaticEndNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitAutomaticEndNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitAutomaticEndNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SemicolonEndNodeContext extends StatementEndContext {
		public TerminalNode SEMICOLON() { return getToken(JSParser.SEMICOLON, 0); }
		public SemicolonEndNodeContext(StatementEndContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterSemicolonEndNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitSemicolonEndNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitSemicolonEndNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementEndContext statementEnd() throws RecognitionException {
		StatementEndContext _localctx = new StatementEndContext(_ctx, getState());
		enterRule(_localctx, 92, RULE_statementEnd);
		try {
			setState(682);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,63,_ctx) ) {
			case 1:
				_localctx = new SemicolonEndNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(680);
				match(SEMICOLON);
				}
				break;
			case 2:
				_localctx = new AutomaticEndNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(681);
				if (!(_input.LA(1) == EOF || _input.LA(1) == CLOSE_BRACE || lineBreak())) throw new FailedPredicateException(this, "_input.LA(1) == EOF || _input.LA(1) == CLOSE_BRACE || lineBreak()");
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStatementContext extends ParserRuleContext {
		public EmptyStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_emptyStatement; }
	 
		public EmptyStatementContext() { }
		public void copyFrom(EmptyStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class EmptyStatementNodeContext extends EmptyStatementContext {
		public TerminalNode SEMICOLON() { return getToken(JSParser.SEMICOLON, 0); }
		public EmptyStatementNodeContext(EmptyStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterEmptyStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitEmptyStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitEmptyStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final EmptyStatementContext emptyStatement() throws RecognitionException {
		EmptyStatementContext _localctx = new EmptyStatementContext(_ctx, getState());
		enterRule(_localctx, 94, RULE_emptyStatement);
		try {
			_localctx = new EmptyStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(684);
			match(SEMICOLON);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementContext extends ParserRuleContext {
		public ExpressionStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expressionStatement; }
	 
		public ExpressionStatementContext() { }
		public void copyFrom(ExpressionStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ExpressionStatementNodeContext extends ExpressionStatementContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public ExpressionStatementNodeContext(ExpressionStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExpressionStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExpressionStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExpressionStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpressionStatementContext expressionStatement() throws RecognitionException {
		ExpressionStatementContext _localctx = new ExpressionStatementContext(_ctx, getState());
		enterRule(_localctx, 96, RULE_expressionStatement);
		try {
			_localctx = new ExpressionStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(686);
			if (!(_input.LA(1) != OPEN_BRACE
			       && _input.LA(1) != FUNCTION
			       && _input.LA(1) != CLASS
			       && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION))) throw new FailedPredicateException(this, "_input.LA(1) != OPEN_BRACE\r\n       && _input.LA(1) != FUNCTION\r\n       && _input.LA(1) != CLASS\r\n       && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION)");
			setState(687);
			expression();
			setState(688);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementContext extends ParserRuleContext {
		public IfStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStatement; }
	 
		public IfStatementContext() { }
		public void copyFrom(IfStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class IfStatementNodeContext extends IfStatementContext {
		public TerminalNode IF() { return getToken(JSParser.IF, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(JSParser.ELSE, 0); }
		public IfStatementNodeContext(IfStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterIfStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitIfStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitIfStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStatementContext ifStatement() throws RecognitionException {
		IfStatementContext _localctx = new IfStatementContext(_ctx, getState());
		enterRule(_localctx, 98, RULE_ifStatement);
		try {
			_localctx = new IfStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(690);
			match(IF);
			setState(691);
			match(OPEN_PAREN);
			setState(692);
			expression();
			setState(693);
			match(CLOSE_PAREN);
			setState(694);
			statement();
			setState(697);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,64,_ctx) ) {
			case 1:
				{
				setState(695);
				match(ELSE);
				setState(696);
				statement();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementContext extends ParserRuleContext {
		public SwitchStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_switchStatement; }
	 
		public SwitchStatementContext() { }
		public void copyFrom(SwitchStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchStatementNodeContext extends SwitchStatementContext {
		public TerminalNode SWITCH() { return getToken(JSParser.SWITCH, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<CaseClauseContext> caseClause() {
			return getRuleContexts(CaseClauseContext.class);
		}
		public CaseClauseContext caseClause(int i) {
			return getRuleContext(CaseClauseContext.class,i);
		}
		public DefaultClauseContext defaultClause() {
			return getRuleContext(DefaultClauseContext.class,0);
		}
		public SwitchStatementNodeContext(SwitchStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterSwitchStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitSwitchStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitSwitchStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SwitchStatementContext switchStatement() throws RecognitionException {
		SwitchStatementContext _localctx = new SwitchStatementContext(_ctx, getState());
		enterRule(_localctx, 100, RULE_switchStatement);
		int _la;
		try {
			_localctx = new SwitchStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(699);
			match(SWITCH);
			setState(700);
			match(OPEN_PAREN);
			setState(701);
			expression();
			setState(702);
			match(CLOSE_PAREN);
			setState(703);
			match(OPEN_BRACE);
			setState(707);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==CASE) {
				{
				{
				setState(704);
				caseClause();
				}
				}
				setState(709);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(717);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==DEFAULT) {
				{
				setState(710);
				defaultClause();
				setState(714);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==CASE) {
					{
					{
					setState(711);
					caseClause();
					}
					}
					setState(716);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(719);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CaseClauseContext extends ParserRuleContext {
		public CaseClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_caseClause; }
	 
		public CaseClauseContext() { }
		public void copyFrom(CaseClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class SwitchCaseNodeContext extends CaseClauseContext {
		public TerminalNode CASE() { return getToken(JSParser.CASE, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public SwitchCaseNodeContext(CaseClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterSwitchCaseNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitSwitchCaseNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitSwitchCaseNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CaseClauseContext caseClause() throws RecognitionException {
		CaseClauseContext _localctx = new CaseClauseContext(_ctx, getState());
		enterRule(_localctx, 102, RULE_caseClause);
		try {
			int _alt;
			_localctx = new SwitchCaseNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(721);
			match(CASE);
			setState(722);
			expression();
			setState(723);
			match(COLON);
			setState(727);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,68,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(724);
					statement();
					}
					} 
				}
				setState(729);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,68,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DefaultClauseContext extends ParserRuleContext {
		public DefaultClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_defaultClause; }
	 
		public DefaultClauseContext() { }
		public void copyFrom(DefaultClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DefaultCaseNodeContext extends DefaultClauseContext {
		public TerminalNode DEFAULT() { return getToken(JSParser.DEFAULT, 0); }
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public DefaultCaseNodeContext(DefaultClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDefaultCaseNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDefaultCaseNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDefaultCaseNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DefaultClauseContext defaultClause() throws RecognitionException {
		DefaultClauseContext _localctx = new DefaultClauseContext(_ctx, getState());
		enterRule(_localctx, 104, RULE_defaultClause);
		try {
			int _alt;
			_localctx = new DefaultCaseNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(730);
			match(DEFAULT);
			setState(731);
			match(COLON);
			setState(735);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(732);
					statement();
					}
					} 
				}
				setState(737);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,69,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TryStatementContext extends ParserRuleContext {
		public TryStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_tryStatement; }
	 
		public TryStatementContext() { }
		public void copyFrom(TryStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class TryStatementNodeContext extends TryStatementContext {
		public TerminalNode TRY() { return getToken(JSParser.TRY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public CatchClauseContext catchClause() {
			return getRuleContext(CatchClauseContext.class,0);
		}
		public FinallyClauseContext finallyClause() {
			return getRuleContext(FinallyClauseContext.class,0);
		}
		public TryStatementNodeContext(TryStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterTryStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitTryStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitTryStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TryStatementContext tryStatement() throws RecognitionException {
		TryStatementContext _localctx = new TryStatementContext(_ctx, getState());
		enterRule(_localctx, 106, RULE_tryStatement);
		try {
			_localctx = new TryStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(738);
			match(TRY);
			setState(739);
			block();
			setState(745);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case CATCH:
				{
				setState(740);
				catchClause();
				setState(742);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,70,_ctx) ) {
				case 1:
					{
					setState(741);
					finallyClause();
					}
					break;
				}
				}
				break;
			case FINALLY:
				{
				setState(744);
				finallyClause();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseContext extends ParserRuleContext {
		public CatchClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_catchClause; }
	 
		public CatchClauseContext() { }
		public void copyFrom(CatchClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class CatchClauseNodeContext extends CatchClauseContext {
		public TerminalNode CATCH() { return getToken(JSParser.CATCH, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public CatchClauseNodeContext(CatchClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterCatchClauseNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitCatchClauseNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitCatchClauseNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final CatchClauseContext catchClause() throws RecognitionException {
		CatchClauseContext _localctx = new CatchClauseContext(_ctx, getState());
		enterRule(_localctx, 108, RULE_catchClause);
		int _la;
		try {
			_localctx = new CatchClauseNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(747);
			match(CATCH);
			setState(752);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OPEN_PAREN) {
				{
				setState(748);
				match(OPEN_PAREN);
				setState(749);
				bindingTarget();
				setState(750);
				match(CLOSE_PAREN);
				}
			}

			setState(754);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseContext extends ParserRuleContext {
		public FinallyClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_finallyClause; }
	 
		public FinallyClauseContext() { }
		public void copyFrom(FinallyClauseContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class FinallyClauseNodeContext extends FinallyClauseContext {
		public TerminalNode FINALLY() { return getToken(JSParser.FINALLY, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FinallyClauseNodeContext(FinallyClauseContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFinallyClauseNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFinallyClauseNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFinallyClauseNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FinallyClauseContext finallyClause() throws RecognitionException {
		FinallyClauseContext _localctx = new FinallyClauseContext(_ctx, getState());
		enterRule(_localctx, 110, RULE_finallyClause);
		try {
			_localctx = new FinallyClauseNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(756);
			match(FINALLY);
			setState(757);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementContext extends ParserRuleContext {
		public ForStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStatement; }
	 
		public ForStatementContext() { }
		public void copyFrom(ForStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForStatementNodeContext extends ForStatementContext {
		public ExpressionContext test;
		public ExpressionContext update;
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public List<TerminalNode> SEMICOLON() { return getTokens(JSParser.SEMICOLON); }
		public TerminalNode SEMICOLON(int i) {
			return getToken(JSParser.SEMICOLON, i);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForInitContext forInit() {
			return getRuleContext(ForInitContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public ForStatementNodeContext(ForStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForStatementContext forStatement() throws RecognitionException {
		ForStatementContext _localctx = new ForStatementContext(_ctx, getState());
		enterRule(_localctx, 112, RULE_forStatement);
		int _la;
		try {
			_localctx = new ForStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(759);
			match(FOR);
			setState(760);
			match(OPEN_PAREN);
			setState(762);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4602720000375521528L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 311980239829860353L) != 0)) {
				{
				setState(761);
				forInit();
				}
			}

			setState(764);
			match(SEMICOLON);
			setState(766);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4602720000375521472L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 311980239829860353L) != 0)) {
				{
				setState(765);
				((ForStatementNodeContext)_localctx).test = expression();
				}
			}

			setState(768);
			match(SEMICOLON);
			setState(770);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 4602720000375521472L) != 0) || ((((_la - 64)) & ~0x3f) == 0 && ((1L << (_la - 64)) & 311980239829860353L) != 0)) {
				{
				setState(769);
				((ForStatementNodeContext)_localctx).update = expression();
				}
			}

			setState(772);
			match(CLOSE_PAREN);
			setState(773);
			statement();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForInitContext extends ParserRuleContext {
		public ForInitContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forInit; }
	 
		public ForInitContext() { }
		public void copyFrom(ForInitContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInitDeclarationNodeContext extends ForInitContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public ForInitDeclarationNodeContext(ForInitContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForInitDeclarationNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForInitDeclarationNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForInitDeclarationNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForInitExpressionNodeContext extends ForInitContext {
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForInitExpressionNodeContext(ForInitContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForInitExpressionNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForInitExpressionNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForInitExpressionNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForInitContext forInit() throws RecognitionException {
		ForInitContext _localctx = new ForInitContext(_ctx, getState());
		enterRule(_localctx, 114, RULE_forInit);
		try {
			setState(777);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
			case CONST:
				_localctx = new ForInitDeclarationNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(775);
				variableDeclaration();
				}
				break;
			case TRUE:
			case FALSE:
			case FUNCTION:
			case ASYNC:
			case AWAIT:
			case YIELD:
			case CLASS:
			case SUPER:
			case THIS:
			case NEW:
			case DELETE:
			case STATIC:
			case IMPORT:
			case FROM:
			case AS:
			case OF:
			case TYPEOF:
			case VOID:
			case NULL_LITERAL:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case DOUBLE_STRING:
			case SINGLE_STRING:
			case TEMPLATE_LITERAL:
			case REGEX_LITERAL:
			case INCREMENT:
			case DECREMENT:
			case PLUS:
			case MINUS:
			case BIT_NOT:
			case LOGICAL_NOT:
			case OPEN_PAREN:
			case OPEN_BRACE:
			case OPEN_BRACKET:
			case IDENTIFIER:
				_localctx = new ForInitExpressionNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(776);
				expression();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementContext extends ParserRuleContext {
		public WhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStatement; }
	 
		public WhileStatementContext() { }
		public void copyFrom(WhileStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class WhileStatementNodeContext extends WhileStatementContext {
		public TerminalNode WHILE() { return getToken(JSParser.WHILE, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public WhileStatementNodeContext(WhileStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterWhileStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitWhileStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitWhileStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileStatementContext whileStatement() throws RecognitionException {
		WhileStatementContext _localctx = new WhileStatementContext(_ctx, getState());
		enterRule(_localctx, 116, RULE_whileStatement);
		try {
			_localctx = new WhileStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(779);
			match(WHILE);
			setState(780);
			match(OPEN_PAREN);
			setState(781);
			expression();
			setState(782);
			match(CLOSE_PAREN);
			setState(783);
			statement();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStatementContext extends ParserRuleContext {
		public DoWhileStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_doWhileStatement; }
	 
		public DoWhileStatementContext() { }
		public void copyFrom(DoWhileStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class DoWhileStatementNodeContext extends DoWhileStatementContext {
		public TerminalNode DO() { return getToken(JSParser.DO, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode WHILE() { return getToken(JSParser.WHILE, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public DoWhileStatementNodeContext(DoWhileStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterDoWhileStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitDoWhileStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitDoWhileStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DoWhileStatementContext doWhileStatement() throws RecognitionException {
		DoWhileStatementContext _localctx = new DoWhileStatementContext(_ctx, getState());
		enterRule(_localctx, 118, RULE_doWhileStatement);
		try {
			_localctx = new DoWhileStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(785);
			match(DO);
			setState(786);
			statement();
			setState(787);
			match(WHILE);
			setState(788);
			match(OPEN_PAREN);
			setState(789);
			expression();
			setState(790);
			match(CLOSE_PAREN);
			setState(791);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementContext extends ParserRuleContext {
		public ReturnStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_returnStatement; }
	 
		public ReturnStatementContext() { }
		public void copyFrom(ReturnStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ReturnStatementNodeContext extends ReturnStatementContext {
		public Token RETURN;
		public TerminalNode RETURN() { return getToken(JSParser.RETURN, 0); }
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ReturnStatementNodeContext(ReturnStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterReturnStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitReturnStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitReturnStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ReturnStatementContext returnStatement() throws RecognitionException {
		ReturnStatementContext _localctx = new ReturnStatementContext(_ctx, getState());
		enterRule(_localctx, 120, RULE_returnStatement);
		try {
			_localctx = new ReturnStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(793);
			((ReturnStatementNodeContext)_localctx).RETURN = match(RETURN);
			checkFunction(((ReturnStatementNodeContext)_localctx).RETURN);
			setState(797);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,77,_ctx) ) {
			case 1:
				{
				setState(795);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				setState(796);
				expression();
				}
				break;
			}
			setState(799);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BreakStatementContext extends ParserRuleContext {
		public BreakStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_breakStatement; }
	 
		public BreakStatementContext() { }
		public void copyFrom(BreakStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class BreakStatementNodeContext extends BreakStatementContext {
		public Token BREAK;
		public IdentifierContext identifier;
		public TerminalNode BREAK() { return getToken(JSParser.BREAK, 0); }
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public BreakStatementNodeContext(BreakStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBreakStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBreakStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBreakStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BreakStatementContext breakStatement() throws RecognitionException {
		BreakStatementContext _localctx = new BreakStatementContext(_ctx, getState());
		enterRule(_localctx, 122, RULE_breakStatement);
		try {
			_localctx = new BreakStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(801);
			((BreakStatementNodeContext)_localctx).BREAK = match(BREAK);
			setState(804);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,78,_ctx) ) {
			case 1:
				{
				setState(802);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				setState(803);
				((BreakStatementNodeContext)_localctx).identifier = identifier();
				}
				break;
			}
			checkJump(((BreakStatementNodeContext)_localctx).BREAK, (((BreakStatementNodeContext)_localctx).identifier!=null?_input.getText(((BreakStatementNodeContext)_localctx).identifier.start,((BreakStatementNodeContext)_localctx).identifier.stop):null));
			setState(807);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStatementContext extends ParserRuleContext {
		public ContinueStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_continueStatement; }
	 
		public ContinueStatementContext() { }
		public void copyFrom(ContinueStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ContinueStatementNodeContext extends ContinueStatementContext {
		public Token CONTINUE;
		public IdentifierContext identifier;
		public TerminalNode CONTINUE() { return getToken(JSParser.CONTINUE, 0); }
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ContinueStatementNodeContext(ContinueStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterContinueStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitContinueStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitContinueStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ContinueStatementContext continueStatement() throws RecognitionException {
		ContinueStatementContext _localctx = new ContinueStatementContext(_ctx, getState());
		enterRule(_localctx, 124, RULE_continueStatement);
		try {
			_localctx = new ContinueStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(809);
			((ContinueStatementNodeContext)_localctx).CONTINUE = match(CONTINUE);
			setState(812);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,79,_ctx) ) {
			case 1:
				{
				setState(810);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				setState(811);
				((ContinueStatementNodeContext)_localctx).identifier = identifier();
				}
				break;
			}
			checkJump(((ContinueStatementNodeContext)_localctx).CONTINUE, (((ContinueStatementNodeContext)_localctx).identifier!=null?_input.getText(((ContinueStatementNodeContext)_localctx).identifier.start,((ContinueStatementNodeContext)_localctx).identifier.stop):null));
			setState(815);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class LabelledStatementContext extends ParserRuleContext {
		public LabelledStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_labelledStatement; }
	 
		public LabelledStatementContext() { }
		public void copyFrom(LabelledStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class LabeledStatementNodeContext extends LabelledStatementContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode COLON() { return getToken(JSParser.COLON, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public LabeledStatementNodeContext(LabelledStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterLabeledStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitLabeledStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitLabeledStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final LabelledStatementContext labelledStatement() throws RecognitionException {
		LabelledStatementContext _localctx = new LabelledStatementContext(_ctx, getState());
		enterRule(_localctx, 126, RULE_labelledStatement);
		try {
			_localctx = new LabeledStatementNodeContext(_localctx);
			enterOuterAlt(_localctx, 1);
			{
			setState(817);
			identifier();
			setState(818);
			match(COLON);
			setState(819);
			statement();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ForEachStatementContext extends ParserRuleContext {
		public ForEachStatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forEachStatement; }
	 
		public ForEachStatementContext() { }
		public void copyFrom(ForEachStatementContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachStatementNodeContext extends ForEachStatementContext {
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public IterationTargetContext iterationTarget() {
			return getRuleContext(IterationTargetContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public TerminalNode OF() { return getToken(JSParser.OF, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode IN() { return getToken(JSParser.IN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public ForEachStatementNodeContext(ForEachStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForEachStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForEachStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForEachStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForAwaitStatementNodeContext extends ForEachStatementContext {
		public Token AWAIT;
		public TerminalNode FOR() { return getToken(JSParser.FOR, 0); }
		public TerminalNode AWAIT() { return getToken(JSParser.AWAIT, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public IterationTargetContext iterationTarget() {
			return getRuleContext(IterationTargetContext.class,0);
		}
		public TerminalNode OF() { return getToken(JSParser.OF, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public StatementContext statement() {
			return getRuleContext(StatementContext.class,0);
		}
		public ForAwaitStatementNodeContext(ForEachStatementContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForAwaitStatementNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForAwaitStatementNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForAwaitStatementNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForEachStatementContext forEachStatement() throws RecognitionException {
		ForEachStatementContext _localctx = new ForEachStatementContext(_ctx, getState());
		enterRule(_localctx, 128, RULE_forEachStatement);
		try {
			setState(843);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,81,_ctx) ) {
			case 1:
				_localctx = new ForEachStatementNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(821);
				match(FOR);
				setState(822);
				match(OPEN_PAREN);
				setState(823);
				iterationTarget();
				setState(828);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case OF:
					{
					setState(824);
					match(OF);
					setState(825);
					assignmentExpression();
					}
					break;
				case IN:
					{
					setState(826);
					match(IN);
					setState(827);
					expression();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				setState(830);
				match(CLOSE_PAREN);
				setState(831);
				statement();
				}
				break;
			case 2:
				_localctx = new ForAwaitStatementNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(833);
				match(FOR);
				setState(834);
				((ForAwaitStatementNodeContext)_localctx).AWAIT = match(AWAIT);
				checkFunction(((ForAwaitStatementNodeContext)_localctx).AWAIT);
				setState(836);
				match(OPEN_PAREN);
				setState(837);
				iterationTarget();
				setState(838);
				match(OF);
				setState(839);
				assignmentExpression();
				setState(840);
				match(CLOSE_PAREN);
				setState(841);
				statement();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IterationTargetContext extends ParserRuleContext {
		public IterationTargetContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_iterationTarget; }
	 
		public IterationTargetContext() { }
		public void copyFrom(IterationTargetContext ctx) {
			super.copyFrom(ctx);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachTargetNodeContext extends IterationTargetContext {
		public AssignmentTargetContext assignmentTarget() {
			return getRuleContext(AssignmentTargetContext.class,0);
		}
		public ForEachTargetNodeContext(IterationTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForEachTargetNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForEachTargetNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForEachTargetNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachPatternNodeContext extends IterationTargetContext {
		public BindingPatternContext bindingPattern() {
			return getRuleContext(BindingPatternContext.class,0);
		}
		public ForEachPatternNodeContext(IterationTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForEachPatternNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForEachPatternNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForEachPatternNode(this);
			else return visitor.visitChildren(this);
		}
	}
	@SuppressWarnings("CheckReturnValue")
	public static class ForEachDeclarationNodeContext extends IterationTargetContext {
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public ForEachDeclarationNodeContext(IterationTargetContext ctx) { copyFrom(ctx); }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterForEachDeclarationNode(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitForEachDeclarationNode(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitForEachDeclarationNode(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IterationTargetContext iterationTarget() throws RecognitionException {
		IterationTargetContext _localctx = new IterationTargetContext(_ctx, getState());
		enterRule(_localctx, 130, RULE_iterationTarget);
		int _la;
		try {
			setState(849);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,82,_ctx) ) {
			case 1:
				_localctx = new ForEachDeclarationNodeContext(_localctx);
				enterOuterAlt(_localctx, 1);
				{
				setState(845);
				_la = _input.LA(1);
				if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 56L) != 0)) ) {
				_errHandler.recoverInline(this);
				}
				else {
					if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
					_errHandler.reportMatch(this);
					consume();
				}
				setState(846);
				bindingTarget();
				}
				break;
			case 2:
				_localctx = new ForEachTargetNodeContext(_localctx);
				enterOuterAlt(_localctx, 2);
				{
				setState(847);
				assignmentTarget();
				}
				break;
			case 3:
				_localctx = new ForEachPatternNodeContext(_localctx);
				enterOuterAlt(_localctx, 3);
				{
				setState(848);
				bindingPattern();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametersContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public List<ParameterContext> parameter() {
			return getRuleContexts(ParameterContext.class);
		}
		public ParameterContext parameter(int i) {
			return getRuleContext(ParameterContext.class,i);
		}
		public RestParameterContext restParameter() {
			return getRuleContext(RestParameterContext.class,0);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameters; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterParameters(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitParameters(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitParameters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametersContext parameters() throws RecognitionException {
		ParametersContext _localctx = new ParametersContext(_ctx, getState());
		enterRule(_localctx, 132, RULE_parameters);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(851);
			match(OPEN_PAREN);
			setState(866);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case STATIC:
			case FROM:
			case AS:
			case OF:
			case OPEN_BRACE:
			case OPEN_BRACKET:
			case IDENTIFIER:
				{
				setState(852);
				parameter();
				setState(857);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,83,_ctx);
				while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
					if ( _alt==1 ) {
						{
						{
						setState(853);
						match(COMMA);
						setState(854);
						parameter();
						}
						} 
					}
					setState(859);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,83,_ctx);
				}
				setState(863);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,84,_ctx) ) {
				case 1:
					{
					setState(860);
					match(COMMA);
					setState(861);
					restParameter();
					}
					break;
				case 2:
					{
					setState(862);
					match(COMMA);
					}
					break;
				}
				}
				break;
			case ELLIPSIS:
				{
				setState(865);
				restParameter();
				}
				break;
			case CLOSE_PAREN:
				break;
			default:
				break;
			}
			setState(868);
			match(CLOSE_PAREN);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParameterContext extends ParserRuleContext {
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public ParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParameterContext parameter() throws RecognitionException {
		ParameterContext _localctx = new ParameterContext(_ctx, getState());
		enterRule(_localctx, 134, RULE_parameter);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(870);
			bindingTarget();
			setState(873);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(871);
				match(ASSIGN);
				setState(872);
				assignmentExpression();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class RestParameterContext extends ParserRuleContext {
		public TerminalNode ELLIPSIS() { return getToken(JSParser.ELLIPSIS, 0); }
		public BindingTargetContext bindingTarget() {
			return getRuleContext(BindingTargetContext.class,0);
		}
		public RestParameterContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_restParameter; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterRestParameter(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitRestParameter(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitRestParameter(this);
			else return visitor.visitChildren(this);
		}
	}

	public final RestParameterContext restParameter() throws RecognitionException {
		RestParameterContext _localctx = new RestParameterContext(_ctx, getState());
		enterRule(_localctx, 136, RULE_restParameter);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(875);
			match(ELLIPSIS);
			setState(876);
			bindingTarget();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public FunctionDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFunctionDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFunctionDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFunctionDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionDeclarationContext functionDeclaration() throws RecognitionException {
		FunctionDeclarationContext _localctx = new FunctionDeclarationContext(_ctx, getState());
		enterRule(_localctx, 138, RULE_functionDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(880);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(878);
				match(ASYNC);
				setState(879);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				}
			}

			setState(882);
			match(FUNCTION);
			setState(884);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MUL) {
				{
				setState(883);
				match(MUL);
				}
			}

			setState(886);
			identifier();
			setState(887);
			parameters();
			setState(888);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FunctionExpressionContext extends ParserRuleContext {
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public FunctionExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_functionExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFunctionExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFunctionExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFunctionExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FunctionExpressionContext functionExpression() throws RecognitionException {
		FunctionExpressionContext _localctx = new FunctionExpressionContext(_ctx, getState());
		enterRule(_localctx, 140, RULE_functionExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(892);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASYNC) {
				{
				setState(890);
				match(ASYNC);
				setState(891);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				}
			}

			setState(894);
			match(FUNCTION);
			setState(896);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==MUL) {
				{
				setState(895);
				match(MUL);
				}
			}

			setState(899);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 481574256640L) != 0) || _la==IDENTIFIER) {
				{
				setState(898);
				identifier();
				}
			}

			setState(901);
			parameters();
			setState(902);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ArrowFunctionContext extends ParserRuleContext {
		public TerminalNode ARROW() { return getToken(JSParser.ARROW, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public ArrowFunctionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_arrowFunction; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterArrowFunction(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitArrowFunction(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitArrowFunction(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArrowFunctionContext arrowFunction() throws RecognitionException {
		ArrowFunctionContext _localctx = new ArrowFunctionContext(_ctx, getState());
		enterRule(_localctx, 142, RULE_arrowFunction);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(906);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,92,_ctx) ) {
			case 1:
				{
				setState(904);
				match(ASYNC);
				setState(905);
				if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
				}
				break;
			}
			setState(910);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case STATIC:
			case FROM:
			case AS:
			case OF:
			case IDENTIFIER:
				{
				setState(908);
				identifier();
				}
				break;
			case OPEN_PAREN:
				{
				setState(909);
				parameters();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(912);
			if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
			setState(913);
			match(ARROW);
			setState(917);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,94,_ctx) ) {
			case 1:
				{
				setState(914);
				block();
				}
				break;
			case 2:
				{
				setState(915);
				if (!(_input.LA(1) != OPEN_BRACE)) throw new FailedPredicateException(this, "_input.LA(1) != OPEN_BRACE");
				setState(916);
				assignmentExpression();
				}
				break;
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassDeclarationContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(JSParser.CLASS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public ClassDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassDeclarationContext classDeclaration() throws RecognitionException {
		ClassDeclarationContext _localctx = new ClassDeclarationContext(_ctx, getState());
		enterRule(_localctx, 144, RULE_classDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(919);
			match(CLASS);
			setState(920);
			identifier();
			setState(921);
			classBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassExpressionContext extends ParserRuleContext {
		public TerminalNode CLASS() { return getToken(JSParser.CLASS, 0); }
		public ClassBodyContext classBody() {
			return getRuleContext(ClassBodyContext.class,0);
		}
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public ClassExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassExpressionContext classExpression() throws RecognitionException {
		ClassExpressionContext _localctx = new ClassExpressionContext(_ctx, getState());
		enterRule(_localctx, 146, RULE_classExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(923);
			match(CLASS);
			setState(925);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 481574256640L) != 0) || _la==IDENTIFIER) {
				{
				setState(924);
				identifier();
				}
			}

			setState(927);
			classBody();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassBodyContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public TerminalNode EXTENDS() { return getToken(JSParser.EXTENDS, 0); }
		public MemberExpressionContext memberExpression() {
			return getRuleContext(MemberExpressionContext.class,0);
		}
		public List<ClassElementContext> classElement() {
			return getRuleContexts(ClassElementContext.class);
		}
		public ClassElementContext classElement(int i) {
			return getRuleContext(ClassElementContext.class,i);
		}
		public ClassBodyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classBody; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassBody(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassBody(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassBody(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassBodyContext classBody() throws RecognitionException {
		ClassBodyContext _localctx = new ClassBodyContext(_ctx, getState());
		enterRule(_localctx, 148, RULE_classBody);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(931);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==EXTENDS) {
				{
				setState(929);
				match(EXTENDS);
				setState(930);
				memberExpression(0);
				}
			}

			setState(933);
			match(OPEN_BRACE);
			setState(937);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,97,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					{
					{
					setState(934);
					classElement();
					}
					} 
				}
				setState(939);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,97,_ctx);
			}
			setState(940);
			match(CLOSE_BRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ClassElementContext extends ParserRuleContext {
		public TerminalNode SEMICOLON() { return getToken(JSParser.SEMICOLON, 0); }
		public TerminalNode STATIC() { return getToken(JSParser.STATIC, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public MethodDefinitionContext methodDefinition() {
			return getRuleContext(MethodDefinitionContext.class,0);
		}
		public FieldDefinitionContext fieldDefinition() {
			return getRuleContext(FieldDefinitionContext.class,0);
		}
		public ClassElementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_classElement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterClassElement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitClassElement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitClassElement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ClassElementContext classElement() throws RecognitionException {
		ClassElementContext _localctx = new ClassElementContext(_ctx, getState());
		enterRule(_localctx, 150, RULE_classElement);
		try {
			setState(952);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,100,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(942);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(943);
				match(STATIC);
				setState(944);
				block();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(946);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,98,_ctx) ) {
				case 1:
					{
					setState(945);
					match(STATIC);
					}
					break;
				}
				setState(950);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,99,_ctx) ) {
				case 1:
					{
					setState(948);
					methodDefinition();
					}
					break;
				case 2:
					{
					setState(949);
					fieldDefinition();
					}
					break;
				}
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FieldDefinitionContext extends ParserRuleContext {
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(JSParser.PRIVATE_IDENTIFIER, 0); }
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public FieldDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fieldDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterFieldDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitFieldDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitFieldDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FieldDefinitionContext fieldDefinition() throws RecognitionException {
		FieldDefinitionContext _localctx = new FieldDefinitionContext(_ctx, getState());
		enterRule(_localctx, 152, RULE_fieldDefinition);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(956);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
			case CONST:
			case TRUE:
			case FALSE:
			case IF:
			case ELSE:
			case FOR:
			case WHILE:
			case DO:
			case BREAK:
			case CONTINUE:
			case RETURN:
			case SWITCH:
			case CASE:
			case DEFAULT:
			case FUNCTION:
			case ASYNC:
			case AWAIT:
			case YIELD:
			case CLASS:
			case EXTENDS:
			case SUPER:
			case THIS:
			case NEW:
			case DELETE:
			case STATIC:
			case TRY:
			case CATCH:
			case FINALLY:
			case THROW:
			case IMPORT:
			case EXPORT:
			case FROM:
			case AS:
			case OF:
			case WITH:
			case TYPEOF:
			case INSTANCEOF:
			case VOID:
			case IN:
			case DEBUGGER:
			case NULL_LITERAL:
			case ENUM:
			case IMPLEMENTS:
			case INTERFACE:
			case PACKAGE:
			case PRIVATE:
			case PROTECTED:
			case PUBLIC:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case DOUBLE_STRING:
			case SINGLE_STRING:
			case OPEN_BRACKET:
			case IDENTIFIER:
				{
				setState(954);
				propertyKey();
				}
				break;
			case PRIVATE_IDENTIFIER:
				{
				setState(955);
				match(PRIVATE_IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(960);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,102,_ctx) ) {
			case 1:
				{
				setState(958);
				match(ASSIGN);
				setState(959);
				assignmentExpression();
				}
				break;
			}
			setState(962);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodDefinitionContext extends ParserRuleContext {
		public MethodKeyContext methodKey() {
			return getRuleContext(MethodKeyContext.class,0);
		}
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public ParameterContext parameter() {
			return getRuleContext(ParameterContext.class,0);
		}
		public MethodDefinitionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodDefinition; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMethodDefinition(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMethodDefinition(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMethodDefinition(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodDefinitionContext methodDefinition() throws RecognitionException {
		MethodDefinitionContext _localctx = new MethodDefinitionContext(_ctx, getState());
		enterRule(_localctx, 154, RULE_methodDefinition);
		int _la;
		try {
			setState(990);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,105,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(966);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,103,_ctx) ) {
				case 1:
					{
					setState(964);
					match(ASYNC);
					setState(965);
					if (!(!lineBreak())) throw new FailedPredicateException(this, "!lineBreak()");
					}
					break;
				}
				setState(969);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==MUL) {
					{
					setState(968);
					match(MUL);
					}
				}

				setState(971);
				methodKey();
				setState(972);
				parameters();
				setState(973);
				block();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(975);
				if (!("get".equals(_input.LT(1).getText()))) throw new FailedPredicateException(this, "\"get\".equals(_input.LT(1).getText())");
				setState(976);
				match(IDENTIFIER);
				setState(977);
				methodKey();
				setState(978);
				match(OPEN_PAREN);
				setState(979);
				match(CLOSE_PAREN);
				setState(980);
				block();
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(982);
				if (!("set".equals(_input.LT(1).getText()))) throw new FailedPredicateException(this, "\"set\".equals(_input.LT(1).getText())");
				setState(983);
				match(IDENTIFIER);
				setState(984);
				methodKey();
				setState(985);
				match(OPEN_PAREN);
				setState(986);
				parameter();
				setState(987);
				match(CLOSE_PAREN);
				setState(988);
				block();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class MethodKeyContext extends ParserRuleContext {
		public PropertyKeyContext propertyKey() {
			return getRuleContext(PropertyKeyContext.class,0);
		}
		public TerminalNode PRIVATE_IDENTIFIER() { return getToken(JSParser.PRIVATE_IDENTIFIER, 0); }
		public MethodKeyContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_methodKey; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterMethodKey(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitMethodKey(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitMethodKey(this);
			else return visitor.visitChildren(this);
		}
	}

	public final MethodKeyContext methodKey() throws RecognitionException {
		MethodKeyContext _localctx = new MethodKeyContext(_ctx, getState());
		enterRule(_localctx, 156, RULE_methodKey);
		try {
			setState(994);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
			case CONST:
			case TRUE:
			case FALSE:
			case IF:
			case ELSE:
			case FOR:
			case WHILE:
			case DO:
			case BREAK:
			case CONTINUE:
			case RETURN:
			case SWITCH:
			case CASE:
			case DEFAULT:
			case FUNCTION:
			case ASYNC:
			case AWAIT:
			case YIELD:
			case CLASS:
			case EXTENDS:
			case SUPER:
			case THIS:
			case NEW:
			case DELETE:
			case STATIC:
			case TRY:
			case CATCH:
			case FINALLY:
			case THROW:
			case IMPORT:
			case EXPORT:
			case FROM:
			case AS:
			case OF:
			case WITH:
			case TYPEOF:
			case INSTANCEOF:
			case VOID:
			case IN:
			case DEBUGGER:
			case NULL_LITERAL:
			case ENUM:
			case IMPLEMENTS:
			case INTERFACE:
			case PACKAGE:
			case PRIVATE:
			case PROTECTED:
			case PUBLIC:
			case BIGINT:
			case HEX_NUMBER:
			case OCTAL_NUMBER:
			case BINARY_NUMBER:
			case FLOAT:
			case INTEGER:
			case DOUBLE_STRING:
			case SINGLE_STRING:
			case OPEN_BRACKET:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(992);
				propertyKey();
				}
				break;
			case PRIVATE_IDENTIFIER:
				enterOuterAlt(_localctx, 2);
				{
				setState(993);
				match(PRIVATE_IDENTIFIER);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportDeclarationContext extends ParserRuleContext {
		public TerminalNode IMPORT() { return getToken(JSParser.IMPORT, 0); }
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public ModuleNameContext moduleName() {
			return getRuleContext(ModuleNameContext.class,0);
		}
		public ImportClauseContext importClause() {
			return getRuleContext(ImportClauseContext.class,0);
		}
		public TerminalNode FROM() { return getToken(JSParser.FROM, 0); }
		public ImportDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterImportDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitImportDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitImportDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportDeclarationContext importDeclaration() throws RecognitionException {
		ImportDeclarationContext _localctx = new ImportDeclarationContext(_ctx, getState());
		enterRule(_localctx, 158, RULE_importDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(996);
			match(IMPORT);
			setState(1002);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case DOUBLE_STRING:
			case SINGLE_STRING:
				{
				setState(997);
				moduleName();
				}
				break;
			case ASYNC:
			case STATIC:
			case FROM:
			case AS:
			case OF:
			case MUL:
			case OPEN_BRACE:
			case IDENTIFIER:
				{
				setState(998);
				importClause();
				setState(999);
				match(FROM);
				setState(1000);
				moduleName();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			setState(1004);
			statementEnd();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ModuleNameContext extends ParserRuleContext {
		public TerminalNode DOUBLE_STRING() { return getToken(JSParser.DOUBLE_STRING, 0); }
		public TerminalNode SINGLE_STRING() { return getToken(JSParser.SINGLE_STRING, 0); }
		public ModuleNameContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_moduleName; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterModuleName(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitModuleName(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitModuleName(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ModuleNameContext moduleName() throws RecognitionException {
		ModuleNameContext _localctx = new ModuleNameContext(_ctx, getState());
		enterRule(_localctx, 160, RULE_moduleName);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1006);
			_la = _input.LA(1);
			if ( !(_la==DOUBLE_STRING || _la==SINGLE_STRING) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportClauseContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode COMMA() { return getToken(JSParser.COMMA, 0); }
		public ImportBindingsContext importBindings() {
			return getRuleContext(ImportBindingsContext.class,0);
		}
		public ImportClauseContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importClause; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterImportClause(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitImportClause(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitImportClause(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportClauseContext importClause() throws RecognitionException {
		ImportClauseContext _localctx = new ImportClauseContext(_ctx, getState());
		enterRule(_localctx, 162, RULE_importClause);
		int _la;
		try {
			setState(1014);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case ASYNC:
			case STATIC:
			case FROM:
			case AS:
			case OF:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(1008);
				identifier();
				setState(1011);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==COMMA) {
					{
					setState(1009);
					match(COMMA);
					setState(1010);
					importBindings();
					}
				}

				}
				break;
			case MUL:
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(1013);
				importBindings();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportBindingsContext extends ParserRuleContext {
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public TerminalNode AS() { return getToken(JSParser.AS, 0); }
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<ImportSpecifierContext> importSpecifier() {
			return getRuleContexts(ImportSpecifierContext.class);
		}
		public ImportSpecifierContext importSpecifier(int i) {
			return getRuleContext(ImportSpecifierContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ImportBindingsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importBindings; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterImportBindings(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitImportBindings(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitImportBindings(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportBindingsContext importBindings() throws RecognitionException {
		ImportBindingsContext _localctx = new ImportBindingsContext(_ctx, getState());
		enterRule(_localctx, 164, RULE_importBindings);
		int _la;
		try {
			int _alt;
			setState(1034);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case MUL:
				enterOuterAlt(_localctx, 1);
				{
				setState(1016);
				match(MUL);
				setState(1017);
				match(AS);
				setState(1018);
				identifier();
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 2);
				{
				setState(1019);
				match(OPEN_BRACE);
				setState(1031);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9007199254740984L) != 0) || _la==IDENTIFIER) {
					{
					setState(1020);
					importSpecifier();
					setState(1025);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,110,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(1021);
							match(COMMA);
							setState(1022);
							importSpecifier();
							}
							} 
						}
						setState(1027);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,110,_ctx);
					}
					setState(1029);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(1028);
						match(COMMA);
						}
					}

					}
				}

				setState(1033);
				match(CLOSE_BRACE);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ImportSpecifierContext extends ParserRuleContext {
		public IdentifierContext identifier() {
			return getRuleContext(IdentifierContext.class,0);
		}
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode AS() { return getToken(JSParser.AS, 0); }
		public ImportSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_importSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterImportSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitImportSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitImportSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ImportSpecifierContext importSpecifier() throws RecognitionException {
		ImportSpecifierContext _localctx = new ImportSpecifierContext(_ctx, getState());
		enterRule(_localctx, 166, RULE_importSpecifier);
		try {
			setState(1041);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,114,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1036);
				identifier();
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1037);
				propertyName();
				setState(1038);
				match(AS);
				setState(1039);
				identifier();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportDeclarationContext extends ParserRuleContext {
		public TerminalNode EXPORT() { return getToken(JSParser.EXPORT, 0); }
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public StatementEndContext statementEnd() {
			return getRuleContext(StatementEndContext.class,0);
		}
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public ClassDeclarationContext classDeclaration() {
			return getRuleContext(ClassDeclarationContext.class,0);
		}
		public TerminalNode DEFAULT() { return getToken(JSParser.DEFAULT, 0); }
		public FunctionExpressionContext functionExpression() {
			return getRuleContext(FunctionExpressionContext.class,0);
		}
		public ClassExpressionContext classExpression() {
			return getRuleContext(ClassExpressionContext.class,0);
		}
		public AssignmentExpressionContext assignmentExpression() {
			return getRuleContext(AssignmentExpressionContext.class,0);
		}
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public TerminalNode FROM() { return getToken(JSParser.FROM, 0); }
		public ModuleNameContext moduleName() {
			return getRuleContext(ModuleNameContext.class,0);
		}
		public TerminalNode AS() { return getToken(JSParser.AS, 0); }
		public PropertyNameContext propertyName() {
			return getRuleContext(PropertyNameContext.class,0);
		}
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<ExportSpecifierContext> exportSpecifier() {
			return getRuleContexts(ExportSpecifierContext.class);
		}
		public ExportSpecifierContext exportSpecifier(int i) {
			return getRuleContext(ExportSpecifierContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(JSParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(JSParser.COMMA, i);
		}
		public ExportDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExportDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExportDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExportDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportDeclarationContext exportDeclaration() throws RecognitionException {
		ExportDeclarationContext _localctx = new ExportDeclarationContext(_ctx, getState());
		enterRule(_localctx, 168, RULE_exportDeclaration);
		int _la;
		try {
			int _alt;
			setState(1091);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,122,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(1043);
				match(EXPORT);
				setState(1049);
				_errHandler.sync(this);
				switch (_input.LA(1)) {
				case VAR:
				case LET:
				case CONST:
					{
					setState(1044);
					variableDeclaration();
					setState(1045);
					statementEnd();
					}
					break;
				case FUNCTION:
				case ASYNC:
					{
					setState(1047);
					functionDeclaration();
					}
					break;
				case CLASS:
					{
					setState(1048);
					classDeclaration();
					}
					break;
				default:
					throw new NoViableAltException(this);
				}
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(1051);
				match(EXPORT);
				setState(1052);
				match(DEFAULT);
				setState(1058);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,116,_ctx) ) {
				case 1:
					{
					setState(1053);
					functionExpression();
					}
					break;
				case 2:
					{
					setState(1054);
					classExpression();
					}
					break;
				case 3:
					{
					setState(1055);
					assignmentExpression();
					setState(1056);
					statementEnd();
					}
					break;
				}
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(1060);
				match(EXPORT);
				setState(1061);
				match(MUL);
				setState(1064);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if (_la==AS) {
					{
					setState(1062);
					match(AS);
					setState(1063);
					propertyName();
					}
				}

				setState(1066);
				match(FROM);
				setState(1067);
				moduleName();
				setState(1068);
				statementEnd();
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(1070);
				match(EXPORT);
				setState(1071);
				match(OPEN_BRACE);
				setState(1083);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 9007199254740984L) != 0) || _la==IDENTIFIER) {
					{
					setState(1072);
					exportSpecifier();
					setState(1077);
					_errHandler.sync(this);
					_alt = getInterpreter().adaptivePredict(_input,118,_ctx);
					while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
						if ( _alt==1 ) {
							{
							{
							setState(1073);
							match(COMMA);
							setState(1074);
							exportSpecifier();
							}
							} 
						}
						setState(1079);
						_errHandler.sync(this);
						_alt = getInterpreter().adaptivePredict(_input,118,_ctx);
					}
					setState(1081);
					_errHandler.sync(this);
					_la = _input.LA(1);
					if (_la==COMMA) {
						{
						setState(1080);
						match(COMMA);
						}
					}

					}
				}

				setState(1085);
				match(CLOSE_BRACE);
				setState(1088);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,121,_ctx) ) {
				case 1:
					{
					setState(1086);
					match(FROM);
					setState(1087);
					moduleName();
					}
					break;
				}
				setState(1090);
				statementEnd();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExportSpecifierContext extends ParserRuleContext {
		public List<PropertyNameContext> propertyName() {
			return getRuleContexts(PropertyNameContext.class);
		}
		public PropertyNameContext propertyName(int i) {
			return getRuleContext(PropertyNameContext.class,i);
		}
		public TerminalNode AS() { return getToken(JSParser.AS, 0); }
		public ExportSpecifierContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exportSpecifier; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterExportSpecifier(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitExportSpecifier(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitExportSpecifier(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExportSpecifierContext exportSpecifier() throws RecognitionException {
		ExportSpecifierContext _localctx = new ExportSpecifierContext(_ctx, getState());
		enterRule(_localctx, 170, RULE_exportSpecifier);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(1093);
			propertyName();
			setState(1096);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==AS) {
				{
				setState(1094);
				match(AS);
				setState(1095);
				propertyName();
				}
			}

			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 19:
			return memberExpression_sempred((MemberExpressionContext)_localctx, predIndex);
		case 20:
			return updateExpression_sempred((UpdateExpressionContext)_localctx, predIndex);
		case 23:
			return multiplicativeExpression_sempred((MultiplicativeExpressionContext)_localctx, predIndex);
		case 24:
			return additiveExpression_sempred((AdditiveExpressionContext)_localctx, predIndex);
		case 25:
			return shiftExpression_sempred((ShiftExpressionContext)_localctx, predIndex);
		case 26:
			return relationalExpression_sempred((RelationalExpressionContext)_localctx, predIndex);
		case 27:
			return equalityExpression_sempred((EqualityExpressionContext)_localctx, predIndex);
		case 28:
			return bitwiseANDExpression_sempred((BitwiseANDExpressionContext)_localctx, predIndex);
		case 29:
			return bitwiseXORExpression_sempred((BitwiseXORExpressionContext)_localctx, predIndex);
		case 30:
			return bitwiseORExpression_sempred((BitwiseORExpressionContext)_localctx, predIndex);
		case 31:
			return logicalANDExpression_sempred((LogicalANDExpressionContext)_localctx, predIndex);
		case 32:
			return logicalORExpression_sempred((LogicalORExpressionContext)_localctx, predIndex);
		case 42:
			return yieldExpression_sempred((YieldExpressionContext)_localctx, predIndex);
		case 44:
			return statement_sempred((StatementContext)_localctx, predIndex);
		case 46:
			return statementEnd_sempred((StatementEndContext)_localctx, predIndex);
		case 48:
			return expressionStatement_sempred((ExpressionStatementContext)_localctx, predIndex);
		case 60:
			return returnStatement_sempred((ReturnStatementContext)_localctx, predIndex);
		case 61:
			return breakStatement_sempred((BreakStatementContext)_localctx, predIndex);
		case 62:
			return continueStatement_sempred((ContinueStatementContext)_localctx, predIndex);
		case 69:
			return functionDeclaration_sempred((FunctionDeclarationContext)_localctx, predIndex);
		case 70:
			return functionExpression_sempred((FunctionExpressionContext)_localctx, predIndex);
		case 71:
			return arrowFunction_sempred((ArrowFunctionContext)_localctx, predIndex);
		case 77:
			return methodDefinition_sempred((MethodDefinitionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean memberExpression_sempred(MemberExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 5);
		case 1:
			return precpred(_ctx, 4);
		case 2:
			return precpred(_ctx, 3);
		case 3:
			return precpred(_ctx, 2);
		case 4:
			return precpred(_ctx, 1);
		}
		return true;
	}
	private boolean updateExpression_sempred(UpdateExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 5:
			return !lineBreak();
		}
		return true;
	}
	private boolean multiplicativeExpression_sempred(MultiplicativeExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 6:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean additiveExpression_sempred(AdditiveExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 7:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean shiftExpression_sempred(ShiftExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 8:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean relationalExpression_sempred(RelationalExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 9:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean equalityExpression_sempred(EqualityExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 10:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean bitwiseANDExpression_sempred(BitwiseANDExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 11:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean bitwiseXORExpression_sempred(BitwiseXORExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 12:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean bitwiseORExpression_sempred(BitwiseORExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 13:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean logicalANDExpression_sempred(LogicalANDExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 14:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean logicalORExpression_sempred(LogicalORExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 15:
			return precpred(_ctx, 2);
		}
		return true;
	}
	private boolean yieldExpression_sempred(YieldExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 16:
			return !lineBreak();
		}
		return true;
	}
	private boolean statement_sempred(StatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 17:
			return !lineBreak();
		}
		return true;
	}
	private boolean statementEnd_sempred(StatementEndContext _localctx, int predIndex) {
		switch (predIndex) {
		case 18:
			return _input.LA(1) == EOF || _input.LA(1) == CLOSE_BRACE || lineBreak();
		}
		return true;
	}
	private boolean expressionStatement_sempred(ExpressionStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 19:
			return _input.LA(1) != OPEN_BRACE
		       && _input.LA(1) != FUNCTION
		       && _input.LA(1) != CLASS
		       && !(_input.LA(1) == ASYNC && _input.LA(2) == FUNCTION);
		}
		return true;
	}
	private boolean returnStatement_sempred(ReturnStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 20:
			return !lineBreak();
		}
		return true;
	}
	private boolean breakStatement_sempred(BreakStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 21:
			return !lineBreak();
		}
		return true;
	}
	private boolean continueStatement_sempred(ContinueStatementContext _localctx, int predIndex) {
		switch (predIndex) {
		case 22:
			return !lineBreak();
		}
		return true;
	}
	private boolean functionDeclaration_sempred(FunctionDeclarationContext _localctx, int predIndex) {
		switch (predIndex) {
		case 23:
			return !lineBreak();
		}
		return true;
	}
	private boolean functionExpression_sempred(FunctionExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 24:
			return !lineBreak();
		}
		return true;
	}
	private boolean arrowFunction_sempred(ArrowFunctionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 25:
			return !lineBreak();
		case 26:
			return !lineBreak();
		case 27:
			return _input.LA(1) != OPEN_BRACE;
		}
		return true;
	}
	private boolean methodDefinition_sempred(MethodDefinitionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 28:
			return !lineBreak();
		case 29:
			return "get".equals(_input.LT(1).getText());
		case 30:
			return "set".equals(_input.LT(1).getText());
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0085\u044b\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001"+
		"\u0002\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004"+
		"\u0002\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007"+
		"\u0002\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b"+
		"\u0002\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007"+
		"\u000f\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0002\u0012\u0007"+
		"\u0012\u0002\u0013\u0007\u0013\u0002\u0014\u0007\u0014\u0002\u0015\u0007"+
		"\u0015\u0002\u0016\u0007\u0016\u0002\u0017\u0007\u0017\u0002\u0018\u0007"+
		"\u0018\u0002\u0019\u0007\u0019\u0002\u001a\u0007\u001a\u0002\u001b\u0007"+
		"\u001b\u0002\u001c\u0007\u001c\u0002\u001d\u0007\u001d\u0002\u001e\u0007"+
		"\u001e\u0002\u001f\u0007\u001f\u0002 \u0007 \u0002!\u0007!\u0002\"\u0007"+
		"\"\u0002#\u0007#\u0002$\u0007$\u0002%\u0007%\u0002&\u0007&\u0002\'\u0007"+
		"\'\u0002(\u0007(\u0002)\u0007)\u0002*\u0007*\u0002+\u0007+\u0002,\u0007"+
		",\u0002-\u0007-\u0002.\u0007.\u0002/\u0007/\u00020\u00070\u00021\u0007"+
		"1\u00022\u00072\u00023\u00073\u00024\u00074\u00025\u00075\u00026\u0007"+
		"6\u00027\u00077\u00028\u00078\u00029\u00079\u0002:\u0007:\u0002;\u0007"+
		";\u0002<\u0007<\u0002=\u0007=\u0002>\u0007>\u0002?\u0007?\u0002@\u0007"+
		"@\u0002A\u0007A\u0002B\u0007B\u0002C\u0007C\u0002D\u0007D\u0002E\u0007"+
		"E\u0002F\u0007F\u0002G\u0007G\u0002H\u0007H\u0002I\u0007I\u0002J\u0007"+
		"J\u0002K\u0007K\u0002L\u0007L\u0002M\u0007M\u0002N\u0007N\u0002O\u0007"+
		"O\u0002P\u0007P\u0002Q\u0007Q\u0002R\u0007R\u0002S\u0007S\u0002T\u0007"+
		"T\u0002U\u0007U\u0001\u0000\u0001\u0000\u0001\u0000\u0005\u0000\u00b0"+
		"\b\u0000\n\u0000\f\u0000\u00b3\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0005\u0001\u00bb\b\u0001\n\u0001"+
		"\f\u0001\u00be\t\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0005\u0001\u00c4\b\u0001\n\u0001\f\u0001\u00c7\t\u0001\u0003\u0001\u00c9"+
		"\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u00ce\b\u0002"+
		"\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002\u00d4\b\u0002"+
		"\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004"+
		"\u0003\u0004\u00dc\b\u0004\u0001\u0005\u0001\u0005\u0003\u0005\u00e0\b"+
		"\u0005\u0001\u0005\u0005\u0005\u00e3\b\u0005\n\u0005\f\u0005\u00e6\t\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0003\u0005\u00eb\b\u0005\u0001\u0005"+
		"\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005\u00f2\b\u0005"+
		"\n\u0005\f\u0005\u00f5\t\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0003"+
		"\u0005\u00fa\b\u0005\u0001\u0005\u0003\u0005\u00fd\b\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0003\u0006\u0102\b\u0006\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0003\u0007"+
		"\u010b\b\u0007\u0003\u0007\u010d\b\u0007\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001"+
		"\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\b\u0123"+
		"\b\b\u0001\t\u0001\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0005\n\u012f\b\n\n\n\f\n\u0132\t\n\u0001\n\u0001\n\u0001\u000b"+
		"\u0001\u000b\u0003\u000b\u0138\b\u000b\u0001\u000b\u0005\u000b\u013b\b"+
		"\u000b\n\u000b\f\u000b\u013e\t\u000b\u0001\u000b\u0003\u000b\u0141\b\u000b"+
		"\u0001\u000b\u0001\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0005\f\u0149"+
		"\b\f\n\f\f\f\u014c\t\f\u0001\f\u0003\f\u014f\b\f\u0003\f\u0151\b\f\u0001"+
		"\f\u0001\f\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001"+
		"\r\u0003\r\u015d\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u016c\b\u000e\u0001\u000f\u0001"+
		"\u000f\u0001\u0010\u0001\u0010\u0001\u0011\u0001\u0011\u0001\u0011\u0001"+
		"\u0011\u0005\u0011\u0176\b\u0011\n\u0011\f\u0011\u0179\t\u0011\u0001\u0011"+
		"\u0003\u0011\u017c\b\u0011\u0003\u0011\u017e\b\u0011\u0001\u0011\u0001"+
		"\u0011\u0001\u0012\u0003\u0012\u0183\b\u0012\u0001\u0012\u0001\u0012\u0001"+
		"\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013\u018c"+
		"\b\u0013\u0003\u0013\u018e\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0003\u0013\u0194\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0003\u0013"+
		"\u019e\b\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013"+
		"\u0001\u0013\u0001\u0013\u0001\u0013\u0001\u0013\u0005\u0013\u01a9\b\u0013"+
		"\n\u0013\f\u0013\u01ac\t\u0013\u0001\u0014\u0001\u0014\u0001\u0014\u0001"+
		"\u0014\u0001\u0014\u0001\u0014\u0001\u0014\u0003\u0014\u01b5\b\u0014\u0001"+
		"\u0015\u0001\u0015\u0001\u0015\u0001\u0015\u0003\u0015\u01bb\b\u0015\u0001"+
		"\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0001\u0016\u0003\u0016\u01c2"+
		"\b\u0016\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001\u0017\u0001"+
		"\u0017\u0005\u0017\u01ca\b\u0017\n\u0017\f\u0017\u01cd\t\u0017\u0001\u0018"+
		"\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0001\u0018\u0005\u0018"+
		"\u01d5\b\u0018\n\u0018\f\u0018\u01d8\t\u0018\u0001\u0019\u0001\u0019\u0001"+
		"\u0019\u0001\u0019\u0001\u0019\u0001\u0019\u0005\u0019\u01e0\b\u0019\n"+
		"\u0019\f\u0019\u01e3\t\u0019\u0001\u001a\u0001\u001a\u0001\u001a\u0001"+
		"\u001a\u0001\u001a\u0001\u001a\u0005\u001a\u01eb\b\u001a\n\u001a\f\u001a"+
		"\u01ee\t\u001a\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b\u0001\u001b"+
		"\u0001\u001b\u0005\u001b\u01f6\b\u001b\n\u001b\f\u001b\u01f9\t\u001b\u0001"+
		"\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0001\u001c\u0005"+
		"\u001c\u0201\b\u001c\n\u001c\f\u001c\u0204\t\u001c\u0001\u001d\u0001\u001d"+
		"\u0001\u001d\u0001\u001d\u0001\u001d\u0001\u001d\u0005\u001d\u020c\b\u001d"+
		"\n\u001d\f\u001d\u020f\t\u001d\u0001\u001e\u0001\u001e\u0001\u001e\u0001"+
		"\u001e\u0001\u001e\u0001\u001e\u0005\u001e\u0217\b\u001e\n\u001e\f\u001e"+
		"\u021a\t\u001e\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f\u0001\u001f"+
		"\u0001\u001f\u0005\u001f\u0222\b\u001f\n\u001f\f\u001f\u0225\t\u001f\u0001"+
		" \u0001 \u0001 \u0001 \u0001 \u0001 \u0005 \u022d\b \n \f \u0230\t \u0001"+
		"!\u0001!\u0001!\u0004!\u0235\b!\u000b!\f!\u0236\u0001\"\u0001\"\u0003"+
		"\"\u023b\b\"\u0001#\u0001#\u0001$\u0001$\u0001$\u0001$\u0001$\u0001$\u0001"+
		"$\u0001$\u0001$\u0003$\u0248\b$\u0001$\u0001$\u0001$\u0001$\u0003$\u024e"+
		"\b$\u0001$\u0001$\u0003$\u0252\b$\u0001%\u0001%\u0001&\u0001&\u0001&\u0001"+
		"&\u0001&\u0001&\u0003&\u025c\b&\u0001\'\u0001\'\u0001\'\u0001\'\u0001"+
		"\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0001\'\u0003\'\u0269\b\'\u0001"+
		"(\u0001(\u0001)\u0001)\u0001)\u0001)\u0001*\u0001*\u0001*\u0001*\u0003"+
		"*\u0275\b*\u0001*\u0003*\u0278\b*\u0001+\u0001+\u0001+\u0005+\u027d\b"+
		"+\n+\f+\u0280\t+\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001,\u0001"+
		",\u0003,\u029e\b,\u0001-\u0001-\u0005-\u02a2\b-\n-\f-\u02a5\t-\u0001-"+
		"\u0001-\u0001.\u0001.\u0003.\u02ab\b.\u0001/\u0001/\u00010\u00010\u0001"+
		"0\u00010\u00011\u00011\u00011\u00011\u00011\u00011\u00011\u00031\u02ba"+
		"\b1\u00012\u00012\u00012\u00012\u00012\u00012\u00052\u02c2\b2\n2\f2\u02c5"+
		"\t2\u00012\u00012\u00052\u02c9\b2\n2\f2\u02cc\t2\u00032\u02ce\b2\u0001"+
		"2\u00012\u00013\u00013\u00013\u00013\u00053\u02d6\b3\n3\f3\u02d9\t3\u0001"+
		"4\u00014\u00014\u00054\u02de\b4\n4\f4\u02e1\t4\u00015\u00015\u00015\u0001"+
		"5\u00035\u02e7\b5\u00015\u00035\u02ea\b5\u00016\u00016\u00016\u00016\u0001"+
		"6\u00036\u02f1\b6\u00016\u00016\u00017\u00017\u00017\u00018\u00018\u0001"+
		"8\u00038\u02fb\b8\u00018\u00018\u00038\u02ff\b8\u00018\u00018\u00038\u0303"+
		"\b8\u00018\u00018\u00018\u00019\u00019\u00039\u030a\b9\u0001:\u0001:\u0001"+
		":\u0001:\u0001:\u0001:\u0001;\u0001;\u0001;\u0001;\u0001;\u0001;\u0001"+
		";\u0001;\u0001<\u0001<\u0001<\u0001<\u0003<\u031e\b<\u0001<\u0001<\u0001"+
		"=\u0001=\u0001=\u0003=\u0325\b=\u0001=\u0001=\u0001=\u0001>\u0001>\u0001"+
		">\u0003>\u032d\b>\u0001>\u0001>\u0001>\u0001?\u0001?\u0001?\u0001?\u0001"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0003@\u033d\b@\u0001@\u0001"+
		"@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001@\u0001"+
		"@\u0001@\u0003@\u034c\b@\u0001A\u0001A\u0001A\u0001A\u0003A\u0352\bA\u0001"+
		"B\u0001B\u0001B\u0001B\u0005B\u0358\bB\nB\fB\u035b\tB\u0001B\u0001B\u0001"+
		"B\u0003B\u0360\bB\u0001B\u0003B\u0363\bB\u0001B\u0001B\u0001C\u0001C\u0001"+
		"C\u0003C\u036a\bC\u0001D\u0001D\u0001D\u0001E\u0001E\u0003E\u0371\bE\u0001"+
		"E\u0001E\u0003E\u0375\bE\u0001E\u0001E\u0001E\u0001E\u0001F\u0001F\u0003"+
		"F\u037d\bF\u0001F\u0001F\u0003F\u0381\bF\u0001F\u0003F\u0384\bF\u0001"+
		"F\u0001F\u0001F\u0001G\u0001G\u0003G\u038b\bG\u0001G\u0001G\u0003G\u038f"+
		"\bG\u0001G\u0001G\u0001G\u0001G\u0001G\u0003G\u0396\bG\u0001H\u0001H\u0001"+
		"H\u0001H\u0001I\u0001I\u0003I\u039e\bI\u0001I\u0001I\u0001J\u0001J\u0003"+
		"J\u03a4\bJ\u0001J\u0001J\u0005J\u03a8\bJ\nJ\fJ\u03ab\tJ\u0001J\u0001J"+
		"\u0001K\u0001K\u0001K\u0001K\u0003K\u03b3\bK\u0001K\u0001K\u0003K\u03b7"+
		"\bK\u0003K\u03b9\bK\u0001L\u0001L\u0003L\u03bd\bL\u0001L\u0001L\u0003"+
		"L\u03c1\bL\u0001L\u0001L\u0001M\u0001M\u0003M\u03c7\bM\u0001M\u0003M\u03ca"+
		"\bM\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001"+
		"M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0001M\u0003"+
		"M\u03df\bM\u0001N\u0001N\u0003N\u03e3\bN\u0001O\u0001O\u0001O\u0001O\u0001"+
		"O\u0001O\u0003O\u03eb\bO\u0001O\u0001O\u0001P\u0001P\u0001Q\u0001Q\u0001"+
		"Q\u0003Q\u03f4\bQ\u0001Q\u0003Q\u03f7\bQ\u0001R\u0001R\u0001R\u0001R\u0001"+
		"R\u0001R\u0001R\u0005R\u0400\bR\nR\fR\u0403\tR\u0001R\u0003R\u0406\bR"+
		"\u0003R\u0408\bR\u0001R\u0003R\u040b\bR\u0001S\u0001S\u0001S\u0001S\u0001"+
		"S\u0003S\u0412\bS\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0003T\u041a"+
		"\bT\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0001T\u0003T\u0423\bT\u0001"+
		"T\u0001T\u0001T\u0001T\u0003T\u0429\bT\u0001T\u0001T\u0001T\u0001T\u0001"+
		"T\u0001T\u0001T\u0001T\u0001T\u0005T\u0434\bT\nT\fT\u0437\tT\u0001T\u0003"+
		"T\u043a\bT\u0003T\u043c\bT\u0001T\u0001T\u0001T\u0003T\u0441\bT\u0001"+
		"T\u0003T\u0444\bT\u0001U\u0001U\u0001U\u0003U\u0449\bU\u0001U\u0000\u000b"+
		"&.02468:<>@V\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0018\u001a\u001c\u001e \"$&(*,.02468:<>@BDFHJLNPRTVXZ\\^`bdfhjlnprt"+
		"vxz|~\u0080\u0082\u0084\u0086\u0088\u008a\u008c\u008e\u0090\u0092\u0094"+
		"\u0096\u0098\u009a\u009c\u009e\u00a0\u00a2\u00a4\u00a6\u00a8\u00aa\u0000"+
		"\u000e\u0001\u0000\u0003\u0004\u0004\u0000\u0014\u0014\u001d\u001d$&z"+
		"z\u0003\u0000\u0006\u0007--5<\u0002\u0000\u00034zz\u0001\u0000Z[\u0005"+
		"\u0000\u001c\u001c((**efmn\u0001\u0000gi\u0001\u0000ef\u0002\u0000LL]"+
		"^\u0004\u0000))++WXcd\u0002\u0000JKUV\u0003\u0000CIMTbb\u0001\u0000\u0003"+
		"\u0005\u0001\u0000;<\u04ad\u0000\u00b1\u0001\u0000\u0000\u0000\u0002\u00c8"+
		"\u0001\u0000\u0000\u0000\u0004\u00d3\u0001\u0000\u0000\u0000\u0006\u00d5"+
		"\u0001\u0000\u0000\u0000\b\u00db\u0001\u0000\u0000\u0000\n\u00fc\u0001"+
		"\u0000\u0000\u0000\f\u00fe\u0001\u0000\u0000\u0000\u000e\u010c\u0001\u0000"+
		"\u0000\u0000\u0010\u0122\u0001\u0000\u0000\u0000\u0012\u0124\u0001\u0000"+
		"\u0000\u0000\u0014\u0126\u0001\u0000\u0000\u0000\u0016\u0135\u0001\u0000"+
		"\u0000\u0000\u0018\u0144\u0001\u0000\u0000\u0000\u001a\u015c\u0001\u0000"+
		"\u0000\u0000\u001c\u016b\u0001\u0000\u0000\u0000\u001e\u016d\u0001\u0000"+
		"\u0000\u0000 \u016f\u0001\u0000\u0000\u0000\"\u0171\u0001\u0000\u0000"+
		"\u0000$\u0182\u0001\u0000\u0000\u0000&\u018d\u0001\u0000\u0000\u0000("+
		"\u01b4\u0001\u0000\u0000\u0000*\u01ba\u0001\u0000\u0000\u0000,\u01c1\u0001"+
		"\u0000\u0000\u0000.\u01c3\u0001\u0000\u0000\u00000\u01ce\u0001\u0000\u0000"+
		"\u00002\u01d9\u0001\u0000\u0000\u00004\u01e4\u0001\u0000\u0000\u00006"+
		"\u01ef\u0001\u0000\u0000\u00008\u01fa\u0001\u0000\u0000\u0000:\u0205\u0001"+
		"\u0000\u0000\u0000<\u0210\u0001\u0000\u0000\u0000>\u021b\u0001\u0000\u0000"+
		"\u0000@\u0226\u0001\u0000\u0000\u0000B\u0231\u0001\u0000\u0000\u0000D"+
		"\u023a\u0001\u0000\u0000\u0000F\u023c\u0001\u0000\u0000\u0000H\u0251\u0001"+
		"\u0000\u0000\u0000J\u0253\u0001\u0000\u0000\u0000L\u0255\u0001\u0000\u0000"+
		"\u0000N\u0268\u0001\u0000\u0000\u0000P\u026a\u0001\u0000\u0000\u0000R"+
		"\u026c\u0001\u0000\u0000\u0000T\u0270\u0001\u0000\u0000\u0000V\u0279\u0001"+
		"\u0000\u0000\u0000X\u029d\u0001\u0000\u0000\u0000Z\u029f\u0001\u0000\u0000"+
		"\u0000\\\u02aa\u0001\u0000\u0000\u0000^\u02ac\u0001\u0000\u0000\u0000"+
		"`\u02ae\u0001\u0000\u0000\u0000b\u02b2\u0001\u0000\u0000\u0000d\u02bb"+
		"\u0001\u0000\u0000\u0000f\u02d1\u0001\u0000\u0000\u0000h\u02da\u0001\u0000"+
		"\u0000\u0000j\u02e2\u0001\u0000\u0000\u0000l\u02eb\u0001\u0000\u0000\u0000"+
		"n\u02f4\u0001\u0000\u0000\u0000p\u02f7\u0001\u0000\u0000\u0000r\u0309"+
		"\u0001\u0000\u0000\u0000t\u030b\u0001\u0000\u0000\u0000v\u0311\u0001\u0000"+
		"\u0000\u0000x\u0319\u0001\u0000\u0000\u0000z\u0321\u0001\u0000\u0000\u0000"+
		"|\u0329\u0001\u0000\u0000\u0000~\u0331\u0001\u0000\u0000\u0000\u0080\u034b"+
		"\u0001\u0000\u0000\u0000\u0082\u0351\u0001\u0000\u0000\u0000\u0084\u0353"+
		"\u0001\u0000\u0000\u0000\u0086\u0366\u0001\u0000\u0000\u0000\u0088\u036b"+
		"\u0001\u0000\u0000\u0000\u008a\u0370\u0001\u0000\u0000\u0000\u008c\u037c"+
		"\u0001\u0000\u0000\u0000\u008e\u038a\u0001\u0000\u0000\u0000\u0090\u0397"+
		"\u0001\u0000\u0000\u0000\u0092\u039b\u0001\u0000\u0000\u0000\u0094\u03a3"+
		"\u0001\u0000\u0000\u0000\u0096\u03b8\u0001\u0000\u0000\u0000\u0098\u03bc"+
		"\u0001\u0000\u0000\u0000\u009a\u03de\u0001\u0000\u0000\u0000\u009c\u03e2"+
		"\u0001\u0000\u0000\u0000\u009e\u03e4\u0001\u0000\u0000\u0000\u00a0\u03ee"+
		"\u0001\u0000\u0000\u0000\u00a2\u03f6\u0001\u0000\u0000\u0000\u00a4\u040a"+
		"\u0001\u0000\u0000\u0000\u00a6\u0411\u0001\u0000\u0000\u0000\u00a8\u0443"+
		"\u0001\u0000\u0000\u0000\u00aa\u0445\u0001\u0000\u0000\u0000\u00ac\u00b0"+
		"\u0003X,\u0000\u00ad\u00b0\u0003\u009eO\u0000\u00ae\u00b0\u0003\u00a8"+
		"T\u0000\u00af\u00ac\u0001\u0000\u0000\u0000\u00af\u00ad\u0001\u0000\u0000"+
		"\u0000\u00af\u00ae\u0001\u0000\u0000\u0000\u00b0\u00b3\u0001\u0000\u0000"+
		"\u0000\u00b1\u00af\u0001\u0000\u0000\u0000\u00b1\u00b2\u0001\u0000\u0000"+
		"\u0000\u00b2\u00b4\u0001\u0000\u0000\u0000\u00b3\u00b1\u0001\u0000\u0000"+
		"\u0000\u00b4\u00b5\u0005\u0000\u0000\u0001\u00b5\u0001\u0001\u0000\u0000"+
		"\u0000\u00b6\u00b7\u0007\u0000\u0000\u0000\u00b7\u00bc\u0003\u0004\u0002"+
		"\u0000\u00b8\u00b9\u0005y\u0000\u0000\u00b9\u00bb\u0003\u0004\u0002\u0000"+
		"\u00ba\u00b8\u0001\u0000\u0000\u0000\u00bb\u00be\u0001\u0000\u0000\u0000"+
		"\u00bc\u00ba\u0001\u0000\u0000\u0000\u00bc\u00bd\u0001\u0000\u0000\u0000"+
		"\u00bd\u00c9\u0001\u0000\u0000\u0000\u00be\u00bc\u0001\u0000\u0000\u0000"+
		"\u00bf\u00c0\u0005\u0005\u0000\u0000\u00c0\u00c5\u0003\u0006\u0003\u0000"+
		"\u00c1\u00c2\u0005y\u0000\u0000\u00c2\u00c4\u0003\u0006\u0003\u0000\u00c3"+
		"\u00c1\u0001\u0000\u0000\u0000\u00c4\u00c7\u0001\u0000\u0000\u0000\u00c5"+
		"\u00c3\u0001\u0000\u0000\u0000\u00c5\u00c6\u0001\u0000\u0000\u0000\u00c6"+
		"\u00c9\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000\u00c8"+
		"\u00b6\u0001\u0000\u0000\u0000\u00c8\u00bf\u0001\u0000\u0000\u0000\u00c9"+
		"\u0003\u0001\u0000\u0000\u0000\u00ca\u00cd\u0003\u0012\t\u0000\u00cb\u00cc"+
		"\u0005b\u0000\u0000\u00cc\u00ce\u0003N\'\u0000\u00cd\u00cb\u0001\u0000"+
		"\u0000\u0000\u00cd\u00ce\u0001\u0000\u0000\u0000\u00ce\u00d4\u0001\u0000"+
		"\u0000\u0000\u00cf\u00d0\u0003\n\u0005\u0000\u00d0\u00d1\u0005b\u0000"+
		"\u0000\u00d1\u00d2\u0003N\'\u0000\u00d2\u00d4\u0001\u0000\u0000\u0000"+
		"\u00d3\u00ca\u0001\u0000\u0000\u0000\u00d3\u00cf\u0001\u0000\u0000\u0000"+
		"\u00d4\u0005\u0001\u0000\u0000\u0000\u00d5\u00d6\u0003\b\u0004\u0000\u00d6"+
		"\u00d7\u0005b\u0000\u0000\u00d7\u00d8\u0003N\'\u0000\u00d8\u0007\u0001"+
		"\u0000\u0000\u0000\u00d9\u00dc\u0003\u0012\t\u0000\u00da\u00dc\u0003\n"+
		"\u0005\u0000\u00db\u00d9\u0001\u0000\u0000\u0000\u00db\u00da\u0001\u0000"+
		"\u0000\u0000\u00dc\t\u0001\u0000\u0000\u0000\u00dd\u00e4\u0005v\u0000"+
		"\u0000\u00de\u00e0\u0003\f\u0006\u0000\u00df\u00de\u0001\u0000\u0000\u0000"+
		"\u00df\u00e0\u0001\u0000\u0000\u0000\u00e0\u00e1\u0001\u0000\u0000\u0000"+
		"\u00e1\u00e3\u0005y\u0000\u0000\u00e2\u00df\u0001\u0000\u0000\u0000\u00e3"+
		"\u00e6\u0001\u0000\u0000\u0000\u00e4\u00e2\u0001\u0000\u0000\u0000\u00e4"+
		"\u00e5\u0001\u0000\u0000\u0000\u00e5\u00ea\u0001\u0000\u0000\u0000\u00e6"+
		"\u00e4\u0001\u0000\u0000\u0000\u00e7\u00eb\u0003\f\u0006\u0000\u00e8\u00e9"+
		"\u0005A\u0000\u0000\u00e9\u00eb\u0003\b\u0004\u0000\u00ea\u00e7\u0001"+
		"\u0000\u0000\u0000\u00ea\u00e8\u0001\u0000\u0000\u0000\u00ea\u00eb\u0001"+
		"\u0000\u0000\u0000\u00eb\u00ec\u0001\u0000\u0000\u0000\u00ec\u00fd\u0005"+
		"w\u0000\u0000\u00ed\u00f3\u0005t\u0000\u0000\u00ee\u00ef\u0003\u000e\u0007"+
		"\u0000\u00ef\u00f0\u0005y\u0000\u0000\u00f0\u00f2\u0001\u0000\u0000\u0000"+
		"\u00f1\u00ee\u0001\u0000\u0000\u0000\u00f2\u00f5\u0001\u0000\u0000\u0000"+
		"\u00f3\u00f1\u0001\u0000\u0000\u0000\u00f3\u00f4\u0001\u0000\u0000\u0000"+
		"\u00f4\u00f9\u0001\u0000\u0000\u0000\u00f5\u00f3\u0001\u0000\u0000\u0000"+
		"\u00f6\u00fa\u0003\u000e\u0007\u0000\u00f7\u00f8\u0005A\u0000\u0000\u00f8"+
		"\u00fa\u0003\u0012\t\u0000\u00f9\u00f6\u0001\u0000\u0000\u0000\u00f9\u00f7"+
		"\u0001\u0000\u0000\u0000\u00f9\u00fa\u0001\u0000\u0000\u0000\u00fa\u00fb"+
		"\u0001\u0000\u0000\u0000\u00fb\u00fd\u0005u\u0000\u0000\u00fc\u00dd\u0001"+
		"\u0000\u0000\u0000\u00fc\u00ed\u0001\u0000\u0000\u0000\u00fd\u000b\u0001"+
		"\u0000\u0000\u0000\u00fe\u0101\u0003\b\u0004\u0000\u00ff\u0100\u0005b"+
		"\u0000\u0000\u0100\u0102\u0003N\'\u0000\u0101\u00ff\u0001\u0000\u0000"+
		"\u0000\u0101\u0102\u0001\u0000\u0000\u0000\u0102\r\u0001\u0000\u0000\u0000"+
		"\u0103\u0104\u0003\u001c\u000e\u0000\u0104\u0105\u0005p\u0000\u0000\u0105"+
		"\u0106\u0003\f\u0006\u0000\u0106\u010d\u0001\u0000\u0000\u0000\u0107\u010a"+
		"\u0003\u0012\t\u0000\u0108\u0109\u0005b\u0000\u0000\u0109\u010b\u0003"+
		"N\'\u0000\u010a\u0108\u0001\u0000\u0000\u0000\u010a\u010b\u0001\u0000"+
		"\u0000\u0000\u010b\u010d\u0001\u0000\u0000\u0000\u010c\u0103\u0001\u0000"+
		"\u0000\u0000\u010c\u0107\u0001\u0000\u0000\u0000\u010d\u000f\u0001\u0000"+
		"\u0000\u0000\u010e\u0123\u0003\u001e\u000f\u0000\u010f\u0123\u0003\u008c"+
		"F\u0000\u0110\u0123\u0003\u0012\t\u0000\u0111\u0123\u0005\u001a\u0000"+
		"\u0000\u0112\u0113\u0005\u0019\u0000\u0000\u0113\u0123\u0006\b\uffff\uffff"+
		"\u0000\u0114\u0123\u0003\u0092I\u0000\u0115\u0123\u0003\u0014\n\u0000"+
		"\u0116\u0123\u0005@\u0000\u0000\u0117\u0118\u0005\"\u0000\u0000\u0118"+
		"\u0119\u0005r\u0000\u0000\u0119\u011a\u0003N\'\u0000\u011a\u011b\u0005"+
		"s\u0000\u0000\u011b\u0123\u0001\u0000\u0000\u0000\u011c\u011d\u0005r\u0000"+
		"\u0000\u011d\u011e\u0003V+\u0000\u011e\u011f\u0005s\u0000\u0000\u011f"+
		"\u0123\u0001\u0000\u0000\u0000\u0120\u0123\u0003\u0016\u000b\u0000\u0121"+
		"\u0123\u0003\u0018\f\u0000\u0122\u010e\u0001\u0000\u0000\u0000\u0122\u010f"+
		"\u0001\u0000\u0000\u0000\u0122\u0110\u0001\u0000\u0000\u0000\u0122\u0111"+
		"\u0001\u0000\u0000\u0000\u0122\u0112\u0001\u0000\u0000\u0000\u0122\u0114"+
		"\u0001\u0000\u0000\u0000\u0122\u0115\u0001\u0000\u0000\u0000\u0122\u0116"+
		"\u0001\u0000\u0000\u0000\u0122\u0117\u0001\u0000\u0000\u0000\u0122\u011c"+
		"\u0001\u0000\u0000\u0000\u0122\u0120\u0001\u0000\u0000\u0000\u0122\u0121"+
		"\u0001\u0000\u0000\u0000\u0123\u0011\u0001\u0000\u0000\u0000\u0124\u0125"+
		"\u0007\u0001\u0000\u0000\u0125\u0013\u0001\u0000\u0000\u0000\u0126\u0130"+
		"\u0005=\u0000\u0000\u0127\u012f\u0005\u0084\u0000\u0000\u0128\u012f\u0005"+
		"\u0083\u0000\u0000\u0129\u012f\u0005\u0085\u0000\u0000\u012a\u012b\u0005"+
		"\u0082\u0000\u0000\u012b\u012c\u0003V+\u0000\u012c\u012d\u0005u\u0000"+
		"\u0000\u012d\u012f\u0001\u0000\u0000\u0000\u012e\u0127\u0001\u0000\u0000"+
		"\u0000\u012e\u0128\u0001\u0000\u0000\u0000\u012e\u0129\u0001\u0000\u0000"+
		"\u0000\u012e\u012a\u0001\u0000\u0000\u0000\u012f\u0132\u0001\u0000\u0000"+
		"\u0000\u0130\u012e\u0001\u0000\u0000\u0000\u0130\u0131\u0001\u0000\u0000"+
		"\u0000\u0131\u0133\u0001\u0000\u0000\u0000\u0132\u0130\u0001\u0000\u0000"+
		"\u0000\u0133\u0134\u0005\u0081\u0000\u0000\u0134\u0015\u0001\u0000\u0000"+
		"\u0000\u0135\u013c\u0005v\u0000\u0000\u0136\u0138\u0003$\u0012\u0000\u0137"+
		"\u0136\u0001\u0000\u0000\u0000\u0137\u0138\u0001\u0000\u0000\u0000\u0138"+
		"\u0139\u0001\u0000\u0000\u0000\u0139\u013b\u0005y\u0000\u0000\u013a\u0137"+
		"\u0001\u0000\u0000\u0000\u013b\u013e\u0001\u0000\u0000\u0000\u013c\u013a"+
		"\u0001\u0000\u0000\u0000\u013c\u013d\u0001\u0000\u0000\u0000\u013d\u0140"+
		"\u0001\u0000\u0000\u0000\u013e\u013c\u0001\u0000\u0000\u0000\u013f\u0141"+
		"\u0003$\u0012\u0000\u0140\u013f\u0001\u0000\u0000\u0000\u0140\u0141\u0001"+
		"\u0000\u0000\u0000\u0141\u0142\u0001\u0000\u0000\u0000\u0142\u0143\u0005"+
		"w\u0000\u0000\u0143\u0017\u0001\u0000\u0000\u0000\u0144\u0150\u0005t\u0000"+
		"\u0000\u0145\u014a\u0003\u001a\r\u0000\u0146\u0147\u0005y\u0000\u0000"+
		"\u0147\u0149\u0003\u001a\r\u0000\u0148\u0146\u0001\u0000\u0000\u0000\u0149"+
		"\u014c\u0001\u0000\u0000\u0000\u014a\u0148\u0001\u0000\u0000\u0000\u014a"+
		"\u014b\u0001\u0000\u0000\u0000\u014b\u014e\u0001\u0000\u0000\u0000\u014c"+
		"\u014a\u0001\u0000\u0000\u0000\u014d\u014f\u0005y\u0000\u0000\u014e\u014d"+
		"\u0001\u0000\u0000\u0000\u014e\u014f\u0001\u0000\u0000\u0000\u014f\u0151"+
		"\u0001\u0000\u0000\u0000\u0150\u0145\u0001\u0000\u0000\u0000\u0150\u0151"+
		"\u0001\u0000\u0000\u0000\u0151\u0152\u0001\u0000\u0000\u0000\u0152\u0153"+
		"\u0005u\u0000\u0000\u0153\u0019\u0001\u0000\u0000\u0000\u0154\u0155\u0003"+
		"\u001c\u000e\u0000\u0155\u0156\u0005p\u0000\u0000\u0156\u0157\u0003N\'"+
		"\u0000\u0157\u015d\u0001\u0000\u0000\u0000\u0158\u015d\u0003\u0012\t\u0000"+
		"\u0159\u015a\u0005A\u0000\u0000\u015a\u015d\u0003N\'\u0000\u015b\u015d"+
		"\u0003\u009aM\u0000\u015c\u0154\u0001\u0000\u0000\u0000\u015c\u0158\u0001"+
		"\u0000\u0000\u0000\u015c\u0159\u0001\u0000\u0000\u0000\u015c\u015b\u0001"+
		"\u0000\u0000\u0000\u015d\u001b\u0001\u0000\u0000\u0000\u015e\u016c\u0003"+
		" \u0010\u0000\u015f\u016c\u0005;\u0000\u0000\u0160\u016c\u0005<\u0000"+
		"\u0000\u0161\u016c\u0005:\u0000\u0000\u0162\u016c\u00059\u0000\u0000\u0163"+
		"\u016c\u00055\u0000\u0000\u0164\u016c\u00056\u0000\u0000\u0165\u016c\u0005"+
		"7\u0000\u0000\u0166\u016c\u00058\u0000\u0000\u0167\u0168\u0005v\u0000"+
		"\u0000\u0168\u0169\u0003N\'\u0000\u0169\u016a\u0005w\u0000\u0000\u016a"+
		"\u016c\u0001\u0000\u0000\u0000\u016b\u015e\u0001\u0000\u0000\u0000\u016b"+
		"\u015f\u0001\u0000\u0000\u0000\u016b\u0160\u0001\u0000\u0000\u0000\u016b"+
		"\u0161\u0001\u0000\u0000\u0000\u016b\u0162\u0001\u0000\u0000\u0000\u016b"+
		"\u0163\u0001\u0000\u0000\u0000\u016b\u0164\u0001\u0000\u0000\u0000\u016b"+
		"\u0165\u0001\u0000\u0000\u0000\u016b\u0166\u0001\u0000\u0000\u0000\u016b"+
		"\u0167\u0001\u0000\u0000\u0000\u016c\u001d\u0001\u0000\u0000\u0000\u016d"+
		"\u016e\u0007\u0002\u0000\u0000\u016e\u001f\u0001\u0000\u0000\u0000\u016f"+
		"\u0170\u0007\u0003\u0000\u0000\u0170!\u0001\u0000\u0000\u0000\u0171\u017d"+
		"\u0005r\u0000\u0000\u0172\u0177\u0003$\u0012\u0000\u0173\u0174\u0005y"+
		"\u0000\u0000\u0174\u0176\u0003$\u0012\u0000\u0175\u0173\u0001\u0000\u0000"+
		"\u0000\u0176\u0179\u0001\u0000\u0000\u0000\u0177\u0175\u0001\u0000\u0000"+
		"\u0000\u0177\u0178\u0001\u0000\u0000\u0000\u0178\u017b\u0001\u0000\u0000"+
		"\u0000\u0179\u0177\u0001\u0000\u0000\u0000\u017a\u017c\u0005y\u0000\u0000"+
		"\u017b\u017a\u0001\u0000\u0000\u0000\u017b\u017c\u0001\u0000\u0000\u0000"+
		"\u017c\u017e\u0001\u0000\u0000\u0000\u017d\u0172\u0001\u0000\u0000\u0000"+
		"\u017d\u017e\u0001\u0000\u0000\u0000\u017e\u017f\u0001\u0000\u0000\u0000"+
		"\u017f\u0180\u0005s\u0000\u0000\u0180#\u0001\u0000\u0000\u0000\u0181\u0183"+
		"\u0005A\u0000\u0000\u0182\u0181\u0001\u0000\u0000\u0000\u0182\u0183\u0001"+
		"\u0000\u0000\u0000\u0183\u0184\u0001\u0000\u0000\u0000\u0184\u0185\u0003"+
		"N\'\u0000\u0185%\u0001\u0000\u0000\u0000\u0186\u0187\u0006\u0013\uffff"+
		"\uffff\u0000\u0187\u018e\u0003\u0010\b\u0000\u0188\u0189\u0005\u001b\u0000"+
		"\u0000\u0189\u018b\u0003&\u0013\u0000\u018a\u018c\u0003\"\u0011\u0000"+
		"\u018b\u018a\u0001\u0000\u0000\u0000\u018b\u018c\u0001\u0000\u0000\u0000"+
		"\u018c\u018e\u0001\u0000\u0000\u0000\u018d\u0186\u0001\u0000\u0000\u0000"+
		"\u018d\u0188\u0001\u0000\u0000\u0000\u018e\u01aa\u0001\u0000\u0000\u0000"+
		"\u018f\u0190\n\u0005\u0000\u0000\u0190\u0193\u0005q\u0000\u0000\u0191"+
		"\u0194\u0003 \u0010\u0000\u0192\u0194\u0005{\u0000\u0000\u0193\u0191\u0001"+
		"\u0000\u0000\u0000\u0193\u0192\u0001\u0000\u0000\u0000\u0194\u01a9\u0001"+
		"\u0000\u0000\u0000\u0195\u0196\n\u0004\u0000\u0000\u0196\u019d\u0005B"+
		"\u0000\u0000\u0197\u019e\u0003 \u0010\u0000\u0198\u0199\u0005v\u0000\u0000"+
		"\u0199\u019a\u0003V+\u0000\u019a\u019b\u0005w\u0000\u0000\u019b\u019e"+
		"\u0001\u0000\u0000\u0000\u019c\u019e\u0003\"\u0011\u0000\u019d\u0197\u0001"+
		"\u0000\u0000\u0000\u019d\u0198\u0001\u0000\u0000\u0000\u019d\u019c\u0001"+
		"\u0000\u0000\u0000\u019e\u01a9\u0001\u0000\u0000\u0000\u019f\u01a0\n\u0003"+
		"\u0000\u0000\u01a0\u01a9\u0003\u0014\n\u0000\u01a1\u01a2\n\u0002\u0000"+
		"\u0000\u01a2\u01a3\u0005v\u0000\u0000\u01a3\u01a4\u0003V+\u0000\u01a4"+
		"\u01a5\u0005w\u0000\u0000\u01a5\u01a9\u0001\u0000\u0000\u0000\u01a6\u01a7"+
		"\n\u0001\u0000\u0000\u01a7\u01a9\u0003\"\u0011\u0000\u01a8\u018f\u0001"+
		"\u0000\u0000\u0000\u01a8\u0195\u0001\u0000\u0000\u0000\u01a8\u019f\u0001"+
		"\u0000\u0000\u0000\u01a8\u01a1\u0001\u0000\u0000\u0000\u01a8\u01a6\u0001"+
		"\u0000\u0000\u0000\u01a9\u01ac\u0001\u0000\u0000\u0000\u01aa\u01a8\u0001"+
		"\u0000\u0000\u0000\u01aa\u01ab\u0001\u0000\u0000\u0000\u01ab\'\u0001\u0000"+
		"\u0000\u0000\u01ac\u01aa\u0001\u0000\u0000\u0000\u01ad\u01b5\u0003&\u0013"+
		"\u0000\u01ae\u01af\u0007\u0004\u0000\u0000\u01af\u01b5\u0003J%\u0000\u01b0"+
		"\u01b1\u0003J%\u0000\u01b1\u01b2\u0004\u0014\u0005\u0000\u01b2\u01b3\u0007"+
		"\u0004\u0000\u0000\u01b3\u01b5\u0001\u0000\u0000\u0000\u01b4\u01ad\u0001"+
		"\u0000\u0000\u0000\u01b4\u01ae\u0001\u0000\u0000\u0000\u01b4\u01b0\u0001"+
		"\u0000\u0000\u0000\u01b5)\u0001\u0000\u0000\u0000\u01b6\u01bb\u0003(\u0014"+
		"\u0000\u01b7\u01b8\u0007\u0005\u0000\u0000\u01b8\u01bb\u0003*\u0015\u0000"+
		"\u01b9\u01bb\u0003R)\u0000\u01ba\u01b6\u0001\u0000\u0000\u0000\u01ba\u01b7"+
		"\u0001\u0000\u0000\u0000\u01ba\u01b9\u0001\u0000\u0000\u0000\u01bb+\u0001"+
		"\u0000\u0000\u0000\u01bc\u01c2\u0003*\u0015\u0000\u01bd\u01be\u0003(\u0014"+
		"\u0000\u01be\u01bf\u0005\\\u0000\u0000\u01bf\u01c0\u0003,\u0016\u0000"+
		"\u01c0\u01c2\u0001\u0000\u0000\u0000\u01c1\u01bc\u0001\u0000\u0000\u0000"+
		"\u01c1\u01bd\u0001\u0000\u0000\u0000\u01c2-\u0001\u0000\u0000\u0000\u01c3"+
		"\u01c4\u0006\u0017\uffff\uffff\u0000\u01c4\u01c5\u0003,\u0016\u0000\u01c5"+
		"\u01cb\u0001\u0000\u0000\u0000\u01c6\u01c7\n\u0002\u0000\u0000\u01c7\u01c8"+
		"\u0007\u0006\u0000\u0000\u01c8\u01ca\u0003,\u0016\u0000\u01c9\u01c6\u0001"+
		"\u0000\u0000\u0000\u01ca\u01cd\u0001\u0000\u0000\u0000\u01cb\u01c9\u0001"+
		"\u0000\u0000\u0000\u01cb\u01cc\u0001\u0000\u0000\u0000\u01cc/\u0001\u0000"+
		"\u0000\u0000\u01cd\u01cb\u0001\u0000\u0000\u0000\u01ce\u01cf\u0006\u0018"+
		"\uffff\uffff\u0000\u01cf\u01d0\u0003.\u0017\u0000\u01d0\u01d6\u0001\u0000"+
		"\u0000\u0000\u01d1\u01d2\n\u0002\u0000\u0000\u01d2\u01d3\u0007\u0007\u0000"+
		"\u0000\u01d3\u01d5\u0003.\u0017\u0000\u01d4\u01d1\u0001\u0000\u0000\u0000"+
		"\u01d5\u01d8\u0001\u0000\u0000\u0000\u01d6\u01d4\u0001\u0000\u0000\u0000"+
		"\u01d6\u01d7\u0001\u0000\u0000\u0000\u01d71\u0001\u0000\u0000\u0000\u01d8"+
		"\u01d6\u0001\u0000\u0000\u0000\u01d9\u01da\u0006\u0019\uffff\uffff\u0000"+
		"\u01da\u01db\u00030\u0018\u0000\u01db\u01e1\u0001\u0000\u0000\u0000\u01dc"+
		"\u01dd\n\u0002\u0000\u0000\u01dd\u01de\u0007\b\u0000\u0000\u01de\u01e0"+
		"\u00030\u0018\u0000\u01df\u01dc\u0001\u0000\u0000\u0000\u01e0\u01e3\u0001"+
		"\u0000\u0000\u0000\u01e1\u01df\u0001\u0000\u0000\u0000\u01e1\u01e2\u0001"+
		"\u0000\u0000\u0000\u01e23\u0001\u0000\u0000\u0000\u01e3\u01e1\u0001\u0000"+
		"\u0000\u0000\u01e4\u01e5\u0006\u001a\uffff\uffff\u0000\u01e5\u01e6\u0003"+
		"2\u0019\u0000\u01e6\u01ec\u0001\u0000\u0000\u0000\u01e7\u01e8\n\u0002"+
		"\u0000\u0000\u01e8\u01e9\u0007\t\u0000\u0000\u01e9\u01eb\u00032\u0019"+
		"\u0000\u01ea\u01e7\u0001\u0000\u0000\u0000\u01eb\u01ee\u0001\u0000\u0000"+
		"\u0000\u01ec\u01ea\u0001\u0000\u0000\u0000\u01ec\u01ed\u0001\u0000\u0000"+
		"\u0000\u01ed5\u0001\u0000\u0000\u0000\u01ee\u01ec\u0001\u0000\u0000\u0000"+
		"\u01ef\u01f0\u0006\u001b\uffff\uffff\u0000\u01f0\u01f1\u00034\u001a\u0000"+
		"\u01f1\u01f7\u0001\u0000\u0000\u0000\u01f2\u01f3\n\u0002\u0000\u0000\u01f3"+
		"\u01f4\u0007\n\u0000\u0000\u01f4\u01f6\u00034\u001a\u0000\u01f5\u01f2"+
		"\u0001\u0000\u0000\u0000\u01f6\u01f9\u0001\u0000\u0000\u0000\u01f7\u01f5"+
		"\u0001\u0000\u0000\u0000\u01f7\u01f8\u0001\u0000\u0000\u0000\u01f87\u0001"+
		"\u0000\u0000\u0000\u01f9\u01f7\u0001\u0000\u0000\u0000\u01fa\u01fb\u0006"+
		"\u001c\uffff\uffff\u0000\u01fb\u01fc\u00036\u001b\u0000\u01fc\u0202\u0001"+
		"\u0000\u0000\u0000\u01fd\u01fe\n\u0002\u0000\u0000\u01fe\u01ff\u0005j"+
		"\u0000\u0000\u01ff\u0201\u00036\u001b\u0000\u0200\u01fd\u0001\u0000\u0000"+
		"\u0000\u0201\u0204\u0001\u0000\u0000\u0000\u0202\u0200\u0001\u0000\u0000"+
		"\u0000\u0202\u0203\u0001\u0000\u0000\u0000\u02039\u0001\u0000\u0000\u0000"+
		"\u0204\u0202\u0001\u0000\u0000\u0000\u0205\u0206\u0006\u001d\uffff\uffff"+
		"\u0000\u0206\u0207\u00038\u001c\u0000\u0207\u020d\u0001\u0000\u0000\u0000"+
		"\u0208\u0209\n\u0002\u0000\u0000\u0209\u020a\u0005l\u0000\u0000\u020a"+
		"\u020c\u00038\u001c\u0000\u020b\u0208\u0001\u0000\u0000\u0000\u020c\u020f"+
		"\u0001\u0000\u0000\u0000\u020d\u020b\u0001\u0000\u0000\u0000\u020d\u020e"+
		"\u0001\u0000\u0000\u0000\u020e;\u0001\u0000\u0000\u0000\u020f\u020d\u0001"+
		"\u0000\u0000\u0000\u0210\u0211\u0006\u001e\uffff\uffff\u0000\u0211\u0212"+
		"\u0003:\u001d\u0000\u0212\u0218\u0001\u0000\u0000\u0000\u0213\u0214\n"+
		"\u0002\u0000\u0000\u0214\u0215\u0005k\u0000\u0000\u0215\u0217\u0003:\u001d"+
		"\u0000\u0216\u0213\u0001\u0000\u0000\u0000\u0217\u021a\u0001\u0000\u0000"+
		"\u0000\u0218\u0216\u0001\u0000\u0000\u0000\u0218\u0219\u0001\u0000\u0000"+
		"\u0000\u0219=\u0001\u0000\u0000\u0000\u021a\u0218\u0001\u0000\u0000\u0000"+
		"\u021b\u021c\u0006\u001f\uffff\uffff\u0000\u021c\u021d\u0003<\u001e\u0000"+
		"\u021d\u0223\u0001\u0000\u0000\u0000\u021e\u021f\n\u0002\u0000\u0000\u021f"+
		"\u0220\u0005_\u0000\u0000\u0220\u0222\u0003<\u001e\u0000\u0221\u021e\u0001"+
		"\u0000\u0000\u0000\u0222\u0225\u0001\u0000\u0000\u0000\u0223\u0221\u0001"+
		"\u0000\u0000\u0000\u0223\u0224\u0001\u0000\u0000\u0000\u0224?\u0001\u0000"+
		"\u0000\u0000\u0225\u0223\u0001\u0000\u0000\u0000\u0226\u0227\u0006 \uffff"+
		"\uffff\u0000\u0227\u0228\u0003>\u001f\u0000\u0228\u022e\u0001\u0000\u0000"+
		"\u0000\u0229\u022a\n\u0002\u0000\u0000\u022a\u022b\u0005`\u0000\u0000"+
		"\u022b\u022d\u0003>\u001f\u0000\u022c\u0229\u0001\u0000\u0000\u0000\u022d"+
		"\u0230\u0001\u0000\u0000\u0000\u022e\u022c\u0001\u0000\u0000\u0000\u022e"+
		"\u022f\u0001\u0000\u0000\u0000\u022fA\u0001\u0000\u0000\u0000\u0230\u022e"+
		"\u0001\u0000\u0000\u0000\u0231\u0234\u0003<\u001e\u0000\u0232\u0233\u0005"+
		"a\u0000\u0000\u0233\u0235\u0003<\u001e\u0000\u0234\u0232\u0001\u0000\u0000"+
		"\u0000\u0235\u0236\u0001\u0000\u0000\u0000\u0236\u0234\u0001\u0000\u0000"+
		"\u0000\u0236\u0237\u0001\u0000\u0000\u0000\u0237C\u0001\u0000\u0000\u0000"+
		"\u0238\u023b\u0003B!\u0000\u0239\u023b\u0003@ \u0000\u023a\u0238\u0001"+
		"\u0000\u0000\u0000\u023a\u0239\u0001\u0000\u0000\u0000\u023bE\u0001\u0000"+
		"\u0000\u0000\u023c\u023d\u0003&\u0013\u0000\u023dG\u0001\u0000\u0000\u0000"+
		"\u023e\u0252\u0003\u0012\t\u0000\u023f\u0240\u0005r\u0000\u0000\u0240"+
		"\u0241\u0003H$\u0000\u0241\u0242\u0005s\u0000\u0000\u0242\u0252\u0001"+
		"\u0000\u0000\u0000\u0243\u024d\u0003&\u0013\u0000\u0244\u0247\u0005q\u0000"+
		"\u0000\u0245\u0248\u0003 \u0010\u0000\u0246\u0248\u0005{\u0000\u0000\u0247"+
		"\u0245\u0001\u0000\u0000\u0000\u0247\u0246\u0001\u0000\u0000\u0000\u0248"+
		"\u024e\u0001\u0000\u0000\u0000\u0249\u024a\u0005v\u0000\u0000\u024a\u024b"+
		"\u0003V+\u0000\u024b\u024c\u0005w\u0000\u0000\u024c\u024e\u0001\u0000"+
		"\u0000\u0000\u024d\u0244\u0001\u0000\u0000\u0000\u024d\u0249\u0001\u0000"+
		"\u0000\u0000\u024e\u024f\u0001\u0000\u0000\u0000\u024f\u0250\u0006$\uffff"+
		"\uffff\u0000\u0250\u0252\u0001\u0000\u0000\u0000\u0251\u023e\u0001\u0000"+
		"\u0000\u0000\u0251\u023f\u0001\u0000\u0000\u0000\u0251\u0243\u0001\u0000"+
		"\u0000\u0000\u0252I\u0001\u0000\u0000\u0000\u0253\u0254\u0003H$\u0000"+
		"\u0254K\u0001\u0000\u0000\u0000\u0255\u025b\u0003D\"\u0000\u0256\u0257"+
		"\u0005o\u0000\u0000\u0257\u0258\u0003N\'\u0000\u0258\u0259\u0005p\u0000"+
		"\u0000\u0259\u025a\u0003N\'\u0000\u025a\u025c\u0001\u0000\u0000\u0000"+
		"\u025b\u0256\u0001\u0000\u0000\u0000\u025b\u025c\u0001\u0000\u0000\u0000"+
		"\u025cM\u0001\u0000\u0000\u0000\u025d\u0269\u0003\u008eG\u0000\u025e\u025f"+
		"\u0003H$\u0000\u025f\u0260\u0003P(\u0000\u0260\u0261\u0003N\'\u0000\u0261"+
		"\u0269\u0001\u0000\u0000\u0000\u0262\u0263\u0003\n\u0005\u0000\u0263\u0264"+
		"\u0005b\u0000\u0000\u0264\u0265\u0003N\'\u0000\u0265\u0269\u0001\u0000"+
		"\u0000\u0000\u0266\u0269\u0003L&\u0000\u0267\u0269\u0003T*\u0000\u0268"+
		"\u025d\u0001\u0000\u0000\u0000\u0268\u025e\u0001\u0000\u0000\u0000\u0268"+
		"\u0262\u0001\u0000\u0000\u0000\u0268\u0266\u0001\u0000\u0000\u0000\u0268"+
		"\u0267\u0001\u0000\u0000\u0000\u0269O\u0001\u0000\u0000\u0000\u026a\u026b"+
		"\u0007\u000b\u0000\u0000\u026bQ\u0001\u0000\u0000\u0000\u026c\u026d\u0005"+
		"\u0015\u0000\u0000\u026d\u026e\u0006)\uffff\uffff\u0000\u026e\u026f\u0003"+
		"*\u0015\u0000\u026fS\u0001\u0000\u0000\u0000\u0270\u0271\u0005\u0016\u0000"+
		"\u0000\u0271\u0277\u0006*\uffff\uffff\u0000\u0272\u0274\u0004*\u0010\u0000"+
		"\u0273\u0275\u0005g\u0000\u0000\u0274\u0273\u0001\u0000\u0000\u0000\u0274"+
		"\u0275\u0001\u0000\u0000\u0000\u0275\u0276\u0001\u0000\u0000\u0000\u0276"+
		"\u0278\u0003N\'\u0000\u0277\u0272\u0001\u0000\u0000\u0000\u0277\u0278"+
		"\u0001\u0000\u0000\u0000\u0278U\u0001\u0000\u0000\u0000\u0279\u027e\u0003"+
		"N\'\u0000\u027a\u027b\u0005y\u0000\u0000\u027b\u027d\u0003N\'\u0000\u027c"+
		"\u027a\u0001\u0000\u0000\u0000\u027d\u0280\u0001\u0000\u0000\u0000\u027e"+
		"\u027c\u0001\u0000\u0000\u0000\u027e\u027f\u0001\u0000\u0000\u0000\u027f"+
		"W\u0001\u0000\u0000\u0000\u0280\u027e\u0001\u0000\u0000\u0000\u0281\u029e"+
		"\u0003Z-\u0000\u0282\u0283\u0006,\uffff\uffff\u0000\u0283\u0284\u0003"+
		"\u0002\u0001\u0000\u0284\u0285\u0003\\.\u0000\u0285\u029e\u0001\u0000"+
		"\u0000\u0000\u0286\u0287\u0006,\uffff\uffff\u0000\u0287\u029e\u0003\u0090"+
		"H\u0000\u0288\u029e\u0003~?\u0000\u0289\u028a\u0005!\u0000\u0000\u028a"+
		"\u028b\u0004,\u0011\u0000\u028b\u028c\u0003V+\u0000\u028c\u028d\u0003"+
		"\\.\u0000\u028d\u029e\u0001\u0000\u0000\u0000\u028e\u028f\u0005,\u0000"+
		"\u0000\u028f\u029e\u0003\\.\u0000\u0290\u029e\u0003\u0080@\u0000\u0291"+
		"\u029e\u0003\u008aE\u0000\u0292\u029e\u0003b1\u0000\u0293\u029e\u0003"+
		"d2\u0000\u0294\u029e\u0003j5\u0000\u0295\u029e\u0003p8\u0000\u0296\u029e"+
		"\u0003t:\u0000\u0297\u029e\u0003v;\u0000\u0298\u029e\u0003x<\u0000\u0299"+
		"\u029e\u0003z=\u0000\u029a\u029e\u0003|>\u0000\u029b\u029e\u0003^/\u0000"+
		"\u029c\u029e\u0003`0\u0000\u029d\u0281\u0001\u0000\u0000\u0000\u029d\u0282"+
		"\u0001\u0000\u0000\u0000\u029d\u0286\u0001\u0000\u0000\u0000\u029d\u0288"+
		"\u0001\u0000\u0000\u0000\u029d\u0289\u0001\u0000\u0000\u0000\u029d\u028e"+
		"\u0001\u0000\u0000\u0000\u029d\u0290\u0001\u0000\u0000\u0000\u029d\u0291"+
		"\u0001\u0000\u0000\u0000\u029d\u0292\u0001\u0000\u0000\u0000\u029d\u0293"+
		"\u0001\u0000\u0000\u0000\u029d\u0294\u0001\u0000\u0000\u0000\u029d\u0295"+
		"\u0001\u0000\u0000\u0000\u029d\u0296\u0001\u0000\u0000\u0000\u029d\u0297"+
		"\u0001\u0000\u0000\u0000\u029d\u0298\u0001\u0000\u0000\u0000\u029d\u0299"+
		"\u0001\u0000\u0000\u0000\u029d\u029a\u0001\u0000\u0000\u0000\u029d\u029b"+
		"\u0001\u0000\u0000\u0000\u029d\u029c\u0001\u0000\u0000\u0000\u029eY\u0001"+
		"\u0000\u0000\u0000\u029f\u02a3\u0005t\u0000\u0000\u02a0\u02a2\u0003X,"+
		"\u0000\u02a1\u02a0\u0001\u0000\u0000\u0000\u02a2\u02a5\u0001\u0000\u0000"+
		"\u0000\u02a3\u02a1\u0001\u0000\u0000\u0000\u02a3\u02a4\u0001\u0000\u0000"+
		"\u0000\u02a4\u02a6\u0001\u0000\u0000\u0000\u02a5\u02a3\u0001\u0000\u0000"+
		"\u0000\u02a6\u02a7\u0005u\u0000\u0000\u02a7[\u0001\u0000\u0000\u0000\u02a8"+
		"\u02ab\u0005x\u0000\u0000\u02a9\u02ab\u0004.\u0012\u0000\u02aa\u02a8\u0001"+
		"\u0000\u0000\u0000\u02aa\u02a9\u0001\u0000\u0000\u0000\u02ab]\u0001\u0000"+
		"\u0000\u0000\u02ac\u02ad\u0005x\u0000\u0000\u02ad_\u0001\u0000\u0000\u0000"+
		"\u02ae\u02af\u00040\u0013\u0000\u02af\u02b0\u0003V+\u0000\u02b0\u02b1"+
		"\u0003\\.\u0000\u02b1a\u0001\u0000\u0000\u0000\u02b2\u02b3\u0005\b\u0000"+
		"\u0000\u02b3\u02b4\u0005r\u0000\u0000\u02b4\u02b5\u0003V+\u0000\u02b5"+
		"\u02b6\u0005s\u0000\u0000\u02b6\u02b9\u0003X,\u0000\u02b7\u02b8\u0005"+
		"\t\u0000\u0000\u02b8\u02ba\u0003X,\u0000\u02b9\u02b7\u0001\u0000\u0000"+
		"\u0000\u02b9\u02ba\u0001\u0000\u0000\u0000\u02bac\u0001\u0000\u0000\u0000"+
		"\u02bb\u02bc\u0005\u0010\u0000\u0000\u02bc\u02bd\u0005r\u0000\u0000\u02bd"+
		"\u02be\u0003V+\u0000\u02be\u02bf\u0005s\u0000\u0000\u02bf\u02c3\u0005"+
		"t\u0000\u0000\u02c0\u02c2\u0003f3\u0000\u02c1\u02c0\u0001\u0000\u0000"+
		"\u0000\u02c2\u02c5\u0001\u0000\u0000\u0000\u02c3\u02c1\u0001\u0000\u0000"+
		"\u0000\u02c3\u02c4\u0001\u0000\u0000\u0000\u02c4\u02cd\u0001\u0000\u0000"+
		"\u0000\u02c5\u02c3\u0001\u0000\u0000\u0000\u02c6\u02ca\u0003h4\u0000\u02c7"+
		"\u02c9\u0003f3\u0000\u02c8\u02c7\u0001\u0000\u0000\u0000\u02c9\u02cc\u0001"+
		"\u0000\u0000\u0000\u02ca\u02c8\u0001\u0000\u0000\u0000\u02ca\u02cb\u0001"+
		"\u0000\u0000\u0000\u02cb\u02ce\u0001\u0000\u0000\u0000\u02cc\u02ca\u0001"+
		"\u0000\u0000\u0000\u02cd\u02c6\u0001\u0000\u0000\u0000\u02cd\u02ce\u0001"+
		"\u0000\u0000\u0000\u02ce\u02cf\u0001\u0000\u0000\u0000\u02cf\u02d0\u0005"+
		"u\u0000\u0000\u02d0e\u0001\u0000\u0000\u0000\u02d1\u02d2\u0005\u0011\u0000"+
		"\u0000\u02d2\u02d3\u0003V+\u0000\u02d3\u02d7\u0005p\u0000\u0000\u02d4"+
		"\u02d6\u0003X,\u0000\u02d5\u02d4\u0001\u0000\u0000\u0000\u02d6\u02d9\u0001"+
		"\u0000\u0000\u0000\u02d7\u02d5\u0001\u0000\u0000\u0000\u02d7\u02d8\u0001"+
		"\u0000\u0000\u0000\u02d8g\u0001\u0000\u0000\u0000\u02d9\u02d7\u0001\u0000"+
		"\u0000\u0000\u02da\u02db\u0005\u0012\u0000\u0000\u02db\u02df\u0005p\u0000"+
		"\u0000\u02dc\u02de\u0003X,\u0000\u02dd\u02dc\u0001\u0000\u0000\u0000\u02de"+
		"\u02e1\u0001\u0000\u0000\u0000\u02df\u02dd\u0001\u0000\u0000\u0000\u02df"+
		"\u02e0\u0001\u0000\u0000\u0000\u02e0i\u0001\u0000\u0000\u0000\u02e1\u02df"+
		"\u0001\u0000\u0000\u0000\u02e2\u02e3\u0005\u001e\u0000\u0000\u02e3\u02e9"+
		"\u0003Z-\u0000\u02e4\u02e6\u0003l6\u0000\u02e5\u02e7\u0003n7\u0000\u02e6"+
		"\u02e5\u0001\u0000\u0000\u0000\u02e6\u02e7\u0001\u0000\u0000\u0000\u02e7"+
		"\u02ea\u0001\u0000\u0000\u0000\u02e8\u02ea\u0003n7\u0000\u02e9\u02e4\u0001"+
		"\u0000\u0000\u0000\u02e9\u02e8\u0001\u0000\u0000\u0000\u02eak\u0001\u0000"+
		"\u0000\u0000\u02eb\u02f0\u0005\u001f\u0000\u0000\u02ec\u02ed\u0005r\u0000"+
		"\u0000\u02ed\u02ee\u0003\b\u0004\u0000\u02ee\u02ef\u0005s\u0000\u0000"+
		"\u02ef\u02f1\u0001\u0000\u0000\u0000\u02f0\u02ec\u0001\u0000\u0000\u0000"+
		"\u02f0\u02f1\u0001\u0000\u0000\u0000\u02f1\u02f2\u0001\u0000\u0000\u0000"+
		"\u02f2\u02f3\u0003Z-\u0000\u02f3m\u0001\u0000\u0000\u0000\u02f4\u02f5"+
		"\u0005 \u0000\u0000\u02f5\u02f6\u0003Z-\u0000\u02f6o\u0001\u0000\u0000"+
		"\u0000\u02f7\u02f8\u0005\n\u0000\u0000\u02f8\u02fa\u0005r\u0000\u0000"+
		"\u02f9\u02fb\u0003r9\u0000\u02fa\u02f9\u0001\u0000\u0000\u0000\u02fa\u02fb"+
		"\u0001\u0000\u0000\u0000\u02fb\u02fc\u0001\u0000\u0000\u0000\u02fc\u02fe"+
		"\u0005x\u0000\u0000\u02fd\u02ff\u0003V+\u0000\u02fe\u02fd\u0001\u0000"+
		"\u0000\u0000\u02fe\u02ff\u0001\u0000\u0000\u0000\u02ff\u0300\u0001\u0000"+
		"\u0000\u0000\u0300\u0302\u0005x\u0000\u0000\u0301\u0303\u0003V+\u0000"+
		"\u0302\u0301\u0001\u0000\u0000\u0000\u0302\u0303\u0001\u0000\u0000\u0000"+
		"\u0303\u0304\u0001\u0000\u0000\u0000\u0304\u0305\u0005s\u0000\u0000\u0305"+
		"\u0306\u0003X,\u0000\u0306q\u0001\u0000\u0000\u0000\u0307\u030a\u0003"+
		"\u0002\u0001\u0000\u0308\u030a\u0003V+\u0000\u0309\u0307\u0001\u0000\u0000"+
		"\u0000\u0309\u0308\u0001\u0000\u0000\u0000\u030as\u0001\u0000\u0000\u0000"+
		"\u030b\u030c\u0005\u000b\u0000\u0000\u030c\u030d\u0005r\u0000\u0000\u030d"+
		"\u030e\u0003V+\u0000\u030e\u030f\u0005s\u0000\u0000\u030f\u0310\u0003"+
		"X,\u0000\u0310u\u0001\u0000\u0000\u0000\u0311\u0312\u0005\f\u0000\u0000"+
		"\u0312\u0313\u0003X,\u0000\u0313\u0314\u0005\u000b\u0000\u0000\u0314\u0315"+
		"\u0005r\u0000\u0000\u0315\u0316\u0003V+\u0000\u0316\u0317\u0005s\u0000"+
		"\u0000\u0317\u0318\u0003\\.\u0000\u0318w\u0001\u0000\u0000\u0000\u0319"+
		"\u031a\u0005\u000f\u0000\u0000\u031a\u031d\u0006<\uffff\uffff\u0000\u031b"+
		"\u031c\u0004<\u0014\u0000\u031c\u031e\u0003V+\u0000\u031d\u031b\u0001"+
		"\u0000\u0000\u0000\u031d\u031e\u0001\u0000\u0000\u0000\u031e\u031f\u0001"+
		"\u0000\u0000\u0000\u031f\u0320\u0003\\.\u0000\u0320y\u0001\u0000\u0000"+
		"\u0000\u0321\u0324\u0005\r\u0000\u0000\u0322\u0323\u0004=\u0015\u0000"+
		"\u0323\u0325\u0003\u0012\t\u0000\u0324\u0322\u0001\u0000\u0000\u0000\u0324"+
		"\u0325\u0001\u0000\u0000\u0000\u0325\u0326\u0001\u0000\u0000\u0000\u0326"+
		"\u0327\u0006=\uffff\uffff\u0000\u0327\u0328\u0003\\.\u0000\u0328{\u0001"+
		"\u0000\u0000\u0000\u0329\u032c\u0005\u000e\u0000\u0000\u032a\u032b\u0004"+
		">\u0016\u0000\u032b\u032d\u0003\u0012\t\u0000\u032c\u032a\u0001\u0000"+
		"\u0000\u0000\u032c\u032d\u0001\u0000\u0000\u0000\u032d\u032e\u0001\u0000"+
		"\u0000\u0000\u032e\u032f\u0006>\uffff\uffff\u0000\u032f\u0330\u0003\\"+
		".\u0000\u0330}\u0001\u0000\u0000\u0000\u0331\u0332\u0003\u0012\t\u0000"+
		"\u0332\u0333\u0005p\u0000\u0000\u0333\u0334\u0003X,\u0000\u0334\u007f"+
		"\u0001\u0000\u0000\u0000\u0335\u0336\u0005\n\u0000\u0000\u0336\u0337\u0005"+
		"r\u0000\u0000\u0337\u033c\u0003\u0082A\u0000\u0338\u0339\u0005&\u0000"+
		"\u0000\u0339\u033d\u0003N\'\u0000\u033a\u033b\u0005+\u0000\u0000\u033b"+
		"\u033d\u0003V+\u0000\u033c\u0338\u0001\u0000\u0000\u0000\u033c\u033a\u0001"+
		"\u0000\u0000\u0000\u033d\u033e\u0001\u0000\u0000\u0000\u033e\u033f\u0005"+
		"s\u0000\u0000\u033f\u0340\u0003X,\u0000\u0340\u034c\u0001\u0000\u0000"+
		"\u0000\u0341\u0342\u0005\n\u0000\u0000\u0342\u0343\u0005\u0015\u0000\u0000"+
		"\u0343\u0344\u0006@\uffff\uffff\u0000\u0344\u0345\u0005r\u0000\u0000\u0345"+
		"\u0346\u0003\u0082A\u0000\u0346\u0347\u0005&\u0000\u0000\u0347\u0348\u0003"+
		"N\'\u0000\u0348\u0349\u0005s\u0000\u0000\u0349\u034a\u0003X,\u0000\u034a"+
		"\u034c\u0001\u0000\u0000\u0000\u034b\u0335\u0001\u0000\u0000\u0000\u034b"+
		"\u0341\u0001\u0000\u0000\u0000\u034c\u0081\u0001\u0000\u0000\u0000\u034d"+
		"\u034e\u0007\f\u0000\u0000\u034e\u0352\u0003\b\u0004\u0000\u034f\u0352"+
		"\u0003H$\u0000\u0350\u0352\u0003\n\u0005\u0000\u0351\u034d\u0001\u0000"+
		"\u0000\u0000\u0351\u034f\u0001\u0000\u0000\u0000\u0351\u0350\u0001\u0000"+
		"\u0000\u0000\u0352\u0083\u0001\u0000\u0000\u0000\u0353\u0362\u0005r\u0000"+
		"\u0000\u0354\u0359\u0003\u0086C\u0000\u0355\u0356\u0005y\u0000\u0000\u0356"+
		"\u0358\u0003\u0086C\u0000\u0357\u0355\u0001\u0000\u0000\u0000\u0358\u035b"+
		"\u0001\u0000\u0000\u0000\u0359\u0357\u0001\u0000\u0000\u0000\u0359\u035a"+
		"\u0001\u0000\u0000\u0000\u035a\u035f\u0001\u0000\u0000\u0000\u035b\u0359"+
		"\u0001\u0000\u0000\u0000\u035c\u035d\u0005y\u0000\u0000\u035d\u0360\u0003"+
		"\u0088D\u0000\u035e\u0360\u0005y\u0000\u0000\u035f\u035c\u0001\u0000\u0000"+
		"\u0000\u035f\u035e\u0001\u0000\u0000\u0000\u035f\u0360\u0001\u0000\u0000"+
		"\u0000\u0360\u0363\u0001\u0000\u0000\u0000\u0361\u0363\u0003\u0088D\u0000"+
		"\u0362\u0354\u0001\u0000\u0000\u0000\u0362\u0361\u0001\u0000\u0000\u0000"+
		"\u0362\u0363\u0001\u0000\u0000\u0000\u0363\u0364\u0001\u0000\u0000\u0000"+
		"\u0364\u0365\u0005s\u0000\u0000\u0365\u0085\u0001\u0000\u0000\u0000\u0366"+
		"\u0369\u0003\b\u0004\u0000\u0367\u0368\u0005b\u0000\u0000\u0368\u036a"+
		"\u0003N\'\u0000\u0369\u0367\u0001\u0000\u0000\u0000\u0369\u036a\u0001"+
		"\u0000\u0000\u0000\u036a\u0087\u0001\u0000\u0000\u0000\u036b\u036c\u0005"+
		"A\u0000\u0000\u036c\u036d\u0003\b\u0004\u0000\u036d\u0089\u0001\u0000"+
		"\u0000\u0000\u036e\u036f\u0005\u0014\u0000\u0000\u036f\u0371\u0004E\u0017"+
		"\u0000\u0370\u036e\u0001\u0000\u0000\u0000\u0370\u0371\u0001\u0000\u0000"+
		"\u0000\u0371\u0372\u0001\u0000\u0000\u0000\u0372\u0374\u0005\u0013\u0000"+
		"\u0000\u0373\u0375\u0005g\u0000\u0000\u0374\u0373\u0001\u0000\u0000\u0000"+
		"\u0374\u0375\u0001\u0000\u0000\u0000\u0375\u0376\u0001\u0000\u0000\u0000"+
		"\u0376\u0377\u0003\u0012\t\u0000\u0377\u0378\u0003\u0084B\u0000\u0378"+
		"\u0379\u0003Z-\u0000\u0379\u008b\u0001\u0000\u0000\u0000\u037a\u037b\u0005"+
		"\u0014\u0000\u0000\u037b\u037d\u0004F\u0018\u0000\u037c\u037a\u0001\u0000"+
		"\u0000\u0000\u037c\u037d\u0001\u0000\u0000\u0000\u037d\u037e\u0001\u0000"+
		"\u0000\u0000\u037e\u0380\u0005\u0013\u0000\u0000\u037f\u0381\u0005g\u0000"+
		"\u0000\u0380\u037f\u0001\u0000\u0000\u0000\u0380\u0381\u0001\u0000\u0000"+
		"\u0000\u0381\u0383\u0001\u0000\u0000\u0000\u0382\u0384\u0003\u0012\t\u0000"+
		"\u0383\u0382\u0001\u0000\u0000\u0000\u0383\u0384\u0001\u0000\u0000\u0000"+
		"\u0384\u0385\u0001\u0000\u0000\u0000\u0385\u0386\u0003\u0084B\u0000\u0386"+
		"\u0387\u0003Z-\u0000\u0387\u008d\u0001\u0000\u0000\u0000\u0388\u0389\u0005"+
		"\u0014\u0000\u0000\u0389\u038b\u0004G\u0019\u0000\u038a\u0388\u0001\u0000"+
		"\u0000\u0000\u038a\u038b\u0001\u0000\u0000\u0000\u038b\u038e\u0001\u0000"+
		"\u0000\u0000\u038c\u038f\u0003\u0012\t\u0000\u038d\u038f\u0003\u0084B"+
		"\u0000\u038e\u038c\u0001\u0000\u0000\u0000\u038e\u038d\u0001\u0000\u0000"+
		"\u0000\u038f\u0390\u0001\u0000\u0000\u0000\u0390\u0391\u0004G\u001a\u0000"+
		"\u0391\u0395\u0005Y\u0000\u0000\u0392\u0396\u0003Z-\u0000\u0393\u0394"+
		"\u0004G\u001b\u0000\u0394\u0396\u0003N\'\u0000\u0395\u0392\u0001\u0000"+
		"\u0000\u0000\u0395\u0393\u0001\u0000\u0000\u0000\u0396\u008f\u0001\u0000"+
		"\u0000\u0000\u0397\u0398\u0005\u0017\u0000\u0000\u0398\u0399\u0003\u0012"+
		"\t\u0000\u0399\u039a\u0003\u0094J\u0000\u039a\u0091\u0001\u0000\u0000"+
		"\u0000\u039b\u039d\u0005\u0017\u0000\u0000\u039c\u039e\u0003\u0012\t\u0000"+
		"\u039d\u039c\u0001\u0000\u0000\u0000\u039d\u039e\u0001\u0000\u0000\u0000"+
		"\u039e\u039f\u0001\u0000\u0000\u0000\u039f\u03a0\u0003\u0094J\u0000\u03a0"+
		"\u0093\u0001\u0000\u0000\u0000\u03a1\u03a2\u0005\u0018\u0000\u0000\u03a2"+
		"\u03a4\u0003&\u0013\u0000\u03a3\u03a1\u0001\u0000\u0000\u0000\u03a3\u03a4"+
		"\u0001\u0000\u0000\u0000\u03a4\u03a5\u0001\u0000\u0000\u0000\u03a5\u03a9"+
		"\u0005t\u0000\u0000\u03a6\u03a8\u0003\u0096K\u0000\u03a7\u03a6\u0001\u0000"+
		"\u0000\u0000\u03a8\u03ab\u0001\u0000\u0000\u0000\u03a9\u03a7\u0001\u0000"+
		"\u0000\u0000\u03a9\u03aa\u0001\u0000\u0000\u0000\u03aa\u03ac\u0001\u0000"+
		"\u0000\u0000\u03ab\u03a9\u0001\u0000\u0000\u0000\u03ac\u03ad\u0005u\u0000"+
		"\u0000\u03ad\u0095\u0001\u0000\u0000\u0000\u03ae\u03b9\u0005x\u0000\u0000"+
		"\u03af\u03b0\u0005\u001d\u0000\u0000\u03b0\u03b9\u0003Z-\u0000\u03b1\u03b3"+
		"\u0005\u001d\u0000\u0000\u03b2\u03b1\u0001\u0000\u0000\u0000\u03b2\u03b3"+
		"\u0001\u0000\u0000\u0000\u03b3\u03b6\u0001\u0000\u0000\u0000\u03b4\u03b7"+
		"\u0003\u009aM\u0000\u03b5\u03b7\u0003\u0098L\u0000\u03b6\u03b4\u0001\u0000"+
		"\u0000\u0000\u03b6\u03b5\u0001\u0000\u0000\u0000\u03b7\u03b9\u0001\u0000"+
		"\u0000\u0000\u03b8\u03ae\u0001\u0000\u0000\u0000\u03b8\u03af\u0001\u0000"+
		"\u0000\u0000\u03b8\u03b2\u0001\u0000\u0000\u0000\u03b9\u0097\u0001\u0000"+
		"\u0000\u0000\u03ba\u03bd\u0003\u001c\u000e\u0000\u03bb\u03bd\u0005{\u0000"+
		"\u0000\u03bc\u03ba\u0001\u0000\u0000\u0000\u03bc\u03bb\u0001\u0000\u0000"+
		"\u0000\u03bd\u03c0\u0001\u0000\u0000\u0000\u03be\u03bf\u0005b\u0000\u0000"+
		"\u03bf\u03c1\u0003N\'\u0000\u03c0\u03be\u0001\u0000\u0000\u0000\u03c0"+
		"\u03c1\u0001\u0000\u0000\u0000\u03c1\u03c2\u0001\u0000\u0000\u0000\u03c2"+
		"\u03c3\u0003\\.\u0000\u03c3\u0099\u0001\u0000\u0000\u0000\u03c4\u03c5"+
		"\u0005\u0014\u0000\u0000\u03c5\u03c7\u0004M\u001c\u0000\u03c6\u03c4\u0001"+
		"\u0000\u0000\u0000\u03c6\u03c7\u0001\u0000\u0000\u0000\u03c7\u03c9\u0001"+
		"\u0000\u0000\u0000\u03c8\u03ca\u0005g\u0000\u0000\u03c9\u03c8\u0001\u0000"+
		"\u0000\u0000\u03c9\u03ca\u0001\u0000\u0000\u0000\u03ca\u03cb\u0001\u0000"+
		"\u0000\u0000\u03cb\u03cc\u0003\u009cN\u0000\u03cc\u03cd\u0003\u0084B\u0000"+
		"\u03cd\u03ce\u0003Z-\u0000\u03ce\u03df\u0001\u0000\u0000\u0000\u03cf\u03d0"+
		"\u0004M\u001d\u0000\u03d0\u03d1\u0005z\u0000\u0000\u03d1\u03d2\u0003\u009c"+
		"N\u0000\u03d2\u03d3\u0005r\u0000\u0000\u03d3\u03d4\u0005s\u0000\u0000"+
		"\u03d4\u03d5\u0003Z-\u0000\u03d5\u03df\u0001\u0000\u0000\u0000\u03d6\u03d7"+
		"\u0004M\u001e\u0000\u03d7\u03d8\u0005z\u0000\u0000\u03d8\u03d9\u0003\u009c"+
		"N\u0000\u03d9\u03da\u0005r\u0000\u0000\u03da\u03db\u0003\u0086C\u0000"+
		"\u03db\u03dc\u0005s\u0000\u0000\u03dc\u03dd\u0003Z-\u0000\u03dd\u03df"+
		"\u0001\u0000\u0000\u0000\u03de\u03c6\u0001\u0000\u0000\u0000\u03de\u03cf"+
		"\u0001\u0000\u0000\u0000\u03de\u03d6\u0001\u0000\u0000\u0000\u03df\u009b"+
		"\u0001\u0000\u0000\u0000\u03e0\u03e3\u0003\u001c\u000e\u0000\u03e1\u03e3"+
		"\u0005{\u0000\u0000\u03e2\u03e0\u0001\u0000\u0000\u0000\u03e2\u03e1\u0001"+
		"\u0000\u0000\u0000\u03e3\u009d\u0001\u0000\u0000\u0000\u03e4\u03ea\u0005"+
		"\"\u0000\u0000\u03e5\u03eb\u0003\u00a0P\u0000\u03e6\u03e7\u0003\u00a2"+
		"Q\u0000\u03e7\u03e8\u0005$\u0000\u0000\u03e8\u03e9\u0003\u00a0P\u0000"+
		"\u03e9\u03eb\u0001\u0000\u0000\u0000\u03ea\u03e5\u0001\u0000\u0000\u0000"+
		"\u03ea\u03e6\u0001\u0000\u0000\u0000\u03eb\u03ec\u0001\u0000\u0000\u0000"+
		"\u03ec\u03ed\u0003\\.\u0000\u03ed\u009f\u0001\u0000\u0000\u0000\u03ee"+
		"\u03ef\u0007\r\u0000\u0000\u03ef\u00a1\u0001\u0000\u0000\u0000\u03f0\u03f3"+
		"\u0003\u0012\t\u0000\u03f1\u03f2\u0005y\u0000\u0000\u03f2\u03f4\u0003"+
		"\u00a4R\u0000\u03f3\u03f1\u0001\u0000\u0000\u0000\u03f3\u03f4\u0001\u0000"+
		"\u0000\u0000\u03f4\u03f7\u0001\u0000\u0000\u0000\u03f5\u03f7\u0003\u00a4"+
		"R\u0000\u03f6\u03f0\u0001\u0000\u0000\u0000\u03f6\u03f5\u0001\u0000\u0000"+
		"\u0000\u03f7\u00a3\u0001\u0000\u0000\u0000\u03f8\u03f9\u0005g\u0000\u0000"+
		"\u03f9\u03fa\u0005%\u0000\u0000\u03fa\u040b\u0003\u0012\t\u0000\u03fb"+
		"\u0407\u0005t\u0000\u0000\u03fc\u0401\u0003\u00a6S\u0000\u03fd\u03fe\u0005"+
		"y\u0000\u0000\u03fe\u0400\u0003\u00a6S\u0000\u03ff\u03fd\u0001\u0000\u0000"+
		"\u0000\u0400\u0403\u0001\u0000\u0000\u0000\u0401\u03ff\u0001\u0000\u0000"+
		"\u0000\u0401\u0402\u0001\u0000\u0000\u0000\u0402\u0405\u0001\u0000\u0000"+
		"\u0000\u0403\u0401\u0001\u0000\u0000\u0000\u0404\u0406\u0005y\u0000\u0000"+
		"\u0405\u0404\u0001\u0000\u0000\u0000\u0405\u0406\u0001\u0000\u0000\u0000"+
		"\u0406\u0408\u0001\u0000\u0000\u0000\u0407\u03fc\u0001\u0000\u0000\u0000"+
		"\u0407\u0408\u0001\u0000\u0000\u0000\u0408\u0409\u0001\u0000\u0000\u0000"+
		"\u0409\u040b\u0005u\u0000\u0000\u040a\u03f8\u0001\u0000\u0000\u0000\u040a"+
		"\u03fb\u0001\u0000\u0000\u0000\u040b\u00a5\u0001\u0000\u0000\u0000\u040c"+
		"\u0412\u0003\u0012\t\u0000\u040d\u040e\u0003 \u0010\u0000\u040e\u040f"+
		"\u0005%\u0000\u0000\u040f\u0410\u0003\u0012\t\u0000\u0410\u0412\u0001"+
		"\u0000\u0000\u0000\u0411\u040c\u0001\u0000\u0000\u0000\u0411\u040d\u0001"+
		"\u0000\u0000\u0000\u0412\u00a7\u0001\u0000\u0000\u0000\u0413\u0419\u0005"+
		"#\u0000\u0000\u0414\u0415\u0003\u0002\u0001\u0000\u0415\u0416\u0003\\"+
		".\u0000\u0416\u041a\u0001\u0000\u0000\u0000\u0417\u041a\u0003\u008aE\u0000"+
		"\u0418\u041a\u0003\u0090H\u0000\u0419\u0414\u0001\u0000\u0000\u0000\u0419"+
		"\u0417\u0001\u0000\u0000\u0000\u0419\u0418\u0001\u0000\u0000\u0000\u041a"+
		"\u0444\u0001\u0000\u0000\u0000\u041b\u041c\u0005#\u0000\u0000\u041c\u0422"+
		"\u0005\u0012\u0000\u0000\u041d\u0423\u0003\u008cF\u0000\u041e\u0423\u0003"+
		"\u0092I\u0000\u041f\u0420\u0003N\'\u0000\u0420\u0421\u0003\\.\u0000\u0421"+
		"\u0423\u0001\u0000\u0000\u0000\u0422\u041d\u0001\u0000\u0000\u0000\u0422"+
		"\u041e\u0001\u0000\u0000\u0000\u0422\u041f\u0001\u0000\u0000\u0000\u0423"+
		"\u0444\u0001\u0000\u0000\u0000\u0424\u0425\u0005#\u0000\u0000\u0425\u0428"+
		"\u0005g\u0000\u0000\u0426\u0427\u0005%\u0000\u0000\u0427\u0429\u0003 "+
		"\u0010\u0000\u0428\u0426\u0001\u0000\u0000\u0000\u0428\u0429\u0001\u0000"+
		"\u0000\u0000\u0429\u042a\u0001\u0000\u0000\u0000\u042a\u042b\u0005$\u0000"+
		"\u0000\u042b\u042c\u0003\u00a0P\u0000\u042c\u042d\u0003\\.\u0000\u042d"+
		"\u0444\u0001\u0000\u0000\u0000\u042e\u042f\u0005#\u0000\u0000\u042f\u043b"+
		"\u0005t\u0000\u0000\u0430\u0435\u0003\u00aaU\u0000\u0431\u0432\u0005y"+
		"\u0000\u0000\u0432\u0434\u0003\u00aaU\u0000\u0433\u0431\u0001\u0000\u0000"+
		"\u0000\u0434\u0437\u0001\u0000\u0000\u0000\u0435\u0433\u0001\u0000\u0000"+
		"\u0000\u0435\u0436\u0001\u0000\u0000\u0000\u0436\u0439\u0001\u0000\u0000"+
		"\u0000\u0437\u0435\u0001\u0000\u0000\u0000\u0438\u043a\u0005y\u0000\u0000"+
		"\u0439\u0438\u0001\u0000\u0000\u0000\u0439\u043a\u0001\u0000\u0000\u0000"+
		"\u043a\u043c\u0001\u0000\u0000\u0000\u043b\u0430\u0001\u0000\u0000\u0000"+
		"\u043b\u043c\u0001\u0000\u0000\u0000\u043c\u043d\u0001\u0000\u0000\u0000"+
		"\u043d\u0440\u0005u\u0000\u0000\u043e\u043f\u0005$\u0000\u0000\u043f\u0441"+
		"\u0003\u00a0P\u0000\u0440\u043e\u0001\u0000\u0000\u0000\u0440\u0441\u0001"+
		"\u0000\u0000\u0000\u0441\u0442\u0001\u0000\u0000\u0000\u0442\u0444\u0003"+
		"\\.\u0000\u0443\u0413\u0001\u0000\u0000\u0000\u0443\u041b\u0001\u0000"+
		"\u0000\u0000\u0443\u0424\u0001\u0000\u0000\u0000\u0443\u042e\u0001\u0000"+
		"\u0000\u0000\u0444\u00a9\u0001\u0000\u0000\u0000\u0445\u0448\u0003 \u0010"+
		"\u0000\u0446\u0447\u0005%\u0000\u0000\u0447\u0449\u0003 \u0010\u0000\u0448"+
		"\u0446\u0001\u0000\u0000\u0000\u0448\u0449\u0001\u0000\u0000\u0000\u0449"+
		"\u00ab\u0001\u0000\u0000\u0000|\u00af\u00b1\u00bc\u00c5\u00c8\u00cd\u00d3"+
		"\u00db\u00df\u00e4\u00ea\u00f3\u00f9\u00fc\u0101\u010a\u010c\u0122\u012e"+
		"\u0130\u0137\u013c\u0140\u014a\u014e\u0150\u015c\u016b\u0177\u017b\u017d"+
		"\u0182\u018b\u018d\u0193\u019d\u01a8\u01aa\u01b4\u01ba\u01c1\u01cb\u01d6"+
		"\u01e1\u01ec\u01f7\u0202\u020d\u0218\u0223\u022e\u0236\u023a\u0247\u024d"+
		"\u0251\u025b\u0268\u0274\u0277\u027e\u029d\u02a3\u02aa\u02b9\u02c3\u02ca"+
		"\u02cd\u02d7\u02df\u02e6\u02e9\u02f0\u02fa\u02fe\u0302\u0309\u031d\u0324"+
		"\u032c\u033c\u034b\u0351\u0359\u035f\u0362\u0369\u0370\u0374\u037c\u0380"+
		"\u0383\u038a\u038e\u0395\u039d\u03a3\u03a9\u03b2\u03b6\u03b8\u03bc\u03c0"+
		"\u03c6\u03c9\u03de\u03e2\u03ea\u03f3\u03f6\u0401\u0405\u0407\u040a\u0411"+
		"\u0419\u0422\u0428\u0435\u0439\u043b\u0440\u0443\u0448";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}