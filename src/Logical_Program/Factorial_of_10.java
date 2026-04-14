package Logical_Program;

public class Factorial_of_10 
{
       public static void main(String[]args) {
    	   
    	   int num=10;
    	   int fact=1;
    	   
    	   for(int i=1; i<=num; i++) {
    		   fact=fact*i;
    	   }
    	   
    	   
    	   System.out.println("Factorial of 10:"+fact);
       }
}
