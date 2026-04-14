package Logical_Program;

public class ReverseNumber {
            int x = 4894;
            public void reverse() 
            {
            	for(int i=1; i<=4; i++)
            	{
            		int z =x % 10;
            		System.out.print("Z :"+z);
            		x =x/10;
            	}
            	
            }
            public static void main(String[]args) {
            	ReverseNumber rev = new ReverseNumber();
            	rev.reverse();
            }
            
}
