package functions;

public class Car {

	
	 //public String colour = "Blue"; 
	 //public int wheel = 4;
	// public String type ="Sedan";
	 
	// below are instance variable== non static variables. ==> Can be called using object of the class.
	public String colour;	
	public String type;	
	
	//public static int wheel=4;// class variable== static variables. == can be called using class name.
	public static int wheel;
	public void features() {

		System.out.println("My Car Color is " + colour + " which has " + wheel + " wheels and it is of " + type + "");

	}
}
