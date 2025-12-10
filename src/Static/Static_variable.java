package Static;

class car{
	static int wheels=4;
	String color;
	int wheels2=2;
}

class mathutil {
	static int square (int x) {
		return x*x;
	}
}
public class Static_variable {
	public static void main(String[] args) {
		int result = mathutil.square(5);
		System.out.println(result);
		
		System.out.println("main method for static block");
		
		System.out.println(car.wheels);
		car obj=new car();
		System.out.println(obj.wheels2);
	}

}
