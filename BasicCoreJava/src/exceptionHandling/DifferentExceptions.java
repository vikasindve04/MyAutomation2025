package exceptionHandling;

import oops.adstraction.RBI;
import oops.adstraction.SBI;

public class DifferentExceptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=0;
		int b=20;
		
	//1. Arithmetic Exception.
		
		//System.out.println(b/a);
		
	//2. StringIndexOutOfBoundsException
		
		/*String name = "Vikas";
		System.out.println(name.charAt(6));*/
		
	//3. ArrayIndexOutOfBoundsException
		/*String[] arr= {"Anand","Vikas"};
		System.out.println(arr[2]);*/
		
	//4. NullPointerException
		RBI rbi=null;
		rbi.creditCard();
	
		
	}

}
