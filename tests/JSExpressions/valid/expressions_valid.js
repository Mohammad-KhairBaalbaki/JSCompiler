//Member Access and Indexing
// case: member_access_and_indexing_1
x;

// case: member_access_and_indexing_2
user.name;

// case: member_access_and_indexing_3
user.profile.age;

// case: member_access_and_indexing_4
arr[0];

// case: member_access_and_indexing_5
arr[index];

// case: member_access_and_indexing_6
user.profile[0].name;

// case: member_access_and_indexing_7
matrix[0][1];

// case: member_access_and_indexing_8
getUser().profile.name;

// case: member_access_and_indexing_9
user.getProfile().name;

// case: member_access_and_indexing_10
api.users[0].getName();

// case: member_access_and_indexing_11
a.b[0](1).c;

// case: member_access_and_indexing_12
getFactory()().value;

// Update Operators
// case: update_operators_1
++x;

// case: update_operators_2
--x;

// case: update_operators_3
x++;

// case: update_operators_4
x--;

// case: update_operators_5
++obj.value;

// case: update_operators_6
arr[index]++;

//Unary Operators
// case: unary_operators_1
!x;

// case: unary_operators_2
-x;

// case: unary_operators_3
+x;

// case: unary_operators_4
~x;

// case: unary_operators_5
typeof x;

// case: unary_operators_6
void x;

// case: unary_operators_7
delete obj.name;

// case: unary_operators_8
delete arr[0];

// case: unary_operators_9
!!x;

//Exponentiation
// case: exponentiation_1
x ** y;

// case: exponentiation_2
x ** 2;

// case: exponentiation_3
x ** y ** z;

// case: exponentiation_4
x ** -y;

// case: exponentiation_5
(-x) ** 2;

//Multiplicative and Additive
// case: multiplicative_and_additive_1
a * b;

// case: multiplicative_and_additive_2
a / b;

// case: multiplicative_and_additive_3
a % b;

// case: multiplicative_and_additive_4
a * b / c;

// case: multiplicative_and_additive_5
a + b;

// case: multiplicative_and_additive_6
a - b;

// case: multiplicative_and_additive_7
a + b * c;

// case: multiplicative_and_additive_8
a * b + c;

// case: multiplicative_and_additive_9
a + b - c;

// case: multiplicative_and_additive_10
(a + b) * c;

//Shift Operators
// case: shift_operators_1
x << 2;

// case: shift_operators_2
x >> 2;

// case: shift_operators_3
x >>> 2;

// case: shift_operators_4
a << b >> c;

// case: shift_operators_5
a + b << c;

//Relational Operators
// case: relational_operators_1
x < y;

// case: relational_operators_2
x > y;

// case: relational_operators_3
x <= y;

// case: relational_operators_4
x >= y;

// case: relational_operators_5
x in obj;

// case: relational_operators_6
x instanceof Object;

// case: relational_operators_7
a + b < c;

//Equality Operators
// case: equality_operators_1
x == y;

// case: equality_operators_2
x != y;

// case: equality_operators_3
x === y;

// case: equality_operators_4
x !== y;

// case: equality_operators_5
a < b == c;

// case: equality_operators_6
a == b === c;

//Bitwise Operators
// case: bitwise_operators_1
a & b;

// case: bitwise_operators_2
a ^ b;

// case: bitwise_operators_3
a | b;

// case: bitwise_operators_4
a & b ^ c;

// case: bitwise_operators_5
a ^ b | c;

// case: bitwise_operators_6
a & b ^ c | d;

//Nullish Coalescing
// case: nullish_coalescing_1
a ?? b;

// case: nullish_coalescing_2
a ?? b ?? c;

// case: nullish_coalescing_3
a ?? (b || c);

// case: nullish_coalescing_4
(a ?? b) || c;

// case: nullish_coalescing_5
a ?? (b && c);

// case: nullish_coalescing_6
(a && b) ?? c;

//Conditional Operator
// case: conditional_operator_1
a ? b : c;

// case: conditional_operator_2
x > 10 ? "big" : "small";

// case: conditional_operator_3
a ? b : c ? d : e;

// case: conditional_operator_4
a ? b ? c : d : e;

//Assignment Operators
// case: assignment_operators_1
x = 10;

// case: assignment_operators_2
x += 5;

// case: assignment_operators_3
x -= 5;

// case: assignment_operators_4
x *= 2;

// case: assignment_operators_5
x /= 2;

// case: assignment_operators_6
x %= 3;

// case: assignment_operators_7
x &= 3;

// case: assignment_operators_8
x |= 3;

// case: assignment_operators_9
x ^= 3;

// case: assignment_operators_10
x <<= 2;

// case: assignment_operators_11
x >>= 2;

// case: assignment_operators_12
x >>>= 2;

// case: assignment_operators_13
x **= 2;

// case: assignment_operators_14
x ??= 10;

// case: assignment_operators_15
x &&= true;

// case: assignment_operators_16
x ||= false;

//Complex Expressions
// case: complex_expressions_1
let result = a + b * c;

// case: complex_expressions_2
let value = x > 10 ? x : 10;

// case: complex_expressions_3
let total = a ?? b;

// case: complex_expressions_4
let answer = a || b && c;

// case: complex_expressions_5
let result2 = x = y = 10;

// case: complex_expressions_6
let finalValue = a > b ? x = 10 : y = 20;

// case: complex_expressions_7
let score = a + b * c >= 100 && x !== 0;

// case: complex_expressions_8
let data = user.profile[0].age ?? 18;

// Member access after function call
// case: member_access_after_function_call_1
getValue().name = 10;

// Parenthesized unary expression with exponentiation
// case: parenthesized_unary_expression_with_exponentiation_1
result = (-x) ** 2;

// case: parenthesized_unary_expression_with_exponentiation_2
getValue().name = 10;

// Parenthesized unary expression with exponentiation
// case: parenthesized_unary_expression_with_exponentiation_3
result = (-x) ** 2;

//await and yield
// case: await_and_yield_1
await x;

// case: await_and_yield_2
await x + 1;

// case: await_and_yield_3
await foo();

// case: await_and_yield_4
await x * y;

// case: await_and_yield_5
function* values() {
    yield;
    yield x;
    yield x + 1;
    yield x = 10;
}

//advance
// case: advance_1
a + b * c ** d;

// case: advance_2
a << b + c;

// case: advance_3
a < b == c;

// case: advance_4
a & b | c ^ d;

// case: advance_5
a || b && c;

// case: advance_6
getValue().name = 10;

// case: advance_7
getValue()[0] = 20;

// case: advance_8
obj.method().value++;

// case: advance_9
++obj.method().value;
