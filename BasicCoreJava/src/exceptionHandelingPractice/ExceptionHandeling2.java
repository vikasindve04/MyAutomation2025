package exceptionHandelingPractice;

import oops.adstraction.RBI;

public class ExceptionHandeling2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1) ArithmeticException:
		int a = 0;
		int b = 20;
		System.out.println(b / a);

		// 2)StringIndexOutOfBoundsException:
		String str = "Vikas";
		System.out.println(str.charAt(6));

		// 3)ArrayIndexOutOfBoundsException
		String[] arr = { "Monu", "Vikas" };
		System.out.println(arr[2]);

		// 4)NullPointerException

		RBI rbi = null;
		rbi.creditCard();
	}

}
