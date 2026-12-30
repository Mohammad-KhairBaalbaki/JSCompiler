import ast.ASTNode;
import ast.NodeList;
import ast.primary.Identifier;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.RuleNode;
import visitor.FunctionBuilder;

import java.util.ArrayList;
import java.util.List;

// Keep this test independent of the team's changing grammar labels.
public final class NodeListTest extends FunctionBuilder {
    private ASTNode result;

    @Override
    public ASTNode visitChildren(RuleNode node) {
        return result;
    }

    public static void main(String[] args) {
        NodeListTest builder = new NodeListTest();
        ParserRuleContext ctx = new ParserRuleContext();
        Identifier a = new Identifier("a");
        Identifier b = new Identifier("b");
        List<Identifier> source = new ArrayList<>();
        source.add(a);
        source.add(null);
        source.add(b);
        builder.result = new NodeList(source);
        source.clear();
        List<ASTNode> nodes = builder.visitList(ctx);
        if (nodes.size() != 3 || nodes.get(0) != a || nodes.get(1) != null || nodes.get(2) != b) {
            throw new AssertionError("NodeList must preserve order and holes in a snapshot");
        }
        try {
            nodes.clear();
            throw new AssertionError("NodeList exposed a mutable list");
        } catch (UnsupportedOperationException expected) {
            // The caller cannot change the collection.
        }
        try {
            builder.result.prettyPrint("");
            throw new AssertionError("A transport node reached the printed tree");
        } catch (IllegalStateException expected) {
            if (!expected.getMessage().contains("visitList")) throw expected;
        }
        builder.result = new NodeList(List.of());
        if (!builder.visitList(ctx).isEmpty()) throw new AssertionError("Expected empty parameters");
        builder.result = a;
        try {
            builder.visitList(ctx);
            throw new AssertionError("Expected rejection of a single node");
        } catch (IllegalStateException expected) {
            if (!expected.getMessage().contains("Identifier")) throw expected;
        }
    }
}
