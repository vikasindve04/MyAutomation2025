package functions;

public class FunctionReturnType {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int add1=sum(20,30);
		int add2=sum(50,30);
		
		System.out.println("sum of two function "+ (add1+add2));
		
		System.out.println(eligibility(30, 79));
		
		System.out.println(eligibility(50, 79));
		System.out.println(eligibility(30, 80));
		System.out.println(eligibility(60, 89));
	}
	 public static int sum(int a, int b) {
		 
		 //System.out.println(a+b);
		 
		 int addition=a+b;
		 return addition;		 
	 }
	 // Create Eligibility function return type boolean
	  // JEE=50 , CET=90

	 public static boolean eligibility(int jeeMarks, int cetMarks) {
		 
		// int jee=jeeMarks;
		// int cet=cetMarks;		
		 //boolean result;
		 
		 if (jeeMarks>=50 || cetMarks>=80 ) {
			 
			return true;
		 }
		 else {
			 return false;
		 }
		 //return result;
	 }
}
