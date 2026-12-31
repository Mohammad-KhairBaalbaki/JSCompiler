package ast.classes;

import ast.ASTNode;

/** class X extends Y { ... }  — example: new ClassDeclaration(id, superClass, body) */
public class ClassDeclaration extends ASTNode {
    private final ASTNode id;
    private final ASTNode superClass;
    private final ASTNode body;

    public ClassDeclaration(ASTNode id, ASTNode superClass, ASTNode body) {
        this.id = id; this.superClass = superClass; this.body = body;
    }

    @Override
    public String prettyPrint(String indent) {
        StringBuilder sb = new StringBuilder("ClassDeclaration");
        sb.append(field(indent, "id", id));
        sb.append(field(indent, "superClass", superClass));
        sb.append(field(indent, "body", body));
        return sb.toString();
    }
}

