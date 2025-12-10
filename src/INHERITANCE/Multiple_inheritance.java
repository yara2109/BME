package INHERITANCE;

interface A {
	void showA ();
}
 interface B {
	void showB () ;
 } 
 
 class C implements A,B  {
	 public void showA() {
		 System.out.println("This is from A");
	 }
	 public void showB() {
		 System.out.println("This is from B");
	 }
	 void showC () {
		 System.out.println("This is from C");
	 }
 }
public class Multiple_inheritance {

	public static void main(String[] args) {
		C obj =new C ();
		obj.showA();
		obj.showB();
        obj.showC();
	}

}
