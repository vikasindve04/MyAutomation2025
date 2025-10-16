package oops.polymorphism;

public class User {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StaticPolymorphism obj = new StaticPolymorphism();

		obj.sum(10, 20);
		obj.sum(30, 40,40);
		//1.We can user parent class reference for child class object.
		//2.When we use parent class reference for child class object then we can only call 
		//functions which are present in parent class.
		//3.When we use parent class reference for child class object then
	        //the overridden function will get call from child class.

		/*Telephone tp0=new Telephone();
		tp0.calling();*/

		Telephone tp = new Mobile();
		tp.calling();
		tp.billing();
		
		//tp.texting();  // not allowed because texting is in child class.

		Telephone tp2=new Smartphone();
		tp2.calling();
		//tp2.
	}
}
