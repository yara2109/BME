package INHERITANCE;

class Animal_a {
void eat () {
	System.out.println("Animal is eating...");
}
}

class Dog_a extends Animal_a {
void bark() {
	System.out.println("Dog is barking...");
}
}

class Puppy_a extends Dog {
	void weep() {
		System.out.println("Puppy is weeping...");
	}
}


public class Multilevel_inheritance {
	public static void main (String[] args) {
		Puppy_a puppy =new Puppy_a();
		puppy.eat();
		puppy.bark();
		puppy.weep();
		
	}

}
