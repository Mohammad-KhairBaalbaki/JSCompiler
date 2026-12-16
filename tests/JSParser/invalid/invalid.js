// case: syntax_error_after_comment
// comment
let = 5;
// error-at: 1:5

// case: const_without_initializer
const x;

// case: incomplete_program
let x = ;

// case: unexpected_closing_paren
let x = 10;
)
