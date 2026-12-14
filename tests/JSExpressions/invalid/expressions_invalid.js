// Member Access and Indexing
// case: Member Access and Indexing - user.;
user.;
// case: Member Access and Indexing - user[];
user[];
// case: Member Access and Indexing - arr[0;
arr[0;
// case: Member Access and Indexing - user..name;
user..name;
// case: Member Access and Indexing - .user;
.user;
// case: Member Access and Indexing - user[;
user[;

// Update Operators
// case: Update Operators - ++10;
++10;
// case: Update Operators - 10++;
10++;
// case: Update Operators - --5;
--5;
// case: Update Operators - 5--;
5--;
// case: Update Operators - ++(x + y);
++(x + y);
// case: Update Operators - (x + y)++;
(x + y)++;
// case: Postfix update on a call result
getValue()++;

// Unary Operators
// case: Unary Operators - !;
!;
// case: Unary Operators - typeof;
typeof;
// case: Unary Operators - void;
void;
// case: Unary Operators - delete;
delete;
// case: Unary Operators - ~;
~;
// case: Unary Operators - +x *;
+x *;

// Exponentiation
// case: Exponentiation - x **;
x **;
// case: Exponentiation - ** x;
** x;
// case: Exponentiation - x ** ** y;
x ** ** y;
// case: Exponentiation - -x ** 2;
-x ** 2;
// case: Exponentiation - +x ** 2;
+x ** 2;

// Multiplicative and Additive
// case: Multiplicative and Additive - a +;
a +;
// case: Multiplicative and Additive - * b;
* b;
// case: Multiplicative and Additive - a / / b;
a / / b;
// case: Multiplicative and Additive - a *;
a *;
// case: Multiplicative and Additive - a %;
a %;
// case: Multiplicative and Additive - a + * b;
a + * b;
// case: Multiplicative and Additive - a - / b;
a - / b;
// case: Multiplicative and Additive - a * + b;
a * + b;

// Shift Operators
// case: Shift Operators - a <<;
a <<;
// case: Shift Operators - a >>;
a >>;
// case: Shift Operators - a >>>;
a >>>;
// case: Shift Operators - << b;
<< b;
// case: Shift Operators - a + << b;
a + << b;

// Relational Operators
// case: Relational Operators - a <;
a <;
// case: Relational Operators - a >;
a >;
// case: Relational Operators - a <=;
a <=;
// case: Relational Operators - a >=;
a >=;
// case: Relational Operators - a in;
a in;
// case: Relational Operators - a instanceof;
a instanceof;

// Equality Operators
// case: Equality Operators - a ==;
a ==;
// case: Equality Operators - a !=;
a !=;
// case: Equality Operators - a ===;
a ===;
// case: Equality Operators - a !==;
a !==;
// case: Equality Operators - == b;
== b;

// Bitwise Operators
// case: Bitwise Operators - a &;
a &;
// case: Bitwise Operators - a ^;
a ^;
// case: Bitwise Operators - a |;
a |;
// case: Bitwise Operators - & b;
& b;
// case: Bitwise Operators - a & ^ b;
a & ^ b;

// Logical Operators
// case: Logical Operators - a &&;
a &&;
// case: Logical Operators - a ||;
a ||;
// case: Logical Operators - && b;
&& b;
// case: Logical Operators - a && || b;
a && || b;
// case: Logical Operators - a || && b;
a || && b;

// Nullish Coalescing
// case: Nullish Coalescing - a ??;
a ??;
// case: Nullish Coalescing - ?? b;
?? b;
// case: Nullish Coalescing - a ?? b || c;
a ?? b || c;
// case: Nullish Coalescing - a || b ?? c;
a || b ?? c;
// case: Nullish Coalescing - a && b ?? c;
a && b ?? c;
// case: Nullish Coalescing - a ?? b && c;
a ?? b && c;

// Conditional Operator
// case: Conditional Operator - a ? b;
a ? b;
// case: Conditional Operator - a : b;
a : b;
// case: Conditional Operator - a ? : c;
a ? : c;
// case: Conditional Operator - a ? b :;
a ? b :;
// case: Conditional Operator - a ? b : c : d;
a ? b : c : d;

// Assignment Operators
// case: Assignment Operators - = 10;
= 10;
// case: Assignment Operators - x +=;
x +=;
// case: Assignment Operators - x -=;
x -=;
// case: Assignment Operators - x *=;
x *=;
// case: Assignment Operators - x /=;
x /=;
// case: Assignment Operators - x %=;
x %=;
// case: Assignment Operators - x &=;
x &=;
// case: Assignment Operators - x |=;
x |=;
// case: Assignment Operators - x ^=;
x ^=;
// case: Assignment Operators - x <<=;
x <<=;
// case: Assignment Operators - x >>=;
x >>=;
// case: Assignment Operators - x >>>=;
x >>>=;
// case: Assignment Operators - x **=;
x **=;
// case: Assignment Operators - x ??=;
x ??=;
// case: Assignment Operators - x &&=;
x &&=;
// case: Assignment Operators - x ||=;
x ||=;

// Invalid Assignment Targets
// case: Invalid Assignment Targets - 10 = x;
10 = x;
// case: Invalid Assignment Targets - (x + y) = 10;
(x + y) = 10;
// case: Invalid Assignment Targets - a + b = 20;
a + b = 20;
// case: Invalid Assignment Targets - getValue() = 10;
getValue() = 10;
// case: Invalid Assignment Targets - ++x = 5;
++x = 5;

// Complex Invalid Expressions
// case: Complex Invalid Expressions - a + * b;
a + * b;
// case: Complex Invalid Expressions - a && || b;
a && || b;
// case: Complex Invalid Expressions - a ? b : c : d;
a ? b : c : d;
// case: Complex Invalid Expressions - a = ;
a = ;
// case: Complex Invalid Expressions - a ** ** b;
a ** ** b;
// case: Complex Invalid Expressions - x + y += 10;
x + y += 10;
