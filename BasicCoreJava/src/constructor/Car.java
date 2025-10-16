package constructor;

public class Car {
	//Below Instance variable==>non static;
	String colour;
	String type;
	String XX;
	String fuelType;

	//Class vriables ==> static variables
	 public static int wheels=4;
	
	public void feature() {
		
		//int a=10;// This is local variable because it is written inside the function
		System.out.println(colour +" Color " + type +" "+ fuelType + " car " +  wheels);
	}
	//Constructor
	public Car() {
		 //int a=10;
	} 
	
	//Parameterized Constructor
	public Car(String  colourName, String carType, String type1, String fuel,String wheels) {
		//Initialization.
		this.colour=colourName;
		this.type=carType;
		this.fuelType=fuel;
		//this.wheels=Car.wheels;
	}

}
