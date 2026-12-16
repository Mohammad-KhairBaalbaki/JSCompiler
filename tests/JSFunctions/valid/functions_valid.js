
// ============================================================
// FUNCTIONS_VALID.js
// Valid Function Tests for JavaScript Parser (ANTLR)
// ============================================================


// 1. Function Declarations

function greet() {
    return "Hello";
}

function square(number) {
    return number * number;
}

function add(a, b) {
    return a + b;
}


// 2. Default Parameters

function welcome(name = "Guest") {
    return name;
}

function calculate(a, b = 10, c = 20) {
    return a + b + c;
}


// 3. Rest Parameters

function collect(...items) {
    return items;
}

function sum(first, ...remaining) {
    return first;
}


// 4. Trailing Comma

function trailingComma(a, b,) {
    return a + b;
}

function defaultAndTrailing(a, b = 5,) {
    return a + b;
}


// 5. Anonymous Function Expression

const anonymousFunction = function(x) {
    return x * 2;
};


// 6. Named Function Expression

const namedFunction = function calculateValue(x) {
    return x + 1;
};


// 7. Function Expressions with Default and Rest Parameters

const configuredFunction = function(name = "Guest",) {
    return name;
};

const restFunction = function(first, ...others) {
    return first;
};


// 8. Async Function Declaration

async function fetchValue() {
    await loadData();
    return 1;
}


// 9. Async Function Expression

const asyncExpression = async function(value) {
    await processValue(value);
    return value;
};


// 10. Generator Function Declaration

function* numberGenerator() {
    yield 1;
    yield 2;
}


// 11. Generator Function Expression

const generatorExpression = function* makeValues() {
    yield "A";
    yield "B";
};


// 12. Higher-Order Functions

function applyOperation(callback, value) {
    return callback(value);
}

function getMultiplier(factor) {
    return function(value) {
        return value * factor;
    };
}


// 13. IIFE (Immediately Invoked Function Expression)

(function() {
    const localValue = 10;
    return localValue;
})();

(function namedIIFE(value) {
    return value;
})(5);


// 14. Arrow Functions

const arrowOneParameter = x => x + 1;

const arrowManyParameters = (a, b) => a + b;

const arrowNoParameters = () => 10;


// 15. Arrow Functions with Default and Rest Parameters

const arrowDefaultParameter = (value = 5) => value;

const arrowRestParameter = (...values) => values;


// 16. Arrow Function with Block Body

const arrowBlockBody = (a, b) => {
    return a + b;
};


// 17. Arrow Function as Callback

const doubledValues = mapValues(x => x * 2);

const returnedArrow = getCallback(() => 42);


// 18. Nested Functions

function outer(value) {

    function inner(number) {
        return number + 1;
    }

    return inner(value);
}


// 19. Function Calls with Callback

function callCallback(callback) {
    return callback();
}

callCallback(function() {
    return 7;
});


// End of Valid Tests
