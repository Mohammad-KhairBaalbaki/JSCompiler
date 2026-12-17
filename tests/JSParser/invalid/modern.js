// case: return_outside_function
return 1;

// case: break_outside_loop
break;

// case: continue_outside_loop
continue;

// case: switch_continue
switch (x) { case 1: continue; }

// case: await_in_function
function f() { await work(); }

// case: nested_await
async function f() { function g() { await work(); } }

// case: nested_yield
function* f() { const g = () => { yield 1; }; }

// case: top_level_yield
yield 1;

// case: break_cross_function
while (x) { function f() { break; } }

// case: unbraced_declaration
if (x) let a = 1;

// case: invalid_label
label: { continue label; }

// case: throw_line_break
throw
new Error();

// case: incomplete_template
const s = `hello ${}`;

// case: optional_assignment
obj?.child.value = 2;

// case: missing_binding_value
let [x];

// case: nested_import
function f() { import x from "x"; }

// case: invalid_class
class A extends {}

// case: malformed_for_of
for (const x of ) {}

// case: duplicate_default
switch (x) { default: break; default: break; }

// case: standalone_super
super.x;

// case: base_constructor
class Base { constructor() { super(); } }

// case: for_await_in
async function f() { for await (let key in obj) {} }

// case: optional_update
obj?.value++;

// case: nullish_mixed
a ?? b || c;

// case: invalid_update
f()++;

// case: incomplete_assignment
let bad = x = ;
