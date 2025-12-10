package Interface;
interface Vehicle {
	void start ();
	abstract void new1();
	default void normal() {
		System.out.println("default");
	}
static void n3() {
	System.out.println("Static method");
}
}
class Car implements Vehicle {
	public void start() {
		System.out.println("car is starting");
	}
	public void new1 () {
	}
}

public class Intro_interface {
   public static void main(String[] args) {
	   Vehicle v = new Car();
	   v.normal();
	   Car C =new Car();
	   C.start();
	   v.normal();
	   
   }
}
