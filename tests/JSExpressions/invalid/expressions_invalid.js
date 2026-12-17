// Member Access and Indexing
// case: member_access_and_indexing_1
user.;

// case: member_access_and_indexing_2
user[];

// case: member_access_and_indexing_3
arr[0;

// case: member_access_and_indexing_4
user..name;

// case: member_access_and_indexing_5
.user;

// case: member_access_and_indexing_6
user[;

// Update Operators
// case: update_operators_1
++10;

// case: update_operators_2
10++;

// case: update_operators_3
--5;

// case: update_operators_4
5--;

// case: update_operators_5
++(x + y);

// case: update_operators_6
(x + y)++;

// Unary Operators
// case: unary_operators_1
!;

// case: unary_operators_2
typeof;

// case: unary_operators_3
void;

// case: unary_operators_4
delete;

// case: unary_operators_5
~;

// case: unary_operators_6
+x *;

// Exponentiation
// case: exponentiation_1
x **;

// case: exponentiation_2
** x;

// case: exponentiation_3
x ** ** y;

// case: exponentiation_4
-x ** 2;

// case: exponentiation_5
+x ** 2;

// Multiplicative and Additive
// case: multiplicative_and_additive_1
a +;

// case: multiplicative_and_additive_2
* b;

// case: multiplicative_and_additive_3
a / / b;

// case: multiplicative_and_additive_4
a *;

// case: multiplicative_and_additive_5
a %;

// case: multiplicative_and_additive_6
a + * b;

// case: multiplicative_and_additive_7
a - / b;

// case: multiplicative_and_additive_8
a * + ;

// Shift Operators
// case: shift_operators_1
a <<;

// case: shift_operators_2
a >>;

// case: shift_operators_3
a >>>;

// case: shift_operators_4
<< b;

// case: shift_operators_5
a + << b;

// Relational Operators
// case: relational_operators_1
a <;

// case: relational_operators_2
a >;

// case: relational_operators_3
a <=;

// case: relational_operators_4
a >=;

// case: relational_operators_5
a in;

// case: relational_operators_6
a instanceof;

// Equality Operators
// case: equality_operators_1
a ==;

// case: equality_operators_2
a !=;

// case: equality_operators_3
a ===;

// case: equality_operators_4
a !==;

// case: equality_operators_5
== b;

// Bitwise Operators
// case: bitwise_operators_1
a &;

// case: bitwise_operators_2
a ^;

// case: bitwise_operators_3
a |;

// case: bitwise_operators_4
& b;

// case: bitwise_operators_5
a & ^ b;

// Logical Operators
// case: logical_operators_1
a &&;

// case: logical_operators_2
a ||;

// case: logical_operators_3
&& b;

// case: logical_operators_4
a && || b;

// case: logical_operators_5
a || && b;

// Nullish Coalescing
// case: nullish_coalescing_1
a ??;

// case: nullish_coalescing_2
?? b;

// case: nullish_coalescing_3
a ?? b || c;

// case: nullish_coalescing_4
a || b ?? c;

// case: nullish_coalescing_5
a && b ?? c;

// case: nullish_coalescing_6
a ?? b && c;

// Conditional Operator
// case: conditional_operator_1
a ? b;

// case: conditional_operator_3
a ? : c;

// case: conditional_operator_4
a ? b :;

// case: conditional_operator_5
a ? b : c : d;

// Assignment Operators
// case: assignment_operators_1
= 10;

// case: assignment_operators_2
x +=;

// case: assignment_operators_3
x -=;

// case: assignment_operators_4
x *=;

// case: assignment_operators_5
x /=;

// case: assignment_operators_6
x %=;

// case: assignment_operators_7
x &=;

// case: assignment_operators_8
x |=;

// case: assignment_operators_9
x ^=;

// case: assignment_operators_10
x <<=;

// case: assignment_operators_11
x >>=;

// case: assignment_operators_12
x >>>=;

// case: assignment_operators_13
x **=;

// case: assignment_operators_14
x ??=;

// case: assignment_operators_15
x &&=;

// case: assignment_operators_16
x ||=;

// Invalid Assignment Targets
// case: invalid_assignment_targets_1
10 = x;

// case: invalid_assignment_targets_2
(x + y) = 10;

// case: invalid_assignment_targets_3
a + b = 20;

// case: invalid_assignment_targets_4
getValue() = 10;

// case: invalid_assignment_targets_5
++x = 5;

// Complex Invalid Expressions
// case: complex_invalid_expressions_1
a + * b;

// case: complex_invalid_expressions_2
a && || b;

// case: complex_invalid_expressions_3
a ? b : c : d;

// case: complex_invalid_expressions_4
a = ;

// case: complex_invalid_expressions_5
a ** ** b;

// case: complex_invalid_expressions_6
x + y += 10;

// Invalid assignment targets
// case: invalid_targets_1
10 = 20;

// case: invalid_targets_2
true = false;

// case: invalid_targets_3
++10;

// case: invalid_targets_4
10++;

// case: invalid_targets_5
a ?? b && c;

// case: invalid_targets_6
a || b ?? c;

// case: invalid_targets_7
getValue() = 10;

// case: invalid_targets_8
result = -x ** 2;

//await and invalid
// case: await_and_invalid_1
await;

// case: await_and_invalid_2
yield +;

// case: await_and_invalid_3
yield x +;

//advance
// case: advance_1
getValue()++;

// case: advance_2
++getValue();

// case: advance_3
(a + b)++;

// case: advance_4
++(a + b);
