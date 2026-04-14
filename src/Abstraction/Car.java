package Abstraction;

abstract public class Car {  //abstract class
	
//	0 to 100% abstraction
//	Cannot create object of abstract class 
//	Must be Extended
//	Abstraction have both normal & abstract methods
	 
	abstract void start();  // abstract methods - no method body
	abstract void petrol();
    
	
	
	void stop()  {
		System.out.println("Car stop method");
	}
	
	void cngCar() {
		System.out.println("cngCar stop method");
	}
}
