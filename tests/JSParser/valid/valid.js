// case: comment_only
// comment
// tree: (program <EOF>)

// case: empty_program

// case: multiple_declarators
let x = 1, y = 2;

// case: multiple_statements
let x = 10;
const y = 20;
x + y;

// case: program_with_block
let x = 10;

{
    let y = 20;
    x + y;
}

// case: single_statement
let x = 10;
