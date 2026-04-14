package AssignmentNo2;

public class Task1 {      //create program that handles divide-by-zero using try catch

      public static void main(String[]args) {
		
		
		try {
			int a = 10;
			int b = 0;
			
			int result = a/b;
			System.out.println(result);
			
		} catch (ArithmeticException e) {
		   System.out.println("Error: Cannot divide by zero.");
		}
		    System.out.println("Program continues after exception handling.");
		
    }
}