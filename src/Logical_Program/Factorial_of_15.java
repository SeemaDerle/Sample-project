package Logical_Program;

public class Factorial_of_15 {
	
	public static void main(String[]args) {
		
		int num=15;
		long fact=1;
		
		for(int i=1; i<=num; i++){
			fact=fact*i;
		}
		System.out.println("Factorial of 15:"+fact);
	}
       
}
