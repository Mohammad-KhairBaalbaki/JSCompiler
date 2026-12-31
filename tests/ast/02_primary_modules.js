import d, {x as y} from "m";
import "side";
import * as ns from 'all';
import {z, default as w} from "m2";

const a = [1,,...xs];
const holes = [1,,3], trailing = [1,], withNull = [1,null,3], empty = [];
const nums = [42, 3.14, .5, 1e3, 0xFF, 0o17, 0b101, 10n, 1_000];
const values = ["a", 'b', true, false, null, /ab+c/gi, this, (y)];
const text = `hi ${y} and ${d}!`, plain = `plain`;
const obj = {y, a: 1, "s": 2, 3: 4, [ns]: 5, ...d};
const lazy = import("n");

export {y, w as renamed, z as default};
export {q as r} from "other";
export * from "m3";
export * as everything from "m4";
export const exported = 1;
export default y;
