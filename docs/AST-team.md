# بدء العمل على شجرة التحليل المجرّدة

ابدؤوا من آخر نسخة للفرع `origin/AST`. إذا لم تبدأ فرعك بعد، نفّذ الأمرين التاليين من جذر المشروع وغيّر اسم الفرع في المثال إلى الاسم المخصّص لك في الجدول. إذا كان لديك فرع قائم فادمج فيه آخر تحديثات `origin/AST` بعد حفظ عملك.

```powershell
git fetch origin
git switch -c ast-primary --no-track origin/AST
```

استخدموا أسماء الفروع التالية لتفادي التعارض مع اسم الفرع `AST` على ويندوز.

| المسؤول | الفرع المقترح | القواعد والزوّار |
|---|---|---|
| محمد خير | `ast-core` | `JSParser` و`ASTBuilder` والدمج والاختبارات |
| ليال | `ast-primary` | `JSPrimary` و`JSModules` مع `PrimaryBuilder` و`ModuleBuilder` |
| ماسة | `ast-expressions` | `JSExpressions` و`ExpressionBuilder` |
| محمد عمر | `ast-statements` | `JSStatements` و`JSClasses` مع `StatementBuilder` و`ClassBuilder` |
| جودي | `ast-functions` | `JSFunctions` و`FunctionBuilder` وصفوف عقد الأصناف ومخطط UML |

## الملفات المشتركة

- ضع القواعد في `src/grammar` والعقد في حزم `src/ast` والزوّار في `src/visitor`. ترث كل عقدة من `ASTNode` وتنفّذ `prettyPrint(String indent)`. استخدم `field` للابن الاختياري و`list` للقائمة.
- ليال، صفوف `Identifier` و`Literal` و`Property(key, value, computed, shorthand)` موجودة في `ast.primary`. حافظي على دعم مفاتيح التفكيك عند وسم `propertyKey`. يمكن توسيع الخاصية لطرق الكائنات مع إبقاء الباني الحالي.
- جودي، أعيدي استخدام `ast.functions.RestElement(argument)` و`AssignmentPattern(left, right)` للمعاملات. يستعملهما تفكيك المتغيّرات أيضاً.
- محمد عمر، حافظ على تمرير التصريحات في `StatementBuilder` وحدّث الوصول إلى سياق تعليمة التعبير في `tests/ParserTestRunner.java` عند وسم بدائل `statement`.
- ماسة، راجعي فحص الإسناد في `assignmentTarget` بعد وسم بدائل `memberExpression`. حافظي على تمرير مستويات الأولوية ذات الابن الوحيد.
- كل عضو يضيف وسماً لكل بديل وتابع زيارة مقابلاً. قد تتغيّر أسماء السياقات بعد التوليد. لا تعدّلوا ملفات `src/generated` يدوياً. حلّوا تعارضات القواعد ثم أعيدوا التوليد. يبقى `TodoNode` مؤقتاً في الأجزاء غير المنجزة.

## نقل القوائم بين توابع الزيارة

يستطيع كل زائر يرث من `PrimaryBuilder` استخدام `visitList`. استوردوا `ast.NodeList` و`ast.ASTNode` و`java.util.List` و`java.util.ArrayList`. لا حاجة لإنشاء صف خاص لكل نوع من القوائم.

في تابع زيارة المعاملات، اجمعي المعاملات بترتيبها وأضيفي معامل الباقي في النهاية. يحتاج كل من `parameter` و`restParameter` إلى تابع زيارة يبني العقدة المناسبة.

```java
List<ASTNode> params = new ArrayList<>();
for (var param : ctx.parameter()) params.add(visit(param));
if (ctx.restParameter() != null) params.add(visit(ctx.restParameter()));
return new NodeList(params);
```

في تابع زيارة تعريف الدالة استخرجي القائمة ومرّريها إلى باني الدالة.

```java
List<ASTNode> params = visitList(ctx.parameters());
```

تعيد الأقواس الفارغة قائمة فارغة. إذا كانت القاعدة نفسها اختيارية فتحقّقوا من وجودها قبل استدعاء `visitList`. في الدالة السهمية ذات المعامل المفرد دون أقواس استخدموا `List.of(visit(ctx.identifier()))`. القائمة المعادة للقراءة فقط. لا تخزّنوا الغلاف `NodeList` داخل الشجرة، فطباعته تسبّب خطأ متعمّداً.

## التوليد والفحص

من جذر المشروع في PowerShell باستخدام JDK 23 ومكتبات ANTLR المرفقة، نفّذوا ما يلي بعد تعديل القواعد.

```powershell
java -jar lib/antlr-4.13.2-complete.jar -Dlanguage=Java -package generated -Xexact-output-dir -o src/generated src/grammar/JSLexer.g4
java -jar lib/antlr-4.13.2-complete.jar -Dlanguage=Java -package generated -visitor -Werror -Xexact-output-dir -lib src/generated -o src/generated src/grammar/JSParser.g4
.\tests\run_tests.ps1 -Part ast
.\tests\run_tests.ps1
```

يشغّل سكربت الاختبار التوليد في مجلد مؤقت. في IntelliJ اجعل `src` جذر المصادر وشغّل `app.ASTMain` مع الوسيط `tests/ast/01_patterns.js` من جذر المشروع. نقطة البدء `prog()` والوسم `#Program`.

لكل ملف `.js` في `tests/ast` أضف ملفاً بالاسم نفسه ينتهي بـ `.ast.txt`. قارن الخرج يدوياً مع Acorn قبل اعتماده. اختبر رفض الأخطاء دون طباعة شجرة. عند نهاية اليوم شارك اسم الفرع وآخر اختبار ناجح وأي مشكلة تحتاج مساعدة فيها.

## أول تجربة دمج في ٣١ كانون الأول

```javascript
function add(a, b) { let s = a + b; return s; }
```

الهدف ظهور المعاملين بالترتيب ثم التصريح والإرجاع داخل جسم الدالة، دون أي عقدة مؤقتة. سلّموا الكود والاختبارات والخرج وفقرة التقرير قبل الأحد ٣ كانون الثاني ٢٠٢٧ الساعة الثامنة مساءً.
