package Oops;

class Oop1 {
	Oop1() {
		System.out.println("Constructor");
	}
	Oop1(int a){
		System.out.println("Constructor"+a);
	} 
	void M1() {
		System.out.println("Class1");
	}
}
    class Class_Oop1 { 
	public static void main(String[] args) {
		Oop1 obj =new Oop1(5);
		Oop1 obj1 =new Oop1();
        obj.M1();
        

	}

}
