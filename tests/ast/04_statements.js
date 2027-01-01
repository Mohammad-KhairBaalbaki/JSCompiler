{ let inner = 1; ; inner; }
if (a) if (b) x; else y;
if (a) { x; } else if (b) y; else z;
while (ready) ;
do { work; } while (ready)
for (;;) break;
for (; ok; ) { continue; }
for (;; next) break;
for (start; ok; next) x;
for (let i = 0, n = 3; ok; next) { i; }
for (const key in source) key;
for (key in source) ;
for (let item of list) item;
for (const {id, size = 1} of list) id;
for ([p, , q] of pairs) p;
for await (const part of stream) part;
outer: for (;;) { inner: while (ok) { continue outer; } break outer; }
switch (kind) { case 1: one; break; default: other; case "b": case null: last }
switch (kind) { }
try { risky; } catch (error) { throw error; }
try { risky; } catch { debugger } finally { done; }
try { risky; } finally { }
try { risky; } catch ({message}) { message }
