package constructor;

public class CarUser {

	public static void main(String[] args) {
		
		//Object: object is an instance of a class
		
		//Premitive==> int, float,short,long, double, byte,boolean, char 
		//Non Premitive==>Classes, Arrays, Interfaces.
		
		
         //Data type   Object Referencce    Instance of a object
		//Car          car1   =             new Car();
		
		/*Car car1=new Car();
		car1.colour="red";
		car1.fuelType="diesel";
		car1.type="Manual";
		
		car1.feature();*/
		
		/*Car car2= new Car();
		car2.colour="white";
		car2.type="Sedan";
		car2.fuelType="Patrol";
		car2 .feature();*/
		
		/*Car car3= new Car();
		car3.colour="Blue";
		car3.type="Small";
		car3.fuelType="Patrol";
		car3 .feature();*/
		
		Car car4=new Car("WhiteX","XUV300","Truck","Hydrogen","6");
		car4.feature();
		
		Car car5= new Car();
		car5.feature();
		
	}

}
