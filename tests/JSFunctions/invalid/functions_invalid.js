// ============================================================
// FUNCTIONS_INVALID.js
// Invalid Function Tests for JavaScript Parser (ANTLR)
// ============================================================


// 1. Function Declaration Without Name

// case: function_declaration_without_name
function (x) {
    return x;
}


// 2. Missing Opening Parenthesis

// case: missing_opening_paren
function missingOpenParen x) {
    return x;
}


// 3. Missing Closing Parenthesis

// case: missing_closing_paren
function missingCloseParen(x {
    return x;
}


// 4. Missing Function Body

// case: missing_function_body
function missingBody(x);


// 5. Empty Parameter Between Commas

// case: empty_parameter_between_commas
function emptyParameter(a,,b) {
    return a;
}


// 6. Missing Parameter After Comma

// case: missing_parameter_after_comma
function missingParameter(a,) {
    return a;
}


// 7. Rest Parameter Is Not Last

// case: rest_parameter_not_last
function restNotLast(...items, last) {
    return items;
}


// 8. Rest Parameter With Default Value

// case: rest_parameter_with_default
function restWithDefault(...items = []) {
    return items;
}


// 9. Rest Parameter With Trailing Comma

// case: rest_parameter_with_trailing_comma
function restTrailingComma(...items,) {
    return items;
}


// 10. Missing Default Value

// case: missing_default_value
function missingDefaultValue(value =) {
    return value;
}


// 11. Function Expression Without Body

// case: function_expression_without_body
const missingExpressionBody = function(x);


// 12. Invalid Function Expression Parameters

// case: invalid_function_expression_params
const invalidExpressionParameters = function(a,,b) {
    return a;
};


// 13. Arrow Function Without Body

// case: arrow_function_without_body
const arrowMissingBody = x =>;


// 14. Arrow Function Without Arrow Token

// case: arrow_function_without_arrow_token
const arrowMissingToken = x x + 1;


// 15. Invalid Arrow Function Parameters

// case: arrow_function_invalid_params
const arrowInvalidParameters = (a b) => a + b;


// 16. Rest Parameter Is Not Last in Arrow Function

// case: arrow_rest_parameter_not_last
const arrowRestNotLast = (first, ...rest, last) => first;


// 17. Rest Parameter With Default Value in Arrow Function

// case: arrow_rest_parameter_with_default
const arrowRestDefault = (...rest = []) => rest;


// 18. Rest Parameter With Trailing Comma in Arrow Function

// case: arrow_rest_parameter_with_trailing_comma
const arrowRestTrailingComma = (...rest,) => rest;


// End of Invalid Tests