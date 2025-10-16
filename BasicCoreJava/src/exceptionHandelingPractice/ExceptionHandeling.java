package exceptionHandelingPractice;

public class ExceptionHandeling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			int a=10;
			int b=10;
			System.out.println(a/b);
			System.out.println("Hemant");
		} catch (Exception e) {

			System.out.println(e.getMessage());
          
		}

		System.out.println("End of Execution");

	}
	

}
