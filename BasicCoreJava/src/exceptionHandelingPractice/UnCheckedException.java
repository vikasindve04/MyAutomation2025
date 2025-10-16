package exceptionHandelingPractice;

public class UnCheckedException {
	
	public  void sum() {
		System.out.println("VVVVV");
	}
	public static void main(String[] args) {
		
		
		// TODO Auto-generated method stub

		//1) java.lang.ArithmeticException:
		      /*int a=0;
		        int b=20;
		        System.out.println(b/a);*/
		
		//2)java.lang.StringIndexOutOfBoundsException:		
		       /* String str="Vikas";
		        System.out.println(str.charAt(6));*/
		
		// 3) java.lang.ArrayIndexOutOfBoundsException
				/*String [] arr= {"Monu","Vikas"} ;
				System.out.println(arr[2]);*/
		
		
		// 4) java.lang.NullPointerException
		
				/*RBI rbi= null;
				rbi.creditCard();*/
		
	}

}
