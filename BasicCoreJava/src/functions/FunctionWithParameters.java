package functions;

public class FunctionWithParameters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		addNumbers(10,30);
		addNumbers(10,50);
		addNumbers(10,60);
		addNumbers(10,70);
		showDetails("Vks Indve", 35);
		// your name is "Vikas" and age is 33.
	}
	public static void addNumbers(int a, int b) {
		//int a= 50;
		//int b=20;
		System.out.println(a+b);	
	
	}
	
	// Access modifier   // type/Nature   //return type   //Function Name   //Parameters 
	public                static           void          showDetails       (String name, int age) {
		 
		System.out.println("your name is " + name + " and age is "+ age );
		
	}

}
