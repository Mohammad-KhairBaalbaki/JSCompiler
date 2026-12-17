//Member Access and Indexing
x;
user.name;
user.profile.age;
arr[0];
arr[index];
user.profile[0].name;
matrix[0][1];
getUser().profile.name;
user.getProfile().name;
api.users[0].getName();
a.b[0](1).c;
getFactory()().value;

// Update Operators
++x;
--x;
x++;
x--;
++obj.value;
arr[index]++;

//Unary Operators
!x;
-x;
+x;
~x;
typeof x;
void x;
delete obj.name;
delete arr[0];
!!x;

//Exponentiation
x ** y;
x ** 2;
x ** y ** z;
x ** -y;
(-x) ** 2;

//Multiplicative and Additive
a * b;
a / b;
a % b;
a * b / c;
a + b;
a - b;
a + b * c;
a * b + c;
a + b - c;
(a + b) * c;

//Shift Operators
x << 2;
x >> 2;
x >>> 2;
a << b >> c;
a + b << c;

//Relational Operators
x < y;
x > y;
x <= y;
x >= y;
x in obj;
x instanceof Object;
a + b < c;

//Equality Operators
x == y;
x != y;
x === y;
x !== y;
a < b == c;
a == b === c;

//Bitwise Operators
a & b;
a ^ b;
a | b;
a & b ^ c;
a ^ b | c;
a & b ^ c | d;

//Nullish Coalescing
a ?? b;
a ?? b ?? c;
a ?? (b || c);
(a ?? b) || c;
a ?? (b && c);
(a && b) ?? c;

//Conditional Operator
a ? b : c;
x > 10 ? "big" : "small";
a ? b : c ? d : e;
a ? b ? c : d : e;

//Assignment Operators
x = 10;
x += 5;
x -= 5;
x *= 2;
x /= 2;
x %= 3;

x &= 3;
x |= 3;
x ^= 3;

x <<= 2;
x >>= 2;
x >>>= 2;

x **= 2;
x ??= 10;
x &&= true;
x ||= false;

//Complex Expressions
let result = a + b * c;
let value = x > 10 ? x : 10;
let total = a ?? b;
let answer = a || b && c;
let result2 = x = y = 10;
let finalValue = a > b ? x = 10 : y = 20;
let score = a + b * c >= 100 && x !== 0;
let data = user.profile[0].age ?? 18;

// Member access after function call
getValue().name = 10;

// Parenthesized unary expression with exponentiation
result = (-x) ** 2;// Member access after function call
getValue().name = 10;

// Parenthesized unary expression with exponentiation
result = (-x) ** 2;

//await and yield
await x;
await x + 1;
await foo();
await x * y;
function* values() {
    yield;
    yield x;
    yield x + 1;
    yield x = 10;
}

//advance
a + b * c ** d;
a << b + c;
a < b == c;
a & b | c ^ d;
a || b && c;
getValue().name = 10;
getValue()[0] = 20;
obj.method().value++;
++obj.method().value;
