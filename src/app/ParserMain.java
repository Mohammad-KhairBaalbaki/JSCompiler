package app;

import generated.JSLexer;
import generated.JSParser;
import visitor.ASTBuilder;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.*;
import java.util.*;

public class ParserMain {

    public static void main(String[] args) throws Exception {
        run(args, false);
    }

    static void run(String[] args, boolean printAst) throws IOException {

        String inputFile = args.length > 0 ? args[0] : "parser_test.js";

        // 1. Read JavaScript source code
        CharStream input = CharStreams.fromFileName(inputFile);

        // 2. Create Lexer
        JSLexer lexer = new JSLexer(input);

        List<String> lexicalErrors = new ArrayList<>();

        lexer.removeErrorListeners();
        lexer.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer,
                                    Object offendingSymbol,
                                    int line,
                                    int column,
                                    String msg,
                                    RecognitionException e) {
                lexicalErrors.add(
                        "Lexer error at " + line + ":" + (column + 1) + " " + msg
                );
            }
        });

        // 3. Collect all Lexer tokens
        CommonTokenStream lexerTokens = new CommonTokenStream(lexer);
        lexerTokens.fill();

        List<Token> parserTokenList = new ArrayList<>();

        for (Token token : lexerTokens.getTokens()) {

            int type = token.getType();

            // Detect lexical error tokens
            if (type == JSLexer.UNKNOWN ||
                    type == JSLexer.MALFORMED_NUMBER ||
                    type == JSLexer.UNTERMINATED_STRING ||
                    type == JSLexer.UNTERMINATED_COMMENT ||
                    type == JSLexer.UNTERMINATED_TEMPLATE) {

                lexicalErrors.add(
                        "Lexical error at " +
                                token.getLine() + ":" +
                                (token.getCharPositionInLine() + 1) +
                                " : " + token.getText()
                );
            }

            // Exclude comments and hashbang from Parser input
            if (type == JSLexer.SINGLE_LINE_COMMENT ||
                    type == JSLexer.MULTI_LINE_COMMENT ||
                    type == JSLexer.HASHBANG) {
                continue;
            }

            // Keep all other tokens, including EOF
            parserTokenList.add(token);
        }

        if (!printAst) System.out.println("Lexical Errors: " + lexicalErrors.size());

        for (String error : lexicalErrors) {
            System.out.println(error);
        }

        // Stop if lexical errors exist
        if (!lexicalErrors.isEmpty()) {
            System.out.println("Parsing stopped because of lexical errors.");
            return;
        }

        // 4. Pass filtered tokens to Parser
        ListTokenSource tokenSource = new ListTokenSource(parserTokenList);
        CommonTokenStream tokens = new CommonTokenStream(tokenSource);

        JSParser parser = new JSParser(tokens);

        // 5. Handle syntax errors
        List<String> syntaxErrors = new ArrayList<>();

        parser.removeErrorListeners();
        parser.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer,
                                    Object offendingSymbol,
                                    int line,
                                    int column,
                                    String msg,
                                    RecognitionException e) {
                syntaxErrors.add(
                        "Parser error at " + line + ":" + (column + 1) + " " + msg
                );
            }
        });

        // 6. Start parsing
        ParseTree tree = parser.prog();

        // 7. Display results
        if (!printAst) {
            System.out.println("\n--- Parse Tree ---");
            System.out.println(tree.toStringTree(parser));
        }

        if (!printAst) System.out.println("\nSyntax Errors: " + syntaxErrors.size());

        for (String error : syntaxErrors) {
            System.out.println(error);
        }

        if (syntaxErrors.isEmpty()) {
            if (printAst) {
                System.out.println(new ASTBuilder().visit(tree).prettyPrint(""));
            } else {
                System.out.println("\nParsing completed successfully!");
            }
        } else {
            System.out.println("\nParsing failed!");
        }
    }
}
