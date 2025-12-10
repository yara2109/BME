package Condition_Statement;

public class Nested_If_ex2 {

	public static void main(String[] args) {
	{
    	int mark=100;
    	if(mark>=35)
    	{
    		if(mark>=35 && mark<=50)
    	{
    		System.out.println("D GRADE");
    	}
    	else if(mark>=51 && mark<=70)
    	{
    		System.out.println("C grade");
    	} 
    	else if (mark>=71 && mark<=80)
    	{
    		System.out.println("B Grade");
    	}
    	else if (mark>=81 && mark<=99)
    	{
            System.out.println("A grade");
	    }
   	else
   	{
    		System.out.println("centum");
    	}
    	}
    	 
    	else
    	{
    		System.out.println("fail");
    	}
    }
	}
}
    	 
  
    
	

