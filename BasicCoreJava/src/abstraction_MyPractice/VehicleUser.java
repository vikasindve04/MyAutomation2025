package abstraction_MyPractice;

public class VehicleUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// calling using abstract class reference variable.
		/*vehicle vh;
		vh= new Car();
		vh.start();
		vh=new Scooter();
		
		vh.start();*/
		// calling using object of class
		Car c=new Car();
		c.start();
		Scooter s=new Scooter();
		s.start();
	}

}
