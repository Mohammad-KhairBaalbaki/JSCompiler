// case: function_declaration_without_name
function (x) {
    return x;
}

// case: missing_opening_paren
function missingOpenParen x) {
    return x;
}

// case: missing_closing_paren
function missingCloseParen(x {
    return x;
}

// case: missing_function_body
function missingBody(x);

// case: empty_parameter_between_commas
function emptyParameter(a,,b) {
    return a;
}

// case: rest_parameter_not_last
function restNotLast(...items, last) {
    return items;
}

// case: rest_parameter_with_default
function restWithDefault(...items = []) {
    return items;
}

// case: rest_parameter_with_trailing_comma
function restTrailingComma(...items,) {
    return items;
}

// case: missing_default_value
function missingDefaultValue(value =) {
    return value;
}

// case: function_expression_without_body
const missingExpressionBody = function(x);

// case: invalid_function_expression_params
const invalidExpressionParameters = function(a,,b) {
    return a;
};

// case: arrow_function_without_body
const arrowMissingBody = x =>;

// case: arrow_function_without_arrow_token
const arrowMissingToken = x x + 1;

// case: arrow_function_invalid_params
const arrowInvalidParameters = (a b) => a + b;

// case: arrow_rest_parameter_not_last
const arrowRestNotLast = (first, ...rest, last) => first;

// case: arrow_rest_parameter_with_default
const arrowRestDefault = (...rest = []) => rest;

// case: arrow_rest_parameter_with_trailing_comma
const arrowRestTrailingComma = (...rest,) => rest;