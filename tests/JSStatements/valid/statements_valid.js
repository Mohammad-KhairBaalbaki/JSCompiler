// case: if_else
// tree: (ifStatement if ( (expression x > 5) ) (statement (block { (statement (expressionStatement (expression x ++) (statementEnd ;))) })) else (statement (block { (statement (expressionStatement (expression x --) (statementEnd ;))) })))
if (x > 5) { x++; } else { x--; }

// case: dangling_else
// tree: (statement (ifStatement if ( (expression a) ) (statement (ifStatement if ( (expression b) ) (statement (expressionStatement (expression x ++) (statementEnd ;))) else (statement (expressionStatement (expression x --) (statementEnd ;)))))))
if (a) if (b) x++; else x--;

// case: else_if_chain
// tree: else (statement (ifStatement if ( (expression b) ) (statement (expressionStatement (expression x = 2) (statementEnd ;))) else (statement (expressionStatement (expression x = 3) (statementEnd ;)))))
if (a) x = 1; else if (b) x = 2; else x = 3;

// case: while_loop
// tree: (whileStatement while ( (expression x > 0) ) (statement (block { (statement (expressionStatement (expression x --) (statementEnd ;))) })))
while (x > 0) { x--; }

// case: do_while_loop
// tree: (doWhileStatement do (statement (block { (statement (expressionStatement (expression x ++) (statementEnd ;))) })) while ( (expression x < 10) ) (statementEnd ;))
do { x++; } while (x < 10);

// case: for_let_header
// tree: (forStatement for ( (forInit (variableDeclaration let i = 0)) ; (expression i < 5) ; (expression i ++) ) (statement (block { (statement (expressionStatement (expression console . log ( i )) (statementEnd ;))) })))
for (let i = 0; i < 5; i++) { console.log(i); }

// case: for_expression_init
// tree: (forStatement for ( (forInit (expression i = 0)) ; (expression i < n) ; (expression i ++) ) (statement (expressionStatement (expression total = total + i) (statementEnd ;))))
for (i = 0; i < n; i++) total = total + i;

// case: for_empty_header
// tree: (forStatement for ( ; ; ) (statement (block { (statement (breakStatement break (statementEnd ;))) })))
for (;;) { break; }

// case: for_partial_header
// tree: (forStatement for ( ; (expression i < 3) ; ) (statement (expressionStatement (expression i ++) (statementEnd ;))))
for (; i < 3;) i++;

// case: nested_blocks
// tree: (block { (statement (variableDeclaration let x = 1) (statementEnd ;)) (statement (block { (statement (expressionStatement (expression x = 2) (statementEnd ;))) (statement (block { (statement (emptyStatement ;)) })) })) })
{
    let x = 1;
    {
        x = 2;
        {
            ;
        }
    }
}

// case: assignment
// tree: (statement (expressionStatement (expression x = 20) (statementEnd ;)))
// not-tree: variableDeclaration
x = 20;

// case: return_break_continue
// tree: (ifStatement if ( (expression a > 5) ) (statement (breakStatement break (statementEnd ;))))
// tree: (statement (continueStatement continue (statementEnd ;)))
// tree: (statement (returnStatement return (expression a) (statementEnd ;)))
function find(a) {
    while (a > 0) {
        if (a > 5) break;
        a--;
        continue;
    }
    return a;
}

// case: return_empty
// tree: (returnStatement return (statementEnd ;))
function stop() { return; }

// case: sum_function
// tree: (returnStatement return (expression a + b) (statementEnd ;))
function sum(a, b) { return a + b; }

// case: empty_statements
// tree: (statement (emptyStatement ;)) (statement (emptyStatement ;))
;;

// case: iife
// tree: (statement (expressionStatement (expression ( function ( ) { x = 1 ; } ) ( )) (statementEnd ;)))
(function () { x = 1; })();

// case: function_then_semicolon
// tree: (statement (functionDeclaration function (identifier f)
// tree: (statement (emptyStatement ;))
// not-tree: expressionStatement
function f() {};

// case: mixed_program
// tree: (statement (continueStatement continue (statementEnd ;)))
// tree: (doWhileStatement do (statement (block { (statement (expressionStatement (expression total --) (statementEnd ;))) })) while ( (expression total > 0) ) (statementEnd ;))
let total = 0;
for (let i = 0; i < 10; i++) {
    if (i > 5) {
        continue;
    } else {
        total = total + i;
    }
}
/* comment */
do {
    total--;
} while (total > 0);

// case: block_statement
// tree: (block { (statement (variableDeclaration let x = 10) (statementEnd ;)) })
{
    let x = 10;
}

// case: expression_statement
// tree: (statement (expressionStatement (expression x + 5) (statementEnd ;)))
x + 5;

// case: function_statement
// tree: (statement (functionDeclaration function (identifier greet)
function greet() {
}

// case: variable_statement
// tree: (statement (variableDeclaration let x = 10) (statementEnd ;))
let x = 10;

// case: class_empty
// tree: (statement (classDeclaration class (identifier Empty)
class Empty {}

// case: class_extends
// tree: (statement (classDeclaration class (identifier Dog) (classBody extends
class Dog extends Animal {
    constructor(name) { super(name); }
    speak() { return this.name; }
}

// case: class_static_method
class MathUtil { static add(a, b) { return a + b; } }

// case: class_field
class Counter { count = 0; increment() { this.count++; } }

// case: class_get_set
class Person {
    get name() { return this._name; }
    set name(v) { this._name = v; }
}

// case: class_private_field
class Box { #value = 1; read() { return this.#value; } }

// case: class_async_generator_methods
class Store { async load() { await work(); } *items() { yield 1; } }

// case: class_static_block
class Config { static { init(); } }

// case: class_expression
// not-tree: classDeclaration
const Animal = class { speak() { return 1; } };

// case: class_in_block
// tree: (block { (statement (classDeclaration
{ class Inner {} }

// case: class_extends_call
class Base extends mixin(A, B) {}

// case: class_super_method
class Cat extends Animal { speak() { return super.speak(); } }

// case: class_new_instance
const d = new Dog("rex");
