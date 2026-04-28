const person={
	name:"太郎",
	age: 22,
	greet: function(){
		console.log(this.name + "です。")
	}
};

person.age+1

console.log(person.age);

person.greet();