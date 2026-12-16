// Generated from C:/Users/ASUS/IdeaProjects/JSCompiler/JSCompiler/src/JSParser.g4 by ANTLR 4.13.2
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
		RULE_program = 0, RULE_variableDeclaration = 1, RULE_primaryExpression = 2, 
		RULE_expression = 3, RULE_statement = 4, RULE_block = 5, RULE_parameters = 6, 
		RULE_functionDeclaration = 7, RULE_functionExpression = 8;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "variableDeclaration", "primaryExpression", "expression", 
			"statement", "block", "parameters", "functionDeclaration", "functionExpression"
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

	public JSParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(JSParser.EOF, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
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

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(21);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2161763005511500024L) != 0) || ((((_la - 114)) & ~0x3f) == 0 && ((1L << (_la - 114)) & 261L) != 0)) {
				{
				{
				setState(18);
				statement();
				}
				}
				setState(23);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(24);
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
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode SEMICOLON() { return getToken(JSParser.SEMICOLON, 0); }
		public TerminalNode LET() { return getToken(JSParser.LET, 0); }
		public TerminalNode CONST() { return getToken(JSParser.CONST, 0); }
		public TerminalNode VAR() { return getToken(JSParser.VAR, 0); }
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public VariableDeclarationContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_variableDeclaration; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterVariableDeclaration(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitVariableDeclaration(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitVariableDeclaration(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VariableDeclarationContext variableDeclaration() throws RecognitionException {
		VariableDeclarationContext _localctx = new VariableDeclarationContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_variableDeclaration);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(26);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 56L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			setState(27);
			match(IDENTIFIER);
			setState(30);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ASSIGN) {
				{
				setState(28);
				match(ASSIGN);
				setState(29);
				expression(0);
				}
			}

			setState(32);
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
	public static class PrimaryExpressionContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public TerminalNode INTEGER() { return getToken(JSParser.INTEGER, 0); }
		public TerminalNode FLOAT() { return getToken(JSParser.FLOAT, 0); }
		public TerminalNode DOUBLE_STRING() { return getToken(JSParser.DOUBLE_STRING, 0); }
		public TerminalNode SINGLE_STRING() { return getToken(JSParser.SINGLE_STRING, 0); }
		public TerminalNode TRUE() { return getToken(JSParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(JSParser.FALSE, 0); }
		public TerminalNode NULL_LITERAL() { return getToken(JSParser.NULL_LITERAL, 0); }
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public PrimaryExpressionContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primaryExpression; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterPrimaryExpression(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitPrimaryExpression(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitPrimaryExpression(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryExpressionContext primaryExpression() throws RecognitionException {
		PrimaryExpressionContext _localctx = new PrimaryExpressionContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_primaryExpression);
		try {
			setState(46);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case IDENTIFIER:
				enterOuterAlt(_localctx, 1);
				{
				setState(34);
				match(IDENTIFIER);
				}
				break;
			case INTEGER:
				enterOuterAlt(_localctx, 2);
				{
				setState(35);
				match(INTEGER);
				}
				break;
			case FLOAT:
				enterOuterAlt(_localctx, 3);
				{
				setState(36);
				match(FLOAT);
				}
				break;
			case DOUBLE_STRING:
				enterOuterAlt(_localctx, 4);
				{
				setState(37);
				match(DOUBLE_STRING);
				}
				break;
			case SINGLE_STRING:
				enterOuterAlt(_localctx, 5);
				{
				setState(38);
				match(SINGLE_STRING);
				}
				break;
			case TRUE:
				enterOuterAlt(_localctx, 6);
				{
				setState(39);
				match(TRUE);
				}
				break;
			case FALSE:
				enterOuterAlt(_localctx, 7);
				{
				setState(40);
				match(FALSE);
				}
				break;
			case NULL_LITERAL:
				enterOuterAlt(_localctx, 8);
				{
				setState(41);
				match(NULL_LITERAL);
				}
				break;
			case OPEN_PAREN:
				enterOuterAlt(_localctx, 9);
				{
				setState(42);
				match(OPEN_PAREN);
				setState(43);
				expression(0);
				setState(44);
				match(CLOSE_PAREN);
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
	public static class ExpressionContext extends ParserRuleContext {
		public PrimaryExpressionContext primaryExpression() {
			return getRuleContext(PrimaryExpressionContext.class,0);
		}
		public List<ExpressionContext> expression() {
			return getRuleContexts(ExpressionContext.class);
		}
		public ExpressionContext expression(int i) {
			return getRuleContext(ExpressionContext.class,i);
		}
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public TerminalNode DIV() { return getToken(JSParser.DIV, 0); }
		public TerminalNode PLUS() { return getToken(JSParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(JSParser.MINUS, 0); }
		public TerminalNode ASSIGN() { return getToken(JSParser.ASSIGN, 0); }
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
		return expression(0);
	}

	private ExpressionContext expression(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpressionContext _localctx = new ExpressionContext(_ctx, _parentState);
		ExpressionContext _prevctx = _localctx;
		int _startState = 6;
		enterRecursionRule(_localctx, 6, RULE_expression, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			{
			setState(49);
			primaryExpression();
			}
			_ctx.stop = _input.LT(-1);
			setState(62);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(60);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
					case 1:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(51);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(52);
						_la = _input.LA(1);
						if ( !(_la==MUL || _la==DIV) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(53);
						expression(4);
						}
						break;
					case 2:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(54);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(55);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(56);
						expression(3);
						}
						break;
					case 3:
						{
						_localctx = new ExpressionContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expression);
						setState(57);
						if (!(precpred(_ctx, 1))) throw new FailedPredicateException(this, "precpred(_ctx, 1)");
						setState(58);
						match(ASSIGN);
						setState(59);
						expression(1);
						}
						break;
					}
					} 
				}
				setState(64);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,4,_ctx);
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
	public static class StatementContext extends ParserRuleContext {
		public VariableDeclarationContext variableDeclaration() {
			return getRuleContext(VariableDeclarationContext.class,0);
		}
		public FunctionDeclarationContext functionDeclaration() {
			return getRuleContext(FunctionDeclarationContext.class,0);
		}
		public ExpressionContext expression() {
			return getRuleContext(ExpressionContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(JSParser.SEMICOLON, 0); }
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterStatement(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitStatement(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_statement);
		try {
			setState(71);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case VAR:
			case LET:
			case CONST:
				enterOuterAlt(_localctx, 1);
				{
				setState(65);
				variableDeclaration();
				}
				break;
			case FUNCTION:
			case ASYNC:
				enterOuterAlt(_localctx, 2);
				{
				setState(66);
				functionDeclaration();
				}
				break;
			case TRUE:
			case FALSE:
			case NULL_LITERAL:
			case FLOAT:
			case INTEGER:
			case DOUBLE_STRING:
			case SINGLE_STRING:
			case OPEN_PAREN:
			case IDENTIFIER:
				enterOuterAlt(_localctx, 3);
				{
				setState(67);
				expression(0);
				setState(68);
				match(SEMICOLON);
				}
				break;
			case OPEN_BRACE:
				enterOuterAlt(_localctx, 4);
				{
				setState(70);
				block();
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
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode OPEN_BRACE() { return getToken(JSParser.OPEN_BRACE, 0); }
		public TerminalNode CLOSE_BRACE() { return getToken(JSParser.CLOSE_BRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof JSParserListener ) ((JSParserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof JSParserVisitor ) return ((JSParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_block);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			match(OPEN_BRACE);
			setState(77);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 2161763005511500024L) != 0) || ((((_la - 114)) & ~0x3f) == 0 && ((1L << (_la - 114)) & 261L) != 0)) {
				{
				{
				setState(74);
				statement();
				}
				}
				setState(79);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(80);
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
	public static class ParametersContext extends ParserRuleContext {
		public TerminalNode OPEN_PAREN() { return getToken(JSParser.OPEN_PAREN, 0); }
		public TerminalNode CLOSE_PAREN() { return getToken(JSParser.CLOSE_PAREN, 0); }
		public List<TerminalNode> IDENTIFIER() { return getTokens(JSParser.IDENTIFIER); }
		public TerminalNode IDENTIFIER(int i) {
			return getToken(JSParser.IDENTIFIER, i);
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
		enterRule(_localctx, 12, RULE_parameters);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(82);
			match(OPEN_PAREN);
			setState(91);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(83);
				match(IDENTIFIER);
				setState(88);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while (_la==COMMA) {
					{
					{
					setState(84);
					match(COMMA);
					setState(85);
					match(IDENTIFIER);
					}
					}
					setState(90);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				}
			}

			setState(93);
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
	public static class FunctionDeclarationContext extends ParserRuleContext {
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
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
		enterRule(_localctx, 14, RULE_functionDeclaration);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(100);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
			case 1:
				{
				setState(95);
				match(FUNCTION);
				}
				break;
			case 2:
				{
				setState(96);
				match(ASYNC);
				setState(97);
				match(FUNCTION);
				}
				break;
			case 3:
				{
				setState(98);
				match(FUNCTION);
				setState(99);
				match(MUL);
				}
				break;
			}
			setState(102);
			match(IDENTIFIER);
			setState(103);
			parameters();
			setState(104);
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
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public TerminalNode FUNCTION() { return getToken(JSParser.FUNCTION, 0); }
		public TerminalNode ASYNC() { return getToken(JSParser.ASYNC, 0); }
		public TerminalNode MUL() { return getToken(JSParser.MUL, 0); }
		public TerminalNode IDENTIFIER() { return getToken(JSParser.IDENTIFIER, 0); }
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
		enterRule(_localctx, 16, RULE_functionExpression);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(111);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,10,_ctx) ) {
			case 1:
				{
				setState(106);
				match(FUNCTION);
				}
				break;
			case 2:
				{
				setState(107);
				match(ASYNC);
				setState(108);
				match(FUNCTION);
				}
				break;
			case 3:
				{
				setState(109);
				match(FUNCTION);
				setState(110);
				match(MUL);
				}
				break;
			}
			setState(114);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==IDENTIFIER) {
				{
				setState(113);
				match(IDENTIFIER);
				}
			}

			setState(116);
			parameters();
			setState(117);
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

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 3:
			return expression_sempred((ExpressionContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expression_sempred(ExpressionContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 3);
		case 1:
			return precpred(_ctx, 2);
		case 2:
			return precpred(_ctx, 1);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001\u0085x\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0001\u0000\u0005\u0000\u0014\b\u0000\n\u0000\f\u0000\u0017"+
		"\t\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0003\u0001\u001f\b\u0001\u0001\u0001\u0001\u0001\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001"+
		"\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0003\u0002/\b"+
		"\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0001"+
		"\u0003\u0005\u0003=\b\u0003\n\u0003\f\u0003@\t\u0003\u0001\u0004\u0001"+
		"\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004\u0003\u0004H\b"+
		"\u0004\u0001\u0005\u0001\u0005\u0005\u0005L\b\u0005\n\u0005\f\u0005O\t"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0005\u0006W\b\u0006\n\u0006\f\u0006Z\t\u0006\u0003\u0006\\\b\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0003\u0007e\b\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001\b\u0001\b\u0003\bp\b\b\u0001"+
		"\b\u0003\bs\b\b\u0001\b\u0001\b\u0001\b\u0001\b\u0000\u0001\u0006\t\u0000"+
		"\u0002\u0004\u0006\b\n\f\u000e\u0010\u0000\u0003\u0001\u0000\u0003\u0005"+
		"\u0001\u0000gh\u0001\u0000ef\u0086\u0000\u0015\u0001\u0000\u0000\u0000"+
		"\u0002\u001a\u0001\u0000\u0000\u0000\u0004.\u0001\u0000\u0000\u0000\u0006"+
		"0\u0001\u0000\u0000\u0000\bG\u0001\u0000\u0000\u0000\nI\u0001\u0000\u0000"+
		"\u0000\fR\u0001\u0000\u0000\u0000\u000ed\u0001\u0000\u0000\u0000\u0010"+
		"o\u0001\u0000\u0000\u0000\u0012\u0014\u0003\b\u0004\u0000\u0013\u0012"+
		"\u0001\u0000\u0000\u0000\u0014\u0017\u0001\u0000\u0000\u0000\u0015\u0013"+
		"\u0001\u0000\u0000\u0000\u0015\u0016\u0001\u0000\u0000\u0000\u0016\u0018"+
		"\u0001\u0000\u0000\u0000\u0017\u0015\u0001\u0000\u0000\u0000\u0018\u0019"+
		"\u0005\u0000\u0000\u0001\u0019\u0001\u0001\u0000\u0000\u0000\u001a\u001b"+
		"\u0007\u0000\u0000\u0000\u001b\u001e\u0005z\u0000\u0000\u001c\u001d\u0005"+
		"b\u0000\u0000\u001d\u001f\u0003\u0006\u0003\u0000\u001e\u001c\u0001\u0000"+
		"\u0000\u0000\u001e\u001f\u0001\u0000\u0000\u0000\u001f \u0001\u0000\u0000"+
		"\u0000 !\u0005x\u0000\u0000!\u0003\u0001\u0000\u0000\u0000\"/\u0005z\u0000"+
		"\u0000#/\u0005:\u0000\u0000$/\u00059\u0000\u0000%/\u0005;\u0000\u0000"+
		"&/\u0005<\u0000\u0000\'/\u0005\u0006\u0000\u0000(/\u0005\u0007\u0000\u0000"+
		")/\u0005-\u0000\u0000*+\u0005r\u0000\u0000+,\u0003\u0006\u0003\u0000,"+
		"-\u0005s\u0000\u0000-/\u0001\u0000\u0000\u0000.\"\u0001\u0000\u0000\u0000"+
		".#\u0001\u0000\u0000\u0000.$\u0001\u0000\u0000\u0000.%\u0001\u0000\u0000"+
		"\u0000.&\u0001\u0000\u0000\u0000.\'\u0001\u0000\u0000\u0000.(\u0001\u0000"+
		"\u0000\u0000.)\u0001\u0000\u0000\u0000.*\u0001\u0000\u0000\u0000/\u0005"+
		"\u0001\u0000\u0000\u000001\u0006\u0003\uffff\uffff\u000012\u0003\u0004"+
		"\u0002\u00002>\u0001\u0000\u0000\u000034\n\u0003\u0000\u000045\u0007\u0001"+
		"\u0000\u00005=\u0003\u0006\u0003\u000467\n\u0002\u0000\u000078\u0007\u0002"+
		"\u0000\u00008=\u0003\u0006\u0003\u00039:\n\u0001\u0000\u0000:;\u0005b"+
		"\u0000\u0000;=\u0003\u0006\u0003\u0001<3\u0001\u0000\u0000\u0000<6\u0001"+
		"\u0000\u0000\u0000<9\u0001\u0000\u0000\u0000=@\u0001\u0000\u0000\u0000"+
		"><\u0001\u0000\u0000\u0000>?\u0001\u0000\u0000\u0000?\u0007\u0001\u0000"+
		"\u0000\u0000@>\u0001\u0000\u0000\u0000AH\u0003\u0002\u0001\u0000BH\u0003"+
		"\u000e\u0007\u0000CD\u0003\u0006\u0003\u0000DE\u0005x\u0000\u0000EH\u0001"+
		"\u0000\u0000\u0000FH\u0003\n\u0005\u0000GA\u0001\u0000\u0000\u0000GB\u0001"+
		"\u0000\u0000\u0000GC\u0001\u0000\u0000\u0000GF\u0001\u0000\u0000\u0000"+
		"H\t\u0001\u0000\u0000\u0000IM\u0005t\u0000\u0000JL\u0003\b\u0004\u0000"+
		"KJ\u0001\u0000\u0000\u0000LO\u0001\u0000\u0000\u0000MK\u0001\u0000\u0000"+
		"\u0000MN\u0001\u0000\u0000\u0000NP\u0001\u0000\u0000\u0000OM\u0001\u0000"+
		"\u0000\u0000PQ\u0005u\u0000\u0000Q\u000b\u0001\u0000\u0000\u0000R[\u0005"+
		"r\u0000\u0000SX\u0005z\u0000\u0000TU\u0005y\u0000\u0000UW\u0005z\u0000"+
		"\u0000VT\u0001\u0000\u0000\u0000WZ\u0001\u0000\u0000\u0000XV\u0001\u0000"+
		"\u0000\u0000XY\u0001\u0000\u0000\u0000Y\\\u0001\u0000\u0000\u0000ZX\u0001"+
		"\u0000\u0000\u0000[S\u0001\u0000\u0000\u0000[\\\u0001\u0000\u0000\u0000"+
		"\\]\u0001\u0000\u0000\u0000]^\u0005s\u0000\u0000^\r\u0001\u0000\u0000"+
		"\u0000_e\u0005\u0013\u0000\u0000`a\u0005\u0014\u0000\u0000ae\u0005\u0013"+
		"\u0000\u0000bc\u0005\u0013\u0000\u0000ce\u0005g\u0000\u0000d_\u0001\u0000"+
		"\u0000\u0000d`\u0001\u0000\u0000\u0000db\u0001\u0000\u0000\u0000ef\u0001"+
		"\u0000\u0000\u0000fg\u0005z\u0000\u0000gh\u0003\f\u0006\u0000hi\u0003"+
		"\n\u0005\u0000i\u000f\u0001\u0000\u0000\u0000jp\u0005\u0013\u0000\u0000"+
		"kl\u0005\u0014\u0000\u0000lp\u0005\u0013\u0000\u0000mn\u0005\u0013\u0000"+
		"\u0000np\u0005g\u0000\u0000oj\u0001\u0000\u0000\u0000ok\u0001\u0000\u0000"+
		"\u0000om\u0001\u0000\u0000\u0000pr\u0001\u0000\u0000\u0000qs\u0005z\u0000"+
		"\u0000rq\u0001\u0000\u0000\u0000rs\u0001\u0000\u0000\u0000st\u0001\u0000"+
		"\u0000\u0000tu\u0003\f\u0006\u0000uv\u0003\n\u0005\u0000v\u0011\u0001"+
		"\u0000\u0000\u0000\f\u0015\u001e.<>GMX[dor";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}