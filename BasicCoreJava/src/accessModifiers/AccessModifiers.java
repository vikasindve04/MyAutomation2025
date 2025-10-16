package accessModifiers;

public class AccessModifiers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 AccessModifiers am=new AccessModifiers();
		 am.publicFunction();
		 
		 // Class level access of private
		 am.privateFunction();
		 //class level access of default..
		 am.defaultFunction();
		 //
		 am.protectedFunction();

	}
	//Public: can be accessed throughout the project. 
	// Class-Yes ||Package-Yes||Project-Yes
	
	//Private: Can be accessed only within the class.
	// Class-Yes||Package-No||Project-NO
	
	//Default: can be accessed within the package. 
		// Class-Yes ||Package-Yes||Project-NO
	
	//Protected:  can be accessed within the package. And can be accessed outside of the package using child class object.
	// Class-Yes ||Package-Yes ||Project-NO*
	
	
	public void publicFunction() {
		System.out.println("Pubic Function");
		
	}
	private void privateFunction() {
		System.out.println("Private Function");
		
	}
	void defaultFunction() {
		System.out.println("no Access modifires function ");
	}
	protected void protectedFunction() {
		System.out.println("Protected Function");
	} 

}
