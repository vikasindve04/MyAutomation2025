package oops.inheritance;

public class User {

	public static void main(String[] args) {
		
		
//		new Mobile();
//		new SmartPhone();
//		new Telephone();
		
		
		Telephone tp=new Telephone();
		tp.calling();
		
		
		Mobile mb=new Mobile();
		mb.texting();
		mb.calling();
		
		SmartPhone sp=new SmartPhone();
		sp.videoCalling();
		sp.texting();
		sp.calling();
	}

}
