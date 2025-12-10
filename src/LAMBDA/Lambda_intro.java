package LAMBDA;
@ FunctionalInterface
interface Greeting {
	 void sayhello();
	 default void display () {
		 System.out.println("hello");
	 }
 }

public class Lambda_intro {

	public static void main(String[] args) {
      Greeting greet = ()->
      { System.out.println("hello this id lambda");
      };
       greet.sayhello();
       greet.sayhello();
       greet.sayhello();
	}

}
