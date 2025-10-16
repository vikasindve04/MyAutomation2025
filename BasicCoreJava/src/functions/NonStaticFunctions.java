package functions;

public class NonStaticFunctions {

	public static  int age = 36;
	public static String name = "Reyansh";

	public static void main(String[] args) {
		int add = sum(10, 30);

		// Thumb rules --
		// Static functions can only call static methods and variables.--T&C
		// T&C To call not static function you need to create an object that class.

		// reference //objet
		NonStaticFunctions objRef = new NonStaticFunctions(); // object creation
		int sum = objRef.sum(20, 27);
		System.out.println(age);
		//System.out.println(objRef.age);  
		message();

	}

	public static int sum(int a, int b) {
		return a + b;

	}
	public static void message() {
		System.out.println ("Your Message");
		
	}

}
