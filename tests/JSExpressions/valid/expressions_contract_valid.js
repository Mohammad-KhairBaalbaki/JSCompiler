// case: identifier
// shape: x
x;

// case: number
// shape: 42
42;

// case: add_mul_precedence
// shape: (1 + (2 * 3))
1 + 2 * 3;

// case: div_left
// shape: ((8 / 4) / 2)
8 / 4 / 2;

// case: sub_left
// shape: ((10 - 4) - 3)
10 - 4 - 3;

// case: pow_right
// shape: (2 ** (3 ** 2))
2 ** 3 ** 2;

// case: and_before_or
// shape: ((a && b) || c)
a && b || c;

// case: or_and
// shape: (a || (b && c))
a || b && c;

// case: conditional_right
// shape: (a ? 1 : (b ? 2 : 3))
a ? 1 : b ? 2 : 3;

// case: assign_right
// shape: (a = (b = 3))
a = b = 3;

// case: conditional_branch_assign
// shape: (a ? b : (c = d))
a ? b : c = d;

// case: member_index_call
// shape: ((((a . b) [ 0 ]) (( 1 ))) . c)
a.b[0](1).c;

// case: plus_assign
// shape: (x += 2)
x += 2;

// case: minus_assign
// shape: (x -= 1)
x -= 1;

// case: typeof_member_eq
// shape: ((typeof (obj . x)) == "number")
typeof obj.x == "number";

// case: relational_equality
// shape: ((a < b) == (c > d))
a < b == c > d;

// case: not_and
// shape: ((! a) && b)
!a && b;

// case: postfix
// shape: (i ++)
i++;

// case: prefix
// shape: (++ i)
++i;

// case: unary_nested
// shape: (- (- x))
- -x;

// case: pow_negative_right
// shape: (2 ** (- 2))
2 ** -2;

// case: paren_negative_pow
(-2) ** 2;

// case: paren_group
(a + b) * c;

// case: call_two_args
f(1, x + 2);

// case: call_no_args
f();

// case: index_assign
// shape: ((arr [ i ]) = 5)
arr[i] = 5;

// case: strict_equality
// shape: ((a === b) !== c)
a === b !== c;

// case: mod
// shape: ((a % b) * c)
a % b * c;
