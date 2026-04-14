package Interface;

public interface Animal {  //by default abstraction
	
	void sound();    //no method body
	void eating();
	
	
	default void shape() {
		System.out.println("Default method");
	}
	

}
