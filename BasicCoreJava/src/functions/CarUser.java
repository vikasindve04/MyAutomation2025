package functions;

public class CarUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car car1=new Car();
		car1.colour="red";
		//car1.wheel=6;
		
		 car1.wheel=4;
		 car1.type="SUV";
		 car1.features();
		 
		 Car car2=new Car();	
		 car2.wheel=5;
		 car2.features();
		 
		 Car car3=new Car();		 
		 car3.features();
	}

}
