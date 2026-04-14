package AssignmentNo2;

public class Employee {    // crete class Employee using constructor and this keyword
	    
	    int id;
	    String name;
	    

	    // Constructor
	    Employee(int id, String name) {
	        this.id = id;
	        this.name = name;
	        
	    }

	    // Method to show employee details
	    void show() {
	        System.out.println("Employee ID: " + id);
	        System.out.println("Employee Name: " + name);
	        
	    }

	    public static void main(String[] args) {
	        Employee e1 = new Employee(101, "Raghav");
	        e1.show();
	        
	    }
	}

