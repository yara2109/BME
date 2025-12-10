package Polymorphism;

class Animal {
	String name="animal";
	public void sound() {
		System.out.println("animal make sound");
	}
}
class Dog extends Animal {
	String name = "dog";
	public void sound() {
		super.sound();
		System.out.println("dog barks");
	}
	void printInfo() {
		System.out.println("Parent name:"+super.name);
		
		super.sound();
		
		System.out.println("Child name:"+name);
		
		sound();
		
	}
}

public class Method_override {

	public static void main(String[] args) {
		Dog dog = new Dog();
		dog.sound();
		dog.printInfo();

	}

}
