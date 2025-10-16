package inheritance_MyPractice;

public class User {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Mobile mb = new Mobile();
		Telephone Tp = new Telephone();
		Smartphone sp = new Smartphone();
		// Calling by Super class object Telephone.

		Tp.calling(); 
		System.out.println("*******************************************");
		// Calling by first child class object Mobile.
		mb.calling();
		mb.texting();
		System.out.println("*******************************************");
		// Calling form second child class aobject.
		
		sp.calling();
		sp.videoCalling();
		sp.texting();

	}

}
