import generated.JSLexer;
import generated.JSParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

// usage: java ParserTestRunner <ParserClass> <entryRule> <testsDir> [--tree]
public class ParserTestRunner {

    static final Set<String> FOLDED = Set.of("expression", "variableDeclaration");
    static final String CASE_MARK = "// case:";

    static class TestCase {
        String file;
        String name;
        String source;
        boolean expectAccept;
        int firstCodeLine = 1;
        final List<String[]> checks = new ArrayList<>();
    }

    static class Result {
        boolean lexError;
        boolean accepted;
        String tree;
        String fullTree;
        String expressionShape;
        final List<String> errors = new ArrayList<>();
        final List<String> positions = new ArrayList<>();
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: java ParserTestRunner <ParserClass> <entryRule> <testsDir> [--tree]");
            System.exit(2);
        }
        String parserClass = args[0];
        String entryRule = args[1];
        Path testsDir = Paths.get(args[2]);
        boolean showTree = Arrays.asList(args).contains("--tree");

        List<Path> files;
        try (Stream<Path> walk = Files.walk(testsDir)) {
            files = walk.filter(p -> p.toString().endsWith(".js")).sorted().collect(Collectors.toList());
        }

        int passed = 0;
        int failed = 0;
        for (Path file : files) {
            for (TestCase tc : splitCases(testsDir, file)) {
                Result r = parse(tc, parserClass, entryRule);
                List<String> problems = check(tc, r);
                String label = tc.name.equals(tc.file) ? tc.file : tc.file + " :: " + tc.name;
                if (problems.isEmpty()) {
                    passed++;
                    System.out.println("PASS  " + label + (r.errors.isEmpty() ? "" : "   [" + r.errors.get(0) + "]"));
                } else {
                    failed++;
                    System.out.println("FAIL  " + label);
                    for (String p : problems) {
                        System.out.println("        - " + p);
                    }
                }
                if (showTree || !problems.isEmpty()) {
                    if (r.tree != null) {
                        System.out.println("        tree: " + r.tree);
                    }
                    for (String e : r.errors) {
                        System.out.println("        error: " + e);
                    }
                }
            }
        }
        System.out.println();
        System.out.println(passed + " passed, " + failed + " failed");
        System.exit(failed == 0 ? 0 : 1);
    }

    // Each case is parsed alone: the other cases' lines are blanked so line numbers stay the same.
    static List<TestCase> splitCases(Path testsDir, Path file) throws Exception {
        String label = testsDir.relativize(file).toString().replace('\\', '/');
        boolean accept = !file.getParent().getFileName().toString().equals("invalid");
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        List<Integer> marks = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            if (lines.get(i).strip().startsWith(CASE_MARK)) {
                marks.add(i);
            }
        }

        List<TestCase> cases = new ArrayList<>();
        if (marks.isEmpty()) {
            cases.add(newCase(label, label, lines, 0, lines.size(), accept));
            return cases;
        }
        for (int m = 0; m < marks.size(); m++) {
            int from = marks.get(m);
            int to = m + 1 < marks.size() ? marks.get(m + 1) : lines.size();
            String name = lines.get(from).strip().substring(CASE_MARK.length()).strip();
            cases.add(newCase(label, name, lines, from, to, accept));
        }
        if (accept) {
            TestCase whole = new TestCase();
            whole.file = label;
            whole.name = "(whole file)";
            whole.source = String.join("\n", lines);
            whole.expectAccept = true;
            cases.add(whole);
        }
        return cases;
    }

    static TestCase newCase(String file, String name, List<String> lines, int from, int to, boolean accept) {
        TestCase tc = new TestCase();
        tc.file = file;
        tc.name = name;
        tc.expectAccept = accept;
        boolean foundCode = false;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            if (i >= from && i < to) {
                String line = lines.get(i);
                sb.append(line);
                String s = line.strip();
                if (!foundCode && !s.isEmpty() && !s.startsWith("//")) {
                    tc.firstCodeLine = i + 1;
                    foundCode = true;
                }
                for (String key : new String[] {"tree", "not-tree", "error-at", "full-tree", "shape"}) {
                    String prefix = "// " + key + ":";
                    if (s.startsWith(prefix)) {
                        tc.checks.add(new String[] {key, s.substring(prefix.length()).strip()});
                    }
                }
            }
            sb.append('\n');
        }
        tc.source = sb.toString();
        return tc;
    }

    // Same token handling as ParserMain: drop comments and hashbang, stop on lexical errors.
    static Result parse(TestCase tc, String parserClass, String entryRule) throws Exception {
        Result r = new Result();

        JSLexer lexer = new JSLexer(CharStreams.fromString(tc.source, tc.file));
        lexer.removeErrorListeners();
        lexer.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> rec, Object sym, int line, int col, String msg, RecognitionException e) {
                r.lexError = true;
                r.errors.add(line + ":" + (col + 1) + " " + msg);
            }
        });
        CommonTokenStream raw = new CommonTokenStream(lexer);
        raw.fill();
        List<Token> kept = new ArrayList<>();
        for (Token t : raw.getTokens()) {
            int type = t.getType();
            if (type == JSLexer.UNKNOWN || type == JSLexer.MALFORMED_NUMBER
                    || type == JSLexer.UNTERMINATED_STRING || type == JSLexer.UNTERMINATED_COMMENT
                    || type == JSLexer.UNTERMINATED_TEMPLATE) {
                r.lexError = true;
                r.errors.add(t.getLine() + ":" + (t.getCharPositionInLine() + 1) + " lexical error: " + t.getText());
            }
            if (type == JSLexer.SINGLE_LINE_COMMENT || type == JSLexer.MULTI_LINE_COMMENT
                    || type == JSLexer.HASHBANG) {
                continue;
            }
            kept.add(t);
        }
        if (r.lexError) {
            return r;
        }

        CommonTokenStream tokens = new CommonTokenStream(new ListTokenSource(kept));
        Parser parser = (Parser) Class.forName(parserClass).getConstructor(TokenStream.class).newInstance(tokens);
        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> rec, Object sym, int line, int col, String msg, RecognitionException e) {
                r.positions.add(line + ":" + (col + 1));
                r.errors.add(line + ":" + (col + 1) + " " + msg);
            }
        });
        ParserRuleContext tree = (ParserRuleContext) parser.getClass().getMethod(entryRule).invoke(parser);
        r.accepted = r.errors.isEmpty() && tokens.LA(1) == Token.EOF;
        r.tree = show(tree, parser);
        r.fullTree = tree.toStringTree(parser);
        if (tree instanceof JSParser.ProgramContext program && program.statement().size() == 1) {
            if (program.statement(0) instanceof JSParser.ExpressionStatementPassNodeContext pass
                    && pass.expressionStatement() instanceof JSParser.ExpressionStatementNodeContext statement) {
                r.expressionShape = shape(statement.expression());
            }
        }
        return r;
    }

    static List<String> check(TestCase tc, Result r) {
        List<String> problems = new ArrayList<>();
        if (r.lexError) {
            problems.add("lexical error, parser not run");
            return problems;
        }
        if (tc.expectAccept && !r.accepted) {
            problems.add("expected accept, got " + r.errors.size() + " syntax error(s)");
            return problems;
        }
        if (!tc.expectAccept && r.accepted) {
            problems.add("expected reject, but it parsed with no errors");
            return problems;
        }
        for (String[] c : tc.checks) {
            String kind = c[0];
            String value = c[1];
            if (kind.equals("full-tree") && !r.fullTree.contains(value)) {
                problems.add("full tree does not contain: " + value);
            } else if (kind.equals("shape") && !value.equals(r.expressionShape)) {
                problems.add("expected expression shape " + value + ", got " + r.expressionShape);
            } else if (kind.equals("tree") && !r.tree.contains(value)) {
                problems.add("tree does not contain: " + value);
            } else if (kind.equals("not-tree") && r.tree.contains(value)) {
                problems.add("tree must not contain: " + value);
            } else if (kind.equals("error-at")) {
                String got = "none";
                if (!r.positions.isEmpty()) {
                    String[] p = r.positions.get(0).split(":");
                    got = (Integer.parseInt(p[0]) - tc.firstCodeLine + 1) + ":" + p[1];
                }
                if (!got.equals(value)) {
                    problems.add("first error expected at " + value + " (line counted from the case's first code line), got " + got);
                }
            }
        }
        return problems;
    }

    static String shape(ParseTree tree) {
        if (tree instanceof TerminalNode) {
            return tree.getText();
        }
        if (tree.getChildCount() == 1) {
            return shape(tree.getChild(0));
        }
        StringJoiner parts = new StringJoiner(" ", "(", ")");
        for (int i = 0; i < tree.getChildCount(); i++) {
            parts.add(shape(tree.getChild(i)));
        }
        return parts.toString();
    }

    // Like toStringTree, but expression and variableDeclaration print as (rule tok tok ...).
    static String show(ParseTree t, Parser parser) {
        if (t instanceof TerminalNode) {
            Token tok = ((TerminalNode) t).getSymbol();
            return tok.getType() == Token.EOF ? "<EOF>" : tok.getText();
        }
        ParserRuleContext ctx = (ParserRuleContext) t;
        String rule = parser.getRuleNames()[ctx.getRuleIndex()];
        StringBuilder sb = new StringBuilder("(").append(rule);
        if (FOLDED.contains(rule)) {
            List<String> leaves = new ArrayList<>();
            collectLeaves(ctx, leaves);
            for (String leaf : leaves) {
                sb.append(' ').append(leaf);
            }
        } else {
            for (int i = 0; i < ctx.getChildCount(); i++) {
                sb.append(' ').append(show(ctx.getChild(i), parser));
            }
        }
        return sb.append(')').toString();
    }

    static void collectLeaves(ParseTree t, List<String> out) {
        if (t instanceof TerminalNode) {
            out.add(t.getText());
            return;
        }
        for (int i = 0; i < t.getChildCount(); i++) {
            collectLeaves(t.getChild(i), out);
        }
    }
}
