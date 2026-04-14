package opps;

public class MethodOverloading
{
	//When method name is same with different input parameters within 
//	same class is known as method overloading.
     public static void main(String[] args) {
    	 MethodOverloading objMethodoverloading = new MethodOverloading();
    	 objMethodoverloading.show(33.33);
     }
     
     //	Can we overload main method?
// 	Yes but this is not a good practice.
// 	public static void main() {
 //
// 	}

     
  // Duplicate methods are not allowed in Java

     public void show(){// zero parameter
    	 System.out.println("zero input prameter");
     }
     
     
     public void show(int a){// 1 input parameter
    	 System.out.println("one input parameter");
     }
     
     
     public void show(double d){// 1 input parameter with diff. data type
    	 System.out.println("one input parameter");
     }
     public void show(int m,int n  ) {//2 input parameter
    	 System.out.println("two input parameter");
    	 
     }
}
