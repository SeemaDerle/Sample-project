package Logical_Program;

public class FibonacciNumbers {     //Fibonacci -each number is the sum of the previous two numbers of the sequence
	                                        // starting with 0 and 1

	    int num1 = 0;
	    int num2 = 1;
	    int sum;
	public void demo()
	{
	      System.out.println(num1);
	      for(int i =1;i<=5;i++)
	{
	     sum=num1+num2;
	     num1=num2;
	     num2=sum;
	     System.out.println(sum);
	}
	
	}
	
	   public static void main(String [] args)
	{
		   FibonacciNumbers f =new FibonacciNumbers();
	       f.demo();
	}
	
}

