// case: missing_right_operand
// error-at: 3:5
1 + ;

// case: missing_left_operand
// error-at: 7:1
* 3;

// case: double_assign
// error-at: 11:5
a = = b;

// case: unclosed_paren
// error-at: 15:7
(1 + 2;

// case: conditional_missing_colon
// error-at: 19:6
a ? b;

// case: negative_base_pow
// error-at: 23:4
-2 ** 2;

// case: member_missing_name
// error-at: 27:3
a.;

// case: index_unclosed
// error-at: 31:4
a[1;

// case: call_double_comma
// error-at: 35:5
f(1,,2);

// case: consecutive_operators
// error-at: 39:5
a + * b;

// case: empty_parens
// error-at: 43:2
();

// case: prefix_decrement_on_unary
// error-at: 47:4
-- -x;
