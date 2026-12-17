// case: classes
class Person {
    #age = 0;
    constructor(name) { this.name = name; }
    get age() { return this.#age; }
    set age(value) { this.#age = value; }
    static create(name) { return new Person(name); }
}
class Student extends Person {
    constructor(name) { super(name); }
    greet() { return super.greet() + this.name; }
}
const Box = class { static count = 0; };

// case: exceptions
try { throw new Error("bad"); } catch { debugger; }

// case: loops_and_labels
outer: for (const [k,v] of entries) {
    for (let key in v) { if (key) continue outer; }
    break outer;
}

// case: template_and_regex
const msg = `Hello ${user.name}, ${`total: ${price * 2}`}`;
const matches = /ab+c/i.test(msg);

// case: bindings
const {name: first, nested: {id}, ...rest} = user;
let [a, , b = 1, ...tail] = items;
[a, b] = [b, a];
function read({value}, [key]) { return value[key]; }

// case: literals
const config = {id, "name": first, 1: a, [key]: b, ...rest,
    getId() { return this.id; },};
const copy = [1,, ...items,];
call(...copy);

// case: optional_chains
const found = items?.[0]?.get?.(key) ?? fallback;
const age = user.profile[0].age ?? 18;

// case: async
const fn = async x => await load(x);
const work = async function() { await flush(); };
async function* stream() { for await (const item of items) yield item; }

// case: modules
import "init";
import main, {x as local, y} from "lib";
import * as utils from "helpers";
export const value = main(local);
export {utils as tools};
export * from "other";
export default class Service {}

// case: contextual_names
let from = 1, of = 2, async = 3;
(x) += 1;
a(), b();

// case: automatic_semicolons
let n = 1
n++
function square(x) { return x * x }
do { n-- } while (n > 0)

// case: restricted_line_breaks
// full-tree: (returnStatement return statementEnd)
function stop() { return
    next();
}

// case: line_break_update
first
++second

// case: continued_expression
const combined = first
    + second;

// case: arrow_object
const make = (name) => ({name});
const empty = () => {};

// case: chained_calls
const result = obj.method?.(1)?.[0] ?? 2;
const sum = (a, b) => a + b;
