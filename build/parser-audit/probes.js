// case: class Cart {}
class Cart {}
// case: const C = class {};
const C = class {};
// case: this.total = 1;
this.total = 1;
// case: new Cart();
new Cart();
// case: throw new Error();
throw new Error();
// case: try {} catch {}
try {} catch {}
// case: for (const x of xs) {}
for (const x of xs) {}
// case: for (let key in obj) {}
for (let key in obj) {}
// case: const {id} = user;
const {id} = user;
// case: let [a,b] = xs;
let [a,b] = xs;
// case: const o = {id};
const o = {id};
// case: const o = {"id": 1};
const o = {"id": 1};
// case: const o = {[key]:1};
const o = {[key]:1};
// case: const o = {getId(){return 1;}};
const o = {getId(){return 1;}};
// case: const o = {...user};
const o = {...user};
// case: const xs = [...items];
const xs = [...items];
// case: f(...xs);
f(...xs);
// case: const f = async x => x;
const f = async x => x;
// case: async function* f() {}
async function* f() {}
// case: user?.name;
user?.name;
// case: x ?? y;
x ?? y;
// case: let s = `Hi ${name}`;
let s = `Hi ${name}`;
// case: let r = /ab+/g;
let r = /ab+/g;
// case: import x from "x";
import x from "x";
// case: export const x = 1;
export const x = 1;
// case: let x = 1
let x = 1
// case: let xs = [1,];
let xs = [1,];
// case: let o = {id: 1,};
let o = {id: 1,};
// case: (x) += 1;
(x) += 1;
// case: function f(a = 1, ...xs) {}
function f(a = 1, ...xs) {}
// case: let from = 1;
let from = 1;
// case: let of = 1;
let of = 1;
// case: let async = 2;
let async = 2;
// case: a(), b();
a(), b();
// case: debugger;
debugger;
// case: function f(){ return 1 }
function f(){ return 1 }
// case: f().x++;
f().x++;
// case: 1 = 2;
1 = 2;
// case: f()++;
f()++;
// case: function f(){await work();}
function f(){await work();}
// case: function f(){yield 1;}
function f(){yield 1;}
// case: return 2;
return 2;
// case: break;
break;
// case: continue;
continue;
// case: if (a) let x = 1;
if (a) let x = 1;
// case: async function f(){function g(){await x;}}
async function f(){function g(){await x;}}
