# القيم الأساسية والوحدات (ليال هزيم)

يبني PrimaryBuilder العقد الورقية Identifier وLiteral وThisExpression وSuper، والعقد المركّبة ArrayExpression وObjectExpression وProperty وSpreadElement وTemplateLiteral وImportExpression. ويبني ModuleBuilder عقد الاستيراد والتصدير. لكل بديل في القاعدتين JSPrimary وJSModules وسم خاص وتابع زيارة صريح.

قرارات التصميم:

- الفجوة في المصفوفة تُخزَّن null في موضعها، والفاصلة الأخيرة لا تضيف عنصراً. أما القيمة null المكتوبة فهي عقدة Literal.
- الأقواس لا تنتج عقدة لأن بنية الشجرة تحفظ الأولوية.
- TemplateLiteral يحفظ quasis وexpressions بالترتيب، وعدد quasis يزيد بواحد دائماً.
- import("n") تعبير له قيمة، لذلك هو بديل في primary، بخلاف تصريح import الذي لا يقع إلا في أعلى البرنامج.
- القوائم تنتقل بين توابع الزيارة داخل NodeList ثم تُفكّ بواسطة visitList، ولا تُخزَّن في الشجرة.

حدود معروفة: تحفظ Literal النص كما ورد في المصدر (مع علامتي الاقتباس والبادئة العددية) دون تحويله إلى قيمة، ويمثَّل التعبير النمطي Literal أيضاً. ويحفظ TemplateElement النص الخام raw فقط دون فك رموز الهروب.

الاختبارات: tests/ast/02_primary_modules.js وtests/ast/error_02_modules.js مع خرجهما المرجعي.
