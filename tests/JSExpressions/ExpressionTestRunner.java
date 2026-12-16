import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;
import java.util.stream.*;

// usage: java ExpressionTestRunner <ParserClass> <entryRule> <testsDir> [--tree]
public class ExpressionTestRunner {

    static final String CASE_MARK = "// case:";

    static class TestCase {
        String file;
        String name;
        String source;
        boolean expectAccept;
        final List<String[]> checks = new ArrayList<>();
    }

    static class Result {
        boolean lexError;
        boolean accepted;
        String shape;
        final List<String> errors = new ArrayList<>();
        final List<String> positions = new ArrayList<>();
    }

    public static void main(String[] args) throws Exception {
        if (args.length < 3) {
            System.err.println("usage: java ExpressionTestRunner <ParserClass> <entryRule> <testsDir> [--tree]");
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
                    if (r.shape != null) {
                        System.out.println("        shape: " + r.shape);
                    }
                    for (int i = 0; i < Math.min(3, r.errors.size()); i++) {
                        System.out.println("        error: " + r.errors.get(i));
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
        return cases;
    }

    static TestCase newCase(String file, String name, List<String> lines, int from, int to, boolean accept) {
        TestCase tc = new TestCase();
        tc.file = file;
        tc.name = name;
        tc.expectAccept = accept;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < lines.size(); i++) {
            if (i >= from && i < to) {
                String line = lines.get(i);
                sb.append(line);
                String s = line.strip();
                for (String key : new String[] {"shape", "error-at"}) {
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

        List<String> tops = new ArrayList<>();
        collectTopExpressions(tree, parser, tops);
        r.shape = String.join(" ; ", tops);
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
            if (c[0].equals("shape") && !r.shape.equals(c[1])) {
                problems.add("shape expected " + c[1] + ", got " + r.shape);
            } else if (c[0].equals("error-at")) {
                String got = r.positions.isEmpty() ? "none" : r.positions.get(0);
                if (!got.equals(c[1])) {
                    problems.add("first error expected at " + c[1] + ", got " + got);
                }
            }
        }
        return problems;
    }

    // Outermost "expression" nodes, each printed as a shape.
    static void collectTopExpressions(ParseTree t, Parser parser, List<String> out) {
        if (t instanceof TerminalNode) {
            return;
        }
        ParserRuleContext ctx = (ParserRuleContext) t;
        if (parser.getRuleNames()[ctx.getRuleIndex()].equals("expression")) {
            out.add(shape(ctx));
            return;
        }
        for (int i = 0; i < ctx.getChildCount(); i++) {
            collectTopExpressions(ctx.getChild(i), parser, out);
        }
    }

    // Grouping only, no rule names: a node with one child is replaced by that child,
    // a node with several children becomes "(child child ...)". 1 + 2 * 3 -> (1 + (2 * 3))
    static String shape(ParseTree t) {
        if (t instanceof TerminalNode) {
            return t.getText();
        }
        List<String> parts = new ArrayList<>();
        for (int i = 0; i < t.getChildCount(); i++) {
            String s = shape(t.getChild(i));
            if (!s.isEmpty()) {
                parts.add(s);
            }
        }
        if (parts.isEmpty()) {
            return "";
        }
        if (parts.size() == 1) {
            return parts.get(0);
        }
        return "(" + String.join(" ", parts) + ")";
    }
}
