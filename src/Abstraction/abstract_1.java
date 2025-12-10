package Abstraction;



	
abstract class ele {
	int a=10;
	abstract void meth();
	abstract void meth2();
	void me () {
		System.out.println("normal");
	}
}
abstract class Animal {
	abstract void sound ();
	
	void eat () {
		System.out.println("This animal eats food.");
	}
}
class Dog extends Animal {
	void sound() {
		System.out.println("Dog barks");
	}
}
public class abstract_1 {
	public static void main (String[] args) {
		Animal a =new Dog();
		a.sound();
		a.eat();
	}
}

	


