package INHERITANCE;

interface A1 {
	void showA ();
}
 interface B1 {
	void showB () ;
 } 
 
 class C1 implements A1,B1  {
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
 class D extends C1 {
	 void showD () {
		 System.out.println("This is D");
	 }
 }

	




public class Hybrid {

	public static void main(String[] args) {
		D obj =new D ();
		obj.showA();
		obj.showB();
        obj.showC();
        obj.showD();


	}

}
