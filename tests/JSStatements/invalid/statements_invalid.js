// case: if_missing_close_paren
// error-at: 1:11
if (x > 5 { x++; }

// case: if_missing_condition
// error-at: 1:5
if () { x++; }

// case: if_missing_body
// error-at: 1:12
if (x > 5) else { x = 1; }

// case: while_missing_parens
// error-at: 1:7
while x > 0 { x--; }

// case: for_missing_semicolon
// error-at: 1:16
for (let i = 0 i < 5; i++) { }

// case: for_extra_semicolon
// error-at: 1:23
for (i = 0; i < 5; i++; ) { }

// case: else_without_if
// error-at: 1:1
else { x = 1; }

// case: extra_close_brace
// error-at: 1:12
{ x = 1; } }

// case: break_with_value
// error-at: 1:19
while (a) { break 5; }

// case: return_missing_semicolon
// error-at: 1:25
function f() { return x }

// case: anonymous_function
// error-at: 1:1
function () { x = 1; };

// case: expression_missing_operand
// error-at: 1:5
x + ;

// case: variable_missing_name
// error-at: 1:5
let = 5;

// case: missing_semicolon
x + 5

// case: do_while_missing_semicolon
do { x++; } while (x < 10)

// case: unclosed_block
{
    let x = 1;
