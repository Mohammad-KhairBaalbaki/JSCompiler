package visitor;

import ast.ASTNode;
import ast.NodeList;
import ast.modules.ExportAllDeclaration;
import ast.modules.ExportDefaultDeclaration;
import ast.modules.ExportNamedDeclaration;
import ast.modules.ExportSpecifier;
import ast.modules.ImportDeclaration;
import ast.modules.ImportDefaultSpecifier;
import ast.modules.ImportNamespaceSpecifier;
import ast.modules.ImportSpecifier;
import ast.primary.Literal;
import generated.JSParser;

import java.util.ArrayList;
import java.util.List;

public class ModuleBuilder extends ClassBuilder {

    // ---------- import ----------

    @Override
    public ASTNode visitImportDeclarationNode(JSParser.ImportDeclarationNodeContext ctx) {
        List<ASTNode> specifiers = ctx.importClause() == null
                ? List.of() : visitList(ctx.importClause()); // import "m";
        return new ImportDeclaration(specifiers, visit(ctx.moduleName()));
    }

    @Override
    public ASTNode visitModuleNameNode(JSParser.ModuleNameNodeContext ctx) {
        return new Literal(ctx.getText());
    }

    @Override
    public ASTNode visitDefaultImportClauseNode(JSParser.DefaultImportClauseNodeContext ctx) {
        List<ASTNode> specifiers = new ArrayList<>();
        specifiers.add(new ImportDefaultSpecifier(visit(ctx.identifier())));
        if (ctx.importBindings() != null) specifiers.addAll(visitList(ctx.importBindings()));
        return new NodeList(specifiers);
    }

    @Override
    public ASTNode visitBindingsImportClauseNode(JSParser.BindingsImportClauseNodeContext ctx) {
        return visit(ctx.importBindings());
    }

    @Override
    public ASTNode visitNamespaceImportNode(JSParser.NamespaceImportNodeContext ctx) {
        return new NodeList(List.of(new ImportNamespaceSpecifier(visit(ctx.identifier()))));
    }

    @Override
    public ASTNode visitNamedImportsNode(JSParser.NamedImportsNodeContext ctx) {
        List<ASTNode> specifiers = new ArrayList<>();
        for (var specifier : ctx.importSpecifier()) specifiers.add(visit(specifier));
        return new NodeList(specifiers);
    }

    @Override
    public ASTNode visitShorthandImportSpecifierNode(JSParser.ShorthandImportSpecifierNodeContext ctx) {
        ASTNode name = visit(ctx.identifier());
        return new ImportSpecifier(name, name);
    }

    @Override
    public ASTNode visitAliasedImportSpecifierNode(JSParser.AliasedImportSpecifierNodeContext ctx) {
        return new ImportSpecifier(visit(ctx.propertyName()), visit(ctx.identifier()));
    }

    // ---------- export ----------

    @Override
    public ASTNode visitExportNamedDeclarationNode(JSParser.ExportNamedDeclarationNodeContext ctx) {
        ASTNode declaration = ctx.variableDeclaration() != null ? visit(ctx.variableDeclaration())
                : ctx.functionDeclaration() != null ? visit(ctx.functionDeclaration())
                : visit(ctx.classDeclaration());
        return new ExportNamedDeclaration(declaration, List.of(), null);
    }

    @Override
    public ASTNode visitExportDefaultNode(JSParser.ExportDefaultNodeContext ctx) {
        ASTNode declaration = ctx.functionExpression() != null ? visit(ctx.functionExpression())
                : ctx.classExpression() != null ? visit(ctx.classExpression())
                : visit(ctx.assignmentExpression());
        return new ExportDefaultDeclaration(declaration);
    }

    @Override
    public ASTNode visitExportAllNode(JSParser.ExportAllNodeContext ctx) {
        ASTNode exported = ctx.propertyName() == null ? null : visit(ctx.propertyName());
        return new ExportAllDeclaration(exported, visit(ctx.moduleName()));
    }

    @Override
    public ASTNode visitExportSpecifiersNode(JSParser.ExportSpecifiersNodeContext ctx) {
        List<ASTNode> specifiers = new ArrayList<>();
        for (var specifier : ctx.exportSpecifier()) specifiers.add(visit(specifier));
        ASTNode source = ctx.moduleName() == null ? null : visit(ctx.moduleName());
        return new ExportNamedDeclaration(null, specifiers, source);
    }

    @Override
    public ASTNode visitExportSpecifierNode(JSParser.ExportSpecifierNodeContext ctx) {
        ASTNode local = visit(ctx.propertyName(0));
        ASTNode exported = ctx.propertyName().size() > 1 ? visit(ctx.propertyName(1)) : local;
        return new ExportSpecifier(local, exported);
    }
}
