import generated.JSLexer;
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


    // Each top-level semicolon ends one independent test case.
    static List<TestCase> splitCases(Path testsDir, Path file) throws Exception {
        String label = testsDir.relativize(file).toString().replace('\\', '/');
        boolean accept = !file.getParent().getFileName().toString().equals("invalid");

        String source = Files.readString(file, StandardCharsets.UTF_8);

        // Use the lexer to find semicolon tokens safely.
        // Semicolons inside strings and comments are not treated as separators.
        JSLexer lexer = new JSLexer(CharStreams.fromString(source, label));
        CommonTokenStream stream = new CommonTokenStream(lexer);
        stream.fill();

        List<TestCase> cases = new ArrayList<>();
        List<Token> tokens = stream.getTokens();

        int start = 0;
        int caseNumber = 1;
        int braceDepth = 0;

        for (Token token : tokens) {
            if (token.getType() == Token.EOF) {
                break;
            }

            String value = token.getText();

            if ("{".equals(value)) {
                braceDepth++;
            } else if ("}".equals(value)) {
                braceDepth = Math.max(0, braceDepth - 1);
            }

            // Split at semicolons outside curly-brace blocks.
            if (";".equals(value) && braceDepth == 0) {
                int end = token.getStopIndex() + 1;

                if (hasCode(source, start, end, tokens)) {
                    cases.add(newCase(
                            label,
                            "case " + caseNumber++ + " (line " +
                                    lineNumber(source, start) + ")",
                            source,
                            start,
                            end,
                            accept
                    ));
                }

                start = end;
            }
        }

        // Include remaining code if the last statement has no semicolon.
        if (hasCode(source, start, source.length(), tokens)) {
            cases.add(newCase(
                    label,
                    "case " + caseNumber + " (line " +
                            lineNumber(source, start) + ")",
                    source,
                    start,
                    source.length(),
                    accept
            ));
        }

        return cases;
    }

    // Check whether a range contains actual code, not just whitespace/comments.
    static boolean hasCode(
            String source, int start, int end, List<Token> tokens
    ) {
        for (Token token : tokens) {
            if (token.getType() == Token.EOF) {
                continue;
            }

            int tokenStart = token.getStartIndex();
            int tokenEnd = token.getStopIndex();

            if (tokenStart < start || tokenStart >= end) {
                continue;
            }

            int type = token.getType();

            if (type != JSLexer.SINGLE_LINE_COMMENT
                    && type != JSLexer.MULTI_LINE_COMMENT
                    && type != JSLexer.HASHBANG) {
                return true;
            }
        }

        return false;
    }

    // Calculate the original source line number.
    static int lineNumber(String source, int offset) {
        int line = 1;

        for (int i = 0; i < Math.min(offset, source.length()); i++) {
            if (source.charAt(i) == '\n') {
                line++;
            }
        }

        return line;
    }

    // Keep the selected case and blank out everything else.
// Newlines are preserved so error line numbers remain accurate.
    static TestCase newCase(
            String file,
            String name,
            String source,
            int from,
            int to,
            boolean accept
    ) {
        TestCase tc = new TestCase();
        tc.file = file;
        tc.name = name;
        tc.expectAccept = accept;

        StringBuilder sb = new StringBuilder(source.length());

        for (int i = 0; i < source.length(); i++) {
            char c = source.charAt(i);

            if (i >= from && i < to) {
                sb.append(c);
            } else {
                sb.append(c == '\n' || c == '\r' ? c : ' ');
            }
        }

        tc.source = sb.toString();

        // Preserve optional shape and error-at checks.
        for (String line : tc.source.split("\\R")) {
            String s = line.strip();

            for (String key : new String[] {"shape", "error-at"}) {
                String prefix = "// " + key + ":";

                if (s.startsWith(prefix)) {
                    tc.checks.add(new String[] {
                            key,
                            s.substring(prefix.length()).strip()
                    });
                }
            }
        }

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
            if (tc.expectAccept) {
                problems.add("lexical error, expected accept");
                return problems;
            }

            // A lexical error is a valid rejection for an invalid test.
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
