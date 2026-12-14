// Missing Assignment Target
= 10;
+= 5;
*= 2;

// Missing Assignment Value
x =;
x +=;
x -=;
x *=;
x /=;
x %=;

// Missing Right Side
x &=;
x |=;
x ^=;
x <<=;
x >>=;
x >>>=;
x **=;
x ??=;
x &&=;
x ||=;

// Invalid Assignment Expressions
x = +;
x = a +;
x = a * / b;

// Invalid Assignment Targets
10 = 20;
true = false;
(a + b) = c;