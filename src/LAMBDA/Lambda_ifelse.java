package LAMBDA;
@ FunctionalInterface
interface Condition {
	void if_else (int a, int b);
	 
	public static void add()
	{
		int a = 10;
		int b =20;
		System.out.println("addition value is :"+(a+b));
	}
	public static void sub() {
		int a = 10;
		int b = 20;
		if (a>b) {
			System.out.println("a is big");
		}else {
			System.out.println("b is big");
		}
	
	}
	}

public class Lambda_ifelse {

	public static void main(String[] args) {
		Condition cos = (a,b)->{
			if (a==b) {
				System.out.println("same number");
			}else {
				System.out.println("different number");
			}
		};
		cos.if_else(10,10);
		Condition.add();
		Condition.sub();
		// TODO Auto-generated method stub

	}

}
