package INHERITANCE;

class Animal_1{
void eat() {
	System.out.println("Animal is eating...");
}
}
class Cat_1 extends Animal_1 {
void meow() {
	System.out.println("Cat is meowing... ");
}
}

public class Hierarchical_inheritance {

	public static void main(String[] args) {
		Dog dog = new Dog ();
		dog.eat();
		dog.bark();
		
		Cat_1 cat =new Cat_1();
		cat.eat();
		cat.meow();
		

	}

}
