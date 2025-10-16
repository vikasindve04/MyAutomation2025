package functions;

import accessModifiers.AccessModifiers;



			//Child Class                       //Parent Class
			// Sub Class  						// Super Class
			//Derived Class
public class TestAccessModAtProjectLevel extends AccessModifiers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccessModifiers obj1 = new AccessModifiers();
		obj1.publicFunction();
		
		TestAccessModAtProjectLevel obj2=new TestAccessModAtProjectLevel();
		obj2.protectedFunction(); 
		
	}

}
