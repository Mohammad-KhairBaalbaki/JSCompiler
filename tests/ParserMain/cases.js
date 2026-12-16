// case: hashbang_division
#!/usr/bin/env node
let x /* comment */ = 8 / 2;

// case: syntax_error_position
// comment
let = 5;

// case: illegal_character
let x = @;

// case: trailing_token
let x = 1;
)
