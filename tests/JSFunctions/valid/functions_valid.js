// ============================================================
// FUNCTIONS_VALID.js
// Valid Function Tests for JavaScript Parser (ANTLR)
// ============================================================


// 1. Function Declarations

// case: function_declaration_no_params
function greet() {
    return "Hello";
}

// case: function_declaration_one_param
function square(number) {
    return number * number;
}

// case: function_declaration_multiple_params
function add(a, b) {
    return a + b;
}


// 2. Default Parameters

// case: default_parameter_single
function welcome(name = "Guest") {
    return name;
}

// case: default_parameter_multiple
function calculate(a, b = 10, c = 20) {
    return a + b + c;
}


// 3. Rest Parameters

// case: rest_parameter_only
function collect(...items) {
    return items;
}

// case: rest_parameter_after_normal_param
function sum(first, ...remaining) {
    return first;
}


// 4. Trailing Comma

// case: trailing_comma_normal_params
function trailingComma(a, b,) {
    return a + b;
}

// case: trailing_comma_with_default_param
function defaultAndTrailing(a, b = 5,) {
    return a + b;
}


// 5. Anonymous Function Expression

// case: anonymous_function_expression
const anonymousFunction = function(x) {
    return x * 2;
};


// 6. Named Function Expression

// case: named_function_expression
const namedFunction = function calculateValue(x) {
    return x + 1;
};


// 7. Function Expressions with Default and Rest Parameters

// case: function_expression_default_and_trailing_comma
const configuredFunction = function(name = "Guest",) {
    return name;
};

// case: function_expression_rest_parameter
const restFunction = function(first, ...others) {
    return first;
};


// 8. Async Function Declaration

// case: async_function_declaration
async function fetchValue() {
    await loadData();
    return 1;
}


// 9. Async Function Expression

// case: async_function_expression
const asyncExpression = async function(value) {
    await processValue(value);
    return value;
};


// 10. Generator Function Declaration

// case: generator_function_declaration
function* numberGenerator() {
    yield 1;
    yield 2;
}


// 11. Generator Function Expression

// case: generator_function_expression
const generatorExpression = function* makeValues() {
    yield "A";
    yield "B";
};


// 12. Higher-Order Functions

// case: higher_order_function_callback_param
function applyOperation(callback, value) {
    return callback(value);
}

// case: higher_order_function_returning_function
function getMultiplier(factor) {
    return function(value) {
        return value * factor;
    };
}


// 13. IIFE (Immediately Invoked Function Expression)

// case: anonymous_iife
(function() {
    const localValue = 10;
    return localValue;
})();

// case: named_iife
(function namedIIFE(value) {
    return value;
})(5);


// 14. Arrow Functions

// case: arrow_function_single_param
const arrowOneParameter = x => x + 1;

// case: arrow_function_multiple_params
const arrowManyParameters = (a, b) => a + b;

// case: arrow_function_no_params
const arrowNoParameters = () => 10;


// 15. Arrow Functions with Default and Rest Parameters

// case: arrow_function_default_param
const arrowDefaultParameter = (value = 5) => value;

// case: arrow_function_rest_param
const arrowRestParameter = (...values) => values;


// 16. Arrow Function with Block Body

// case: arrow_function_block_body
const arrowBlockBody = (a, b) => {
    return a + b;
};


// 17. Arrow Function as Callback

// case: arrow_function_callback_single_param
const doubledValues = mapValues(x => x * 2);

// case: arrow_function_callback_no_params
const returnedArrow = getCallback(() => 42);


// 18. Nested Functions

// case: nested_function_declaration
function outer(value) {

    function inner(number) {
        return number + 1;
    }

    return inner(value);
}


// 19. Function Calls with Callback

// case: function_call_with_anonymous_callback
function callCallback(callback) {
    return callback();
}

callCallback(function() {
    return 7;
});


// End of Valid Tests