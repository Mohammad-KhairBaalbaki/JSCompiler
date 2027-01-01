package ast.statements;

import ast.ASTNode;

// debugger;
public final class DebuggerStatement extends ASTNode {
    @Override
    public String prettyPrint(String indent) {
        return "DebuggerStatement";
    }
}
