// Invalid Exponentiation
a **;
** b;
a ** ** b;

// Invalid Multiplicative Expressions
a * / b;
a / % b;
a % * b;

// Invalid Shift Expressions
a <<;
a >>;
a >>>;
a << >> b;

// Invalid Relational Expressions
a <;
a >;
a <=;
a >=;
a in;
a instanceof;

// Invalid Equality Expressions
a ==;
a !=;
a ===;
a !==;

// Invalid Bitwise Expressions
a &;
a ^;
a |;
a & | b;
a ^ & b;

// Invalid Logical Expressions
a &&;
a ||;
a && || b;

// Invalid Nullish Coalescing
a ??;
?? b;

// Mixing Nullish with Logical Operators Without Parentheses
a ?? b || c;
a ?? b && c;
a || b ?? c;
a && b ?? c;

// Invalid Exponentiation with Unary Expression
-2 ** 2;