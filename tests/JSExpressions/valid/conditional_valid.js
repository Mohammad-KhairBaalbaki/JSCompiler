// Simple Conditional Expressions
a ? b : c;
x > 10 ? "big" : "small";
isValid ? true : false;

// Nested Conditional: Right Associativity
a ? b : c ? d : e;
a ? b ? c : d : e;
a ? b : c ? d : e ? f : g;

// Conditional with Arithmetic
a + b > c ? x : y;
x * 2 > 10 ? x + 5 : x - 5;

// Conditional with Logical Operators
a && b ? c : d;
a || b ? c : d;

// Conditional with Nullish Coalescing
a ?? b ? c : d;
(a ?? b) ? c : d;

// Conditional with Assignment
a ? x = 10 : y = 20;
condition ? result = 1 : result = 0;

// Nested Conditional with Parentheses
a ? (b ? c : d) : e;
(a ? b : c) ? d : e;