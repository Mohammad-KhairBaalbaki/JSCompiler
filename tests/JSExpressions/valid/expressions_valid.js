//Member Access and Indexing
// case: Member Access and Indexing - x;
x;
// case: Member Access and Indexing - user.name;
user.name;
// case: Member Access and Indexing - user.profile.age;
user.profile.age;
// case: Member Access and Indexing - arr[0];
arr[0];
// case: Member Access and Indexing - arr[index];
arr[index];
// case: Member Access and Indexing - user.profile[0].name;
user.profile[0].name;
// case: Member Access and Indexing - matrix[0][1];
matrix[0][1];

// Function Calls
// case: Call with an argument
apply(x);
// case: Index and property access after a call
obj.method()[0].value;
// case: Assignment to a property of a call result
factory().value = 1;

// Update Operators
// case: Update Operators - ++x;
++x;
// case: Update Operators - --x;
--x;
// case: Update Operators - x++;
x++;
// case: Update Operators - x--;
x--;
// case: Update Operators - ++obj.value;
++obj.value;
// case: Update Operators - arr[index]++;
arr[index]++;

//Unary Operators
// case: Unary Operators - !x;
!x;
// case: Unary Operators - -x;
-x;
// case: Unary Operators - +x;
+x;
// case: Unary Operators - ~x;
~x;
// case: Unary Operators - typeof x;
typeof x;
// case: Unary Operators - void x;
void x;
// case: Unary Operators - delete obj.name;
delete obj.name;
// case: Unary Operators - delete arr[0];
delete arr[0];
// case: Unary Operators - !!x;
!!x;
// case: Unary Operators - -- -x;
-- -x;

//Exponentiation
// case: Exponentiation - x ** y;
x ** y;
// case: Exponentiation - x ** 2;
x ** 2;
// case: Exponentiation - x ** y ** z;
x ** y ** z;
// case: Exponentiation - x ** -y;
x ** -y;
// case: Exponentiation - (-x) ** 2;
(-x) ** 2;

//Multiplicative and Additive
// case: Multiplicative and Additive - a * b;
a * b;
// case: Multiplicative and Additive - a / b;
a / b;
// case: Multiplicative and Additive - a % b;
a % b;
// case: Multiplicative and Additive - a * b / c;
a * b / c;
// case: Multiplicative and Additive - a + b;
a + b;
// case: Multiplicative and Additive - a - b;
a - b;
// case: Multiplicative and Additive - a + b * c;
a + b * c;
// case: Multiplicative and Additive - a * b + c;
a * b + c;
// case: Multiplicative and Additive - a + b - c;
a + b - c;
// case: Multiplicative and Additive - (a + b) * c;
(a + b) * c;

//Shift Operators
// case: Shift Operators - x << 2;
x << 2;
// case: Shift Operators - x >> 2;
x >> 2;
// case: Shift Operators - x >>> 2;
x >>> 2;
// case: Shift Operators - a << b >> c;
a << b >> c;
// case: Shift Operators - a + b << c;
a + b << c;

//Relational Operators
// case: Relational Operators - x < y;
x < y;
// case: Relational Operators - x > y;
x > y;
// case: Relational Operators - x <= y;
x <= y;
// case: Relational Operators - x >= y;
x >= y;
// case: Relational Operators - x in obj;
x in obj;
// case: Relational Operators - x instanceof Object;
x instanceof Object;
// case: Relational Operators - a + b < c;
a + b < c;

//Equality Operators
// case: Equality Operators - x == y;
x == y;
// case: Equality Operators - x != y;
x != y;
// case: Equality Operators - x === y;
x === y;
// case: Equality Operators - x !== y;
x !== y;
// case: Equality Operators - a < b == c;
a < b == c;
// case: Equality Operators - a == b === c;
a == b === c;

//Bitwise Operators
// case: Bitwise Operators - a & b;
a & b;
// case: Bitwise Operators - a ^ b;
a ^ b;
// case: Bitwise Operators - a | b;
a | b;
// case: Bitwise Operators - a & b ^ c;
a & b ^ c;
// case: Bitwise Operators - a ^ b | c;
a ^ b | c;
// case: Bitwise Operators - a & b ^ c | d;
a & b ^ c | d;

//Nullish Coalescing
// case: Nullish Coalescing - a ?? b;
a ?? b;
// case: Nullish Coalescing - a ?? b ?? c;
a ?? b ?? c;
// case: Nullish Coalescing - a ?? (b || c);
a ?? (b || c);
// case: Nullish Coalescing - (a ?? b) || c;
(a ?? b) || c;
// case: Nullish Coalescing - a ?? (b && c);
a ?? (b && c);
// case: Nullish Coalescing - (a && b) ?? c;
(a && b) ?? c;

//Conditional Operator
// case: Conditional Operator - a ? b : c;
a ? b : c;
// case: Conditional Operator - x > 10 ? "big" : "small";
x > 10 ? "big" : "small";
// case: Conditional Operator - a ? b : c ? d : e;
a ? b : c ? d : e;
// case: Conditional Operator - a ? b ? c : d : e;
a ? b ? c : d : e;

//Assignment Operators
// case: Assignment Operators - x = 10;
x = 10;
// case: Assignment Operators - x += 5;
x += 5;
// case: Assignment Operators - x -= 5;
x -= 5;
// case: Assignment Operators - x *= 2;
x *= 2;
// case: Assignment Operators - x /= 2;
x /= 2;
// case: Assignment Operators - x %= 3;
x %= 3;

// case: Assignment Operators - x &= 3;
x &= 3;
// case: Assignment Operators - x |= 3;
x |= 3;
// case: Assignment Operators - x ^= 3;
x ^= 3;

// case: Assignment Operators - x <<= 2;
x <<= 2;
// case: Assignment Operators - x >>= 2;
x >>= 2;
// case: Assignment Operators - x >>>= 2;
x >>>= 2;

// case: Assignment Operators - x **= 2;
x **= 2;
// case: Assignment Operators - x ??= 10;
x ??= 10;
// case: Assignment Operators - x &&= true;
x &&= true;
// case: Assignment Operators - x ||= false;
x ||= false;

//Complex Expressions
// case: Complex Expressions - let result = a + b * c;
let result = a + b * c;
// case: Complex Expressions - let value = x > 10 ? x : 10;
let value = x > 10 ? x : 10;
// case: Complex Expressions - let total = a ?? b;
let total = a ?? b;
// case: Complex Expressions - let answer = a || b && c;
let answer = a || b && c;
// case: Complex Expressions - let result2 = x = y = 10;
let result2 = x = y = 10;
// case: Complex Expressions - let finalValue = a > b ? x = 10 : y = 20;
let finalValue = a > b ? x = 10 : y = 20;
// case: Complex Expressions - let score = a + b * c >= 100 && x !== 0;
let score = a + b * c >= 100 && x !== 0;
// case: Complex Expressions - let data = user.profile[0].age ?? 18;
let data = user.profile[0].age ?? 18;
