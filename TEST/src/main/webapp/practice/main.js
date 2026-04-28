const person = { name: "朝田", age: 22.};

console.log(person.name);
console.log(person.age);

person.age = person.age + 1;
console.log(person.age);

person.greet = functoin(){
	console.log(this .name + "です。");
};
