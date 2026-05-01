// Generated from grammar/SpellScript.g4 by ANTLR 4.13.1
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue"})
public class SpellScriptParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.1", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		BREW=1, CAST=2, DIVINE=3, OTHERWISE=4, CHANT=5, ENCHANT=6, SPEAK=7, REVEAL=8, 
		TRUTH=9, FALSEHOOD=10, ASSIGN=11, PLUS=12, MINUS=13, STAR=14, SLASH=15, 
		AND=16, OR=17, NOT=18, LT=19, LE=20, GT=21, GE=22, EQ=23, NE=24, LPAREN=25, 
		RPAREN=26, LBRACE=27, RBRACE=28, SEMI=29, COMMA=30, STRING=31, NUMBER=32, 
		ID=33, WS=34, COMMENT=35;
	public static final int
		RULE_program = 0, RULE_statement = 1, RULE_varDecl = 2, RULE_funcDecl = 3, 
		RULE_params = 4, RULE_ifStmt = 5, RULE_whileStmt = 6, RULE_forStmt = 7, 
		RULE_exprStmt = 8, RULE_expr = 9, RULE_primary = 10, RULE_args = 11;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "statement", "varDecl", "funcDecl", "params", "ifStmt", "whileStmt", 
			"forStmt", "exprStmt", "expr", "primary", "args"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'brew'", "'cast'", "'divine'", "'otherwise'", "'chant'", "'enchant'", 
			"'speak'", "'reveal'", "'truth'", "'falsehood'", "'='", "'+'", "'-'", 
			"'*'", "'/'", "'and'", "'or'", "'not'", "'<'", "'<='", "'>'", "'>='", 
			"'=='", "'!='", "'('", "')'", "'{'", "'}'", "';'", "','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "BREW", "CAST", "DIVINE", "OTHERWISE", "CHANT", "ENCHANT", "SPEAK", 
			"REVEAL", "TRUTH", "FALSEHOOD", "ASSIGN", "PLUS", "MINUS", "STAR", "SLASH", 
			"AND", "OR", "NOT", "LT", "LE", "GT", "GE", "EQ", "NE", "LPAREN", "RPAREN", 
			"LBRACE", "RBRACE", "SEMI", "COMMA", "STRING", "NUMBER", "ID", "WS", 
			"COMMENT"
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
	public String getGrammarFileName() { return "SpellScript.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public SpellScriptParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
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
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitProgram(this);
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
			setState(25); 
			_errHandler.sync(this);
			_la = _input.LA(1);
			do {
				{
				{
				setState(24);
				statement();
				}
				}
				setState(27); 
				_errHandler.sync(this);
				_la = _input.LA(1);
			} while ( (((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204142L) != 0) );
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
		public VarDeclContext varDecl() {
			return getRuleContext(VarDeclContext.class,0);
		}
		public FuncDeclContext funcDecl() {
			return getRuleContext(FuncDeclContext.class,0);
		}
		public IfStmtContext ifStmt() {
			return getRuleContext(IfStmtContext.class,0);
		}
		public WhileStmtContext whileStmt() {
			return getRuleContext(WhileStmtContext.class,0);
		}
		public ForStmtContext forStmt() {
			return getRuleContext(ForStmtContext.class,0);
		}
		public ExprStmtContext exprStmt() {
			return getRuleContext(ExprStmtContext.class,0);
		}
		public StatementContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_statement; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitStatement(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StatementContext statement() throws RecognitionException {
		StatementContext _localctx = new StatementContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_statement);
		try {
			setState(35);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case BREW:
				enterOuterAlt(_localctx, 1);
				{
				setState(29);
				varDecl();
				}
				break;
			case CAST:
				enterOuterAlt(_localctx, 2);
				{
				setState(30);
				funcDecl();
				}
				break;
			case DIVINE:
				enterOuterAlt(_localctx, 3);
				{
				setState(31);
				ifStmt();
				}
				break;
			case CHANT:
				enterOuterAlt(_localctx, 4);
				{
				setState(32);
				whileStmt();
				}
				break;
			case ENCHANT:
				enterOuterAlt(_localctx, 5);
				{
				setState(33);
				forStmt();
				}
				break;
			case SPEAK:
			case REVEAL:
			case TRUTH:
			case FALSEHOOD:
			case NOT:
			case LPAREN:
			case STRING:
			case NUMBER:
			case ID:
				enterOuterAlt(_localctx, 6);
				{
				setState(34);
				exprStmt();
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
	public static class VarDeclContext extends ParserRuleContext {
		public TerminalNode BREW() { return getToken(SpellScriptParser.BREW, 0); }
		public TerminalNode ID() { return getToken(SpellScriptParser.ID, 0); }
		public TerminalNode ASSIGN() { return getToken(SpellScriptParser.ASSIGN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(SpellScriptParser.SEMI, 0); }
		public VarDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDecl; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitVarDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarDeclContext varDecl() throws RecognitionException {
		VarDeclContext _localctx = new VarDeclContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_varDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(37);
			match(BREW);
			setState(38);
			match(ID);
			setState(39);
			match(ASSIGN);
			setState(40);
			expr(0);
			setState(41);
			match(SEMI);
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
	public static class FuncDeclContext extends ParserRuleContext {
		public TerminalNode CAST() { return getToken(SpellScriptParser.CAST, 0); }
		public TerminalNode ID() { return getToken(SpellScriptParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(SpellScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(SpellScriptParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(SpellScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SpellScriptParser.RBRACE, 0); }
		public ParamsContext params() {
			return getRuleContext(ParamsContext.class,0);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public FuncDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_funcDecl; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitFuncDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FuncDeclContext funcDecl() throws RecognitionException {
		FuncDeclContext _localctx = new FuncDeclContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_funcDecl);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(43);
			match(CAST);
			setState(44);
			match(ID);
			setState(45);
			match(LPAREN);
			setState(47);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==ID) {
				{
				setState(46);
				params();
				}
			}

			setState(49);
			match(RPAREN);
			setState(50);
			match(LBRACE);
			setState(54);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204142L) != 0)) {
				{
				{
				setState(51);
				statement();
				}
				}
				setState(56);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(57);
			match(RBRACE);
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
	public static class ParamsContext extends ParserRuleContext {
		public List<TerminalNode> ID() { return getTokens(SpellScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(SpellScriptParser.ID, i);
		}
		public List<TerminalNode> COMMA() { return getTokens(SpellScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(SpellScriptParser.COMMA, i);
		}
		public ParamsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_params; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitParams(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParamsContext params() throws RecognitionException {
		ParamsContext _localctx = new ParamsContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_params);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(59);
			match(ID);
			setState(64);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(60);
				match(COMMA);
				setState(61);
				match(ID);
				}
				}
				setState(66);
				_errHandler.sync(this);
				_la = _input.LA(1);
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
	public static class IfStmtContext extends ParserRuleContext {
		public TerminalNode DIVINE() { return getToken(SpellScriptParser.DIVINE, 0); }
		public TerminalNode LPAREN() { return getToken(SpellScriptParser.LPAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(SpellScriptParser.RPAREN, 0); }
		public List<TerminalNode> LBRACE() { return getTokens(SpellScriptParser.LBRACE); }
		public TerminalNode LBRACE(int i) {
			return getToken(SpellScriptParser.LBRACE, i);
		}
		public List<TerminalNode> RBRACE() { return getTokens(SpellScriptParser.RBRACE); }
		public TerminalNode RBRACE(int i) {
			return getToken(SpellScriptParser.RBRACE, i);
		}
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public TerminalNode OTHERWISE() { return getToken(SpellScriptParser.OTHERWISE, 0); }
		public IfStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_ifStmt; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitIfStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IfStmtContext ifStmt() throws RecognitionException {
		IfStmtContext _localctx = new IfStmtContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_ifStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(67);
			match(DIVINE);
			setState(68);
			match(LPAREN);
			setState(69);
			expr(0);
			setState(70);
			match(RPAREN);
			setState(71);
			match(LBRACE);
			setState(75);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204142L) != 0)) {
				{
				{
				setState(72);
				statement();
				}
				}
				setState(77);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(78);
			match(RBRACE);
			setState(88);
			_errHandler.sync(this);
			_la = _input.LA(1);
			if (_la==OTHERWISE) {
				{
				setState(79);
				match(OTHERWISE);
				setState(80);
				match(LBRACE);
				setState(84);
				_errHandler.sync(this);
				_la = _input.LA(1);
				while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204142L) != 0)) {
					{
					{
					setState(81);
					statement();
					}
					}
					setState(86);
					_errHandler.sync(this);
					_la = _input.LA(1);
				}
				setState(87);
				match(RBRACE);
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
	public static class WhileStmtContext extends ParserRuleContext {
		public TerminalNode CHANT() { return getToken(SpellScriptParser.CHANT, 0); }
		public TerminalNode LPAREN() { return getToken(SpellScriptParser.LPAREN, 0); }
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(SpellScriptParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(SpellScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SpellScriptParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public WhileStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_whileStmt; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitWhileStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final WhileStmtContext whileStmt() throws RecognitionException {
		WhileStmtContext _localctx = new WhileStmtContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_whileStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(90);
			match(CHANT);
			setState(91);
			match(LPAREN);
			setState(92);
			expr(0);
			setState(93);
			match(RPAREN);
			setState(94);
			match(LBRACE);
			setState(98);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204142L) != 0)) {
				{
				{
				setState(95);
				statement();
				}
				}
				setState(100);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(101);
			match(RBRACE);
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
	public static class ForStmtContext extends ParserRuleContext {
		public TerminalNode ENCHANT() { return getToken(SpellScriptParser.ENCHANT, 0); }
		public TerminalNode LPAREN() { return getToken(SpellScriptParser.LPAREN, 0); }
		public List<TerminalNode> ID() { return getTokens(SpellScriptParser.ID); }
		public TerminalNode ID(int i) {
			return getToken(SpellScriptParser.ID, i);
		}
		public List<TerminalNode> ASSIGN() { return getTokens(SpellScriptParser.ASSIGN); }
		public TerminalNode ASSIGN(int i) {
			return getToken(SpellScriptParser.ASSIGN, i);
		}
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> SEMI() { return getTokens(SpellScriptParser.SEMI); }
		public TerminalNode SEMI(int i) {
			return getToken(SpellScriptParser.SEMI, i);
		}
		public TerminalNode RPAREN() { return getToken(SpellScriptParser.RPAREN, 0); }
		public TerminalNode LBRACE() { return getToken(SpellScriptParser.LBRACE, 0); }
		public TerminalNode RBRACE() { return getToken(SpellScriptParser.RBRACE, 0); }
		public List<StatementContext> statement() {
			return getRuleContexts(StatementContext.class);
		}
		public StatementContext statement(int i) {
			return getRuleContext(StatementContext.class,i);
		}
		public ForStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_forStmt; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitForStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ForStmtContext forStmt() throws RecognitionException {
		ForStmtContext _localctx = new ForStmtContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_forStmt);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(103);
			match(ENCHANT);
			setState(104);
			match(LPAREN);
			setState(105);
			match(ID);
			setState(106);
			match(ASSIGN);
			setState(107);
			expr(0);
			setState(108);
			match(SEMI);
			setState(109);
			expr(0);
			setState(110);
			match(SEMI);
			setState(111);
			match(ID);
			setState(112);
			match(ASSIGN);
			setState(113);
			expr(0);
			setState(114);
			match(RPAREN);
			setState(115);
			match(LBRACE);
			setState(119);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204142L) != 0)) {
				{
				{
				setState(116);
				statement();
				}
				}
				setState(121);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(122);
			match(RBRACE);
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
	public static class ExprStmtContext extends ParserRuleContext {
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public TerminalNode SEMI() { return getToken(SpellScriptParser.SEMI, 0); }
		public ExprStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exprStmt; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitExprStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprStmtContext exprStmt() throws RecognitionException {
		ExprStmtContext _localctx = new ExprStmtContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_exprStmt);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(124);
			expr(0);
			setState(125);
			match(SEMI);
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
	public static class ExprContext extends ParserRuleContext {
		public PrimaryContext primary() {
			return getRuleContext(PrimaryContext.class,0);
		}
		public TerminalNode NOT() { return getToken(SpellScriptParser.NOT, 0); }
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public TerminalNode SPEAK() { return getToken(SpellScriptParser.SPEAK, 0); }
		public TerminalNode REVEAL() { return getToken(SpellScriptParser.REVEAL, 0); }
		public TerminalNode PLUS() { return getToken(SpellScriptParser.PLUS, 0); }
		public TerminalNode MINUS() { return getToken(SpellScriptParser.MINUS, 0); }
		public TerminalNode STAR() { return getToken(SpellScriptParser.STAR, 0); }
		public TerminalNode SLASH() { return getToken(SpellScriptParser.SLASH, 0); }
		public TerminalNode AND() { return getToken(SpellScriptParser.AND, 0); }
		public TerminalNode OR() { return getToken(SpellScriptParser.OR, 0); }
		public TerminalNode LT() { return getToken(SpellScriptParser.LT, 0); }
		public TerminalNode LE() { return getToken(SpellScriptParser.LE, 0); }
		public TerminalNode GT() { return getToken(SpellScriptParser.GT, 0); }
		public TerminalNode GE() { return getToken(SpellScriptParser.GE, 0); }
		public TerminalNode EQ() { return getToken(SpellScriptParser.EQ, 0); }
		public TerminalNode NE() { return getToken(SpellScriptParser.NE, 0); }
		public ExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_expr; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExprContext expr() throws RecognitionException {
		return expr(0);
	}

	private ExprContext expr(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExprContext _localctx = new ExprContext(_ctx, _parentState);
		ExprContext _prevctx = _localctx;
		int _startState = 18;
		enterRecursionRule(_localctx, 18, RULE_expr, _p);
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(135);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case TRUTH:
			case FALSEHOOD:
			case LPAREN:
			case STRING:
			case NUMBER:
			case ID:
				{
				setState(128);
				primary();
				}
				break;
			case NOT:
				{
				setState(129);
				match(NOT);
				setState(130);
				expr(9);
				}
				break;
			case SPEAK:
				{
				setState(131);
				match(SPEAK);
				setState(132);
				expr(2);
				}
				break;
			case REVEAL:
				{
				setState(133);
				match(REVEAL);
				setState(134);
				expr(1);
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(175);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(173);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
					case 1:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(137);
						if (!(precpred(_ctx, 15))) throw new FailedPredicateException(this, "precpred(_ctx, 15)");
						setState(138);
						match(PLUS);
						setState(139);
						expr(16);
						}
						break;
					case 2:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(140);
						if (!(precpred(_ctx, 14))) throw new FailedPredicateException(this, "precpred(_ctx, 14)");
						setState(141);
						match(MINUS);
						setState(142);
						expr(15);
						}
						break;
					case 3:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(143);
						if (!(precpred(_ctx, 13))) throw new FailedPredicateException(this, "precpred(_ctx, 13)");
						setState(144);
						match(STAR);
						setState(145);
						expr(14);
						}
						break;
					case 4:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(146);
						if (!(precpred(_ctx, 12))) throw new FailedPredicateException(this, "precpred(_ctx, 12)");
						setState(147);
						match(SLASH);
						setState(148);
						expr(13);
						}
						break;
					case 5:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(149);
						if (!(precpred(_ctx, 11))) throw new FailedPredicateException(this, "precpred(_ctx, 11)");
						setState(150);
						match(AND);
						setState(151);
						expr(12);
						}
						break;
					case 6:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(152);
						if (!(precpred(_ctx, 10))) throw new FailedPredicateException(this, "precpred(_ctx, 10)");
						setState(153);
						match(OR);
						setState(154);
						expr(11);
						}
						break;
					case 7:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(155);
						if (!(precpred(_ctx, 8))) throw new FailedPredicateException(this, "precpred(_ctx, 8)");
						setState(156);
						match(LT);
						setState(157);
						expr(9);
						}
						break;
					case 8:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(158);
						if (!(precpred(_ctx, 7))) throw new FailedPredicateException(this, "precpred(_ctx, 7)");
						setState(159);
						match(LE);
						setState(160);
						expr(8);
						}
						break;
					case 9:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(161);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(162);
						match(GT);
						setState(163);
						expr(7);
						}
						break;
					case 10:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(164);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(165);
						match(GE);
						setState(166);
						expr(6);
						}
						break;
					case 11:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(167);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(168);
						match(EQ);
						setState(169);
						expr(5);
						}
						break;
					case 12:
						{
						_localctx = new ExprContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_expr);
						setState(170);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(171);
						match(NE);
						setState(172);
						expr(4);
						}
						break;
					}
					} 
				}
				setState(177);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,12,_ctx);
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
	public static class PrimaryContext extends ParserRuleContext {
		public TerminalNode NUMBER() { return getToken(SpellScriptParser.NUMBER, 0); }
		public TerminalNode STRING() { return getToken(SpellScriptParser.STRING, 0); }
		public TerminalNode TRUTH() { return getToken(SpellScriptParser.TRUTH, 0); }
		public TerminalNode FALSEHOOD() { return getToken(SpellScriptParser.FALSEHOOD, 0); }
		public TerminalNode ID() { return getToken(SpellScriptParser.ID, 0); }
		public TerminalNode LPAREN() { return getToken(SpellScriptParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(SpellScriptParser.RPAREN, 0); }
		public ArgsContext args() {
			return getRuleContext(ArgsContext.class,0);
		}
		public ExprContext expr() {
			return getRuleContext(ExprContext.class,0);
		}
		public PrimaryContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_primary; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitPrimary(this);
			else return visitor.visitChildren(this);
		}
	}

	public final PrimaryContext primary() throws RecognitionException {
		PrimaryContext _localctx = new PrimaryContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_primary);
		int _la;
		try {
			setState(193);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,14,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(178);
				match(NUMBER);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(179);
				match(STRING);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(180);
				match(TRUTH);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(181);
				match(FALSEHOOD);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(182);
				match(ID);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(183);
				match(ID);
				setState(184);
				match(LPAREN);
				setState(186);
				_errHandler.sync(this);
				_la = _input.LA(1);
				if ((((_la) & ~0x3f) == 0 && ((1L << _la) & 15066204032L) != 0)) {
					{
					setState(185);
					args();
					}
				}

				setState(188);
				match(RPAREN);
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(189);
				match(LPAREN);
				setState(190);
				expr(0);
				setState(191);
				match(RPAREN);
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
	public static class ArgsContext extends ParserRuleContext {
		public List<ExprContext> expr() {
			return getRuleContexts(ExprContext.class);
		}
		public ExprContext expr(int i) {
			return getRuleContext(ExprContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(SpellScriptParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(SpellScriptParser.COMMA, i);
		}
		public ArgsContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_args; }
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof SpellScriptVisitor ) return ((SpellScriptVisitor<? extends T>)visitor).visitArgs(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ArgsContext args() throws RecognitionException {
		ArgsContext _localctx = new ArgsContext(_ctx, getState());
		enterRule(_localctx, 22, RULE_args);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(195);
			expr(0);
			setState(200);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(196);
				match(COMMA);
				setState(197);
				expr(0);
				}
				}
				setState(202);
				_errHandler.sync(this);
				_la = _input.LA(1);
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
		case 9:
			return expr_sempred((ExprContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean expr_sempred(ExprContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 15);
		case 1:
			return precpred(_ctx, 14);
		case 2:
			return precpred(_ctx, 13);
		case 3:
			return precpred(_ctx, 12);
		case 4:
			return precpred(_ctx, 11);
		case 5:
			return precpred(_ctx, 10);
		case 6:
			return precpred(_ctx, 8);
		case 7:
			return precpred(_ctx, 7);
		case 8:
			return precpred(_ctx, 6);
		case 9:
			return precpred(_ctx, 5);
		case 10:
			return precpred(_ctx, 4);
		case 11:
			return precpred(_ctx, 3);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001#\u00cc\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0001"+
		"\u0000\u0004\u0000\u001a\b\u0000\u000b\u0000\f\u0000\u001b\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"$\b\u0001\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002\u0001\u0002"+
		"\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0003\u0003"+
		"0\b\u0003\u0001\u0003\u0001\u0003\u0001\u0003\u0005\u00035\b\u0003\n\u0003"+
		"\f\u00038\t\u0003\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001"+
		"\u0004\u0005\u0004?\b\u0004\n\u0004\f\u0004B\t\u0004\u0001\u0005\u0001"+
		"\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0005\u0005J\b"+
		"\u0005\n\u0005\f\u0005M\t\u0005\u0001\u0005\u0001\u0005\u0001\u0005\u0001"+
		"\u0005\u0005\u0005S\b\u0005\n\u0005\f\u0005V\t\u0005\u0001\u0005\u0003"+
		"\u0005Y\b\u0005\u0001\u0006\u0001\u0006\u0001\u0006\u0001\u0006\u0001"+
		"\u0006\u0001\u0006\u0005\u0006a\b\u0006\n\u0006\f\u0006d\t\u0006\u0001"+
		"\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0001"+
		"\u0007\u0001\u0007\u0001\u0007\u0001\u0007\u0005\u0007v\b\u0007\n\u0007"+
		"\f\u0007y\t\u0007\u0001\u0007\u0001\u0007\u0001\b\u0001\b\u0001\b\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0003\t\u0088"+
		"\b\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001\t\u0001"+
		"\t\u0005\t\u00ae\b\t\n\t\f\t\u00b1\t\t\u0001\n\u0001\n\u0001\n\u0001\n"+
		"\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u00bb\b\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0003\n\u00c2\b\n\u0001\u000b\u0001\u000b\u0001\u000b"+
		"\u0005\u000b\u00c7\b\u000b\n\u000b\f\u000b\u00ca\t\u000b\u0001\u000b\u0000"+
		"\u0001\u0012\f\u0000\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016"+
		"\u0000\u0000\u00e4\u0000\u0019\u0001\u0000\u0000\u0000\u0002#\u0001\u0000"+
		"\u0000\u0000\u0004%\u0001\u0000\u0000\u0000\u0006+\u0001\u0000\u0000\u0000"+
		"\b;\u0001\u0000\u0000\u0000\nC\u0001\u0000\u0000\u0000\fZ\u0001\u0000"+
		"\u0000\u0000\u000eg\u0001\u0000\u0000\u0000\u0010|\u0001\u0000\u0000\u0000"+
		"\u0012\u0087\u0001\u0000\u0000\u0000\u0014\u00c1\u0001\u0000\u0000\u0000"+
		"\u0016\u00c3\u0001\u0000\u0000\u0000\u0018\u001a\u0003\u0002\u0001\u0000"+
		"\u0019\u0018\u0001\u0000\u0000\u0000\u001a\u001b\u0001\u0000\u0000\u0000"+
		"\u001b\u0019\u0001\u0000\u0000\u0000\u001b\u001c\u0001\u0000\u0000\u0000"+
		"\u001c\u0001\u0001\u0000\u0000\u0000\u001d$\u0003\u0004\u0002\u0000\u001e"+
		"$\u0003\u0006\u0003\u0000\u001f$\u0003\n\u0005\u0000 $\u0003\f\u0006\u0000"+
		"!$\u0003\u000e\u0007\u0000\"$\u0003\u0010\b\u0000#\u001d\u0001\u0000\u0000"+
		"\u0000#\u001e\u0001\u0000\u0000\u0000#\u001f\u0001\u0000\u0000\u0000#"+
		" \u0001\u0000\u0000\u0000#!\u0001\u0000\u0000\u0000#\"\u0001\u0000\u0000"+
		"\u0000$\u0003\u0001\u0000\u0000\u0000%&\u0005\u0001\u0000\u0000&\'\u0005"+
		"!\u0000\u0000\'(\u0005\u000b\u0000\u0000()\u0003\u0012\t\u0000)*\u0005"+
		"\u001d\u0000\u0000*\u0005\u0001\u0000\u0000\u0000+,\u0005\u0002\u0000"+
		"\u0000,-\u0005!\u0000\u0000-/\u0005\u0019\u0000\u0000.0\u0003\b\u0004"+
		"\u0000/.\u0001\u0000\u0000\u0000/0\u0001\u0000\u0000\u000001\u0001\u0000"+
		"\u0000\u000012\u0005\u001a\u0000\u000026\u0005\u001b\u0000\u000035\u0003"+
		"\u0002\u0001\u000043\u0001\u0000\u0000\u000058\u0001\u0000\u0000\u0000"+
		"64\u0001\u0000\u0000\u000067\u0001\u0000\u0000\u000079\u0001\u0000\u0000"+
		"\u000086\u0001\u0000\u0000\u00009:\u0005\u001c\u0000\u0000:\u0007\u0001"+
		"\u0000\u0000\u0000;@\u0005!\u0000\u0000<=\u0005\u001e\u0000\u0000=?\u0005"+
		"!\u0000\u0000><\u0001\u0000\u0000\u0000?B\u0001\u0000\u0000\u0000@>\u0001"+
		"\u0000\u0000\u0000@A\u0001\u0000\u0000\u0000A\t\u0001\u0000\u0000\u0000"+
		"B@\u0001\u0000\u0000\u0000CD\u0005\u0003\u0000\u0000DE\u0005\u0019\u0000"+
		"\u0000EF\u0003\u0012\t\u0000FG\u0005\u001a\u0000\u0000GK\u0005\u001b\u0000"+
		"\u0000HJ\u0003\u0002\u0001\u0000IH\u0001\u0000\u0000\u0000JM\u0001\u0000"+
		"\u0000\u0000KI\u0001\u0000\u0000\u0000KL\u0001\u0000\u0000\u0000LN\u0001"+
		"\u0000\u0000\u0000MK\u0001\u0000\u0000\u0000NX\u0005\u001c\u0000\u0000"+
		"OP\u0005\u0004\u0000\u0000PT\u0005\u001b\u0000\u0000QS\u0003\u0002\u0001"+
		"\u0000RQ\u0001\u0000\u0000\u0000SV\u0001\u0000\u0000\u0000TR\u0001\u0000"+
		"\u0000\u0000TU\u0001\u0000\u0000\u0000UW\u0001\u0000\u0000\u0000VT\u0001"+
		"\u0000\u0000\u0000WY\u0005\u001c\u0000\u0000XO\u0001\u0000\u0000\u0000"+
		"XY\u0001\u0000\u0000\u0000Y\u000b\u0001\u0000\u0000\u0000Z[\u0005\u0005"+
		"\u0000\u0000[\\\u0005\u0019\u0000\u0000\\]\u0003\u0012\t\u0000]^\u0005"+
		"\u001a\u0000\u0000^b\u0005\u001b\u0000\u0000_a\u0003\u0002\u0001\u0000"+
		"`_\u0001\u0000\u0000\u0000ad\u0001\u0000\u0000\u0000b`\u0001\u0000\u0000"+
		"\u0000bc\u0001\u0000\u0000\u0000ce\u0001\u0000\u0000\u0000db\u0001\u0000"+
		"\u0000\u0000ef\u0005\u001c\u0000\u0000f\r\u0001\u0000\u0000\u0000gh\u0005"+
		"\u0006\u0000\u0000hi\u0005\u0019\u0000\u0000ij\u0005!\u0000\u0000jk\u0005"+
		"\u000b\u0000\u0000kl\u0003\u0012\t\u0000lm\u0005\u001d\u0000\u0000mn\u0003"+
		"\u0012\t\u0000no\u0005\u001d\u0000\u0000op\u0005!\u0000\u0000pq\u0005"+
		"\u000b\u0000\u0000qr\u0003\u0012\t\u0000rs\u0005\u001a\u0000\u0000sw\u0005"+
		"\u001b\u0000\u0000tv\u0003\u0002\u0001\u0000ut\u0001\u0000\u0000\u0000"+
		"vy\u0001\u0000\u0000\u0000wu\u0001\u0000\u0000\u0000wx\u0001\u0000\u0000"+
		"\u0000xz\u0001\u0000\u0000\u0000yw\u0001\u0000\u0000\u0000z{\u0005\u001c"+
		"\u0000\u0000{\u000f\u0001\u0000\u0000\u0000|}\u0003\u0012\t\u0000}~\u0005"+
		"\u001d\u0000\u0000~\u0011\u0001\u0000\u0000\u0000\u007f\u0080\u0006\t"+
		"\uffff\uffff\u0000\u0080\u0088\u0003\u0014\n\u0000\u0081\u0082\u0005\u0012"+
		"\u0000\u0000\u0082\u0088\u0003\u0012\t\t\u0083\u0084\u0005\u0007\u0000"+
		"\u0000\u0084\u0088\u0003\u0012\t\u0002\u0085\u0086\u0005\b\u0000\u0000"+
		"\u0086\u0088\u0003\u0012\t\u0001\u0087\u007f\u0001\u0000\u0000\u0000\u0087"+
		"\u0081\u0001\u0000\u0000\u0000\u0087\u0083\u0001\u0000\u0000\u0000\u0087"+
		"\u0085\u0001\u0000\u0000\u0000\u0088\u00af\u0001\u0000\u0000\u0000\u0089"+
		"\u008a\n\u000f\u0000\u0000\u008a\u008b\u0005\f\u0000\u0000\u008b\u00ae"+
		"\u0003\u0012\t\u0010\u008c\u008d\n\u000e\u0000\u0000\u008d\u008e\u0005"+
		"\r\u0000\u0000\u008e\u00ae\u0003\u0012\t\u000f\u008f\u0090\n\r\u0000\u0000"+
		"\u0090\u0091\u0005\u000e\u0000\u0000\u0091\u00ae\u0003\u0012\t\u000e\u0092"+
		"\u0093\n\f\u0000\u0000\u0093\u0094\u0005\u000f\u0000\u0000\u0094\u00ae"+
		"\u0003\u0012\t\r\u0095\u0096\n\u000b\u0000\u0000\u0096\u0097\u0005\u0010"+
		"\u0000\u0000\u0097\u00ae\u0003\u0012\t\f\u0098\u0099\n\n\u0000\u0000\u0099"+
		"\u009a\u0005\u0011\u0000\u0000\u009a\u00ae\u0003\u0012\t\u000b\u009b\u009c"+
		"\n\b\u0000\u0000\u009c\u009d\u0005\u0013\u0000\u0000\u009d\u00ae\u0003"+
		"\u0012\t\t\u009e\u009f\n\u0007\u0000\u0000\u009f\u00a0\u0005\u0014\u0000"+
		"\u0000\u00a0\u00ae\u0003\u0012\t\b\u00a1\u00a2\n\u0006\u0000\u0000\u00a2"+
		"\u00a3\u0005\u0015\u0000\u0000\u00a3\u00ae\u0003\u0012\t\u0007\u00a4\u00a5"+
		"\n\u0005\u0000\u0000\u00a5\u00a6\u0005\u0016\u0000\u0000\u00a6\u00ae\u0003"+
		"\u0012\t\u0006\u00a7\u00a8\n\u0004\u0000\u0000\u00a8\u00a9\u0005\u0017"+
		"\u0000\u0000\u00a9\u00ae\u0003\u0012\t\u0005\u00aa\u00ab\n\u0003\u0000"+
		"\u0000\u00ab\u00ac\u0005\u0018\u0000\u0000\u00ac\u00ae\u0003\u0012\t\u0004"+
		"\u00ad\u0089\u0001\u0000\u0000\u0000\u00ad\u008c\u0001\u0000\u0000\u0000"+
		"\u00ad\u008f\u0001\u0000\u0000\u0000\u00ad\u0092\u0001\u0000\u0000\u0000"+
		"\u00ad\u0095\u0001\u0000\u0000\u0000\u00ad\u0098\u0001\u0000\u0000\u0000"+
		"\u00ad\u009b\u0001\u0000\u0000\u0000\u00ad\u009e\u0001\u0000\u0000\u0000"+
		"\u00ad\u00a1\u0001\u0000\u0000\u0000\u00ad\u00a4\u0001\u0000\u0000\u0000"+
		"\u00ad\u00a7\u0001\u0000\u0000\u0000\u00ad\u00aa\u0001\u0000\u0000\u0000"+
		"\u00ae\u00b1\u0001\u0000\u0000\u0000\u00af\u00ad\u0001\u0000\u0000\u0000"+
		"\u00af\u00b0\u0001\u0000\u0000\u0000\u00b0\u0013\u0001\u0000\u0000\u0000"+
		"\u00b1\u00af\u0001\u0000\u0000\u0000\u00b2\u00c2\u0005 \u0000\u0000\u00b3"+
		"\u00c2\u0005\u001f\u0000\u0000\u00b4\u00c2\u0005\t\u0000\u0000\u00b5\u00c2"+
		"\u0005\n\u0000\u0000\u00b6\u00c2\u0005!\u0000\u0000\u00b7\u00b8\u0005"+
		"!\u0000\u0000\u00b8\u00ba\u0005\u0019\u0000\u0000\u00b9\u00bb\u0003\u0016"+
		"\u000b\u0000\u00ba\u00b9\u0001\u0000\u0000\u0000\u00ba\u00bb\u0001\u0000"+
		"\u0000\u0000\u00bb\u00bc\u0001\u0000\u0000\u0000\u00bc\u00c2\u0005\u001a"+
		"\u0000\u0000\u00bd\u00be\u0005\u0019\u0000\u0000\u00be\u00bf\u0003\u0012"+
		"\t\u0000\u00bf\u00c0\u0005\u001a\u0000\u0000\u00c0\u00c2\u0001\u0000\u0000"+
		"\u0000\u00c1\u00b2\u0001\u0000\u0000\u0000\u00c1\u00b3\u0001\u0000\u0000"+
		"\u0000\u00c1\u00b4\u0001\u0000\u0000\u0000\u00c1\u00b5\u0001\u0000\u0000"+
		"\u0000\u00c1\u00b6\u0001\u0000\u0000\u0000\u00c1\u00b7\u0001\u0000\u0000"+
		"\u0000\u00c1\u00bd\u0001\u0000\u0000\u0000\u00c2\u0015\u0001\u0000\u0000"+
		"\u0000\u00c3\u00c8\u0003\u0012\t\u0000\u00c4\u00c5\u0005\u001e\u0000\u0000"+
		"\u00c5\u00c7\u0003\u0012\t\u0000\u00c6\u00c4\u0001\u0000\u0000\u0000\u00c7"+
		"\u00ca\u0001\u0000\u0000\u0000\u00c8\u00c6\u0001\u0000\u0000\u0000\u00c8"+
		"\u00c9\u0001\u0000\u0000\u0000\u00c9\u0017\u0001\u0000\u0000\u0000\u00ca"+
		"\u00c8\u0001\u0000\u0000\u0000\u0010\u001b#/6@KTXbw\u0087\u00ad\u00af"+
		"\u00ba\u00c1\u00c8";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}