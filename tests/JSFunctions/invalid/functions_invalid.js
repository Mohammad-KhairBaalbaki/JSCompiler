
// ============================================================
// FUNCTIONS_INVALID.js
// Invalid Function Tests for JavaScript Parser (ANTLR)
// ============================================================


// 1. Function Declaration Without Name

function (x) {
    return x;
}


// 2. Missing Opening Parenthesis

function missingOpenParen x) {
    return x;
}


// 3. Missing Closing Parenthesis

function missingCloseParen(x {
    return x;
}


// 4. Missing Function Body

function missingBody(x);


// 5. Empty Parameter Between Commas

function emptyParameter(a,,b) {
    return a;
}


// 6. Missing Parameter After Comma

function missingParameter(a,) {
    return a;
}


// 7. Rest Parameter Is Not Last

function restNotLast(...items, last) {
    return items;
}


// 8. Rest Parameter With Default Value

function restWithDefault(...items = []) {
    return items;
}


// 9. Rest Parameter With Trailing Comma

function restTrailingComma(...items,) {
    return items;
}


// 10. Missing Default Value

function missingDefaultValue(value =) {
    return value;
}


// 11. Function Expression Without Body

const missingExpressionBody = function(x);


// 12. Invalid Function Expression Parameters

const invalidExpressionParameters = function(a,,b) {
    return a;
};


// 13. Arrow Function Without Body

const arrowMissingBody = x =>;


// 14. Arrow Function Without Arrow Token

const arrowMissingToken = x x + 1;


// 15. Invalid Arrow Function Parameters

const arrowInvalidParameters = (a b) => a + b;


// 16. Rest Parameter Is Not Last in Arrow Function

const arrowRestNotLast = (first, ...rest, last) => first;


// 17. Rest Parameter With Default Value in Arrow Function

const arrowRestDefault = (...rest = []) => rest;


// 18. Rest Parameter With Trailing Comma in Arrow Function

const arrowRestTrailingComma = (...rest,) => rest;


// End of Invalid Tests
