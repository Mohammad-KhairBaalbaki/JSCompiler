package ast.classes;

import ast.ASTNode;

/** (class extends Y {...})  — example: new ClassExpression(id, superClass, body); id may be null */
public class ClassExpression extends ASTNode {
    private final ASTNode id;
    private final ASTNode superClass;
    private final ASTNode body;

    public ClassExpression(ASTNode id, ASTNode superClass, ASTNode body) {
        this.id = id; this.superClass = superClass; this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ClassExpression");
        sb.append(field(indent, "id", id));
        sb.append(field(indent, "superClass", superClass));
        sb.append(field(indent, "body", body));
        return sb.toString();
    }
}

