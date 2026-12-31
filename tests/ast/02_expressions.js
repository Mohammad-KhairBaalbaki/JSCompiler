const test1 = user.name;
const test2 = user[index];
const test3 = user?.name;
const test4 = user?.[index];
const test5 = user.profile[0].name;

const test6 = user.getName();
const test7 = user.getName(first, second);

const test8 = new Person(name);
const test9 = new Person();
const test10 = new Person;

const test11 = createUser(...values);
const test12 = new Person(...values);

const test13 = new user.Person(name);
const test14 = new constructors[index](name);

const test15 = user?.();
const test16 = user?.(name);
const test17 = user.method?.();
const test18 = user.method?.(first, second);