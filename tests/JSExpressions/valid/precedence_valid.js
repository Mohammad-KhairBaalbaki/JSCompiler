// Update Operators
++x;
--x;
x++;
x--;
++obj.value;
arr[index]++;

// Unary Operators
!x;
-x;
+x;
~x;
typeof x;
void x;
delete obj.name;
delete arr[0];
!!x;

// Exponentiation
x ** y;
x ** 2;
x ** y ** z;
x ** -y;
(-x) ** 2;

// Shift Operators
x << 2;
x >> 2;
x >>> 2;
a << b >> c;
a + b << c;

// Relational Operators
x < y;
x > y;
x <= y;
x >= y;
x in obj;
x instanceof Object;
a + b < c;

// Equality Operators
x == y;
x != y;
x === y;
x !== y;
a < b == c;
a == b === c;

// Bitwise Operators
a & b;
a ^ b;
a | b;
a & b ^ c;
a ^ b | c;
a & b ^ c | d;

// Logical Operators
a && b;
a || b;
a || b && c;

// Nullish Coalescing
a ?? b;
a ?? b ?? c;
a ?? (b || c);
(a ?? b) || c;
a ?? (b && c);
(a && b) ?? c;