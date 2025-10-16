package exceptionHandelingPractice;
import oops.adstraction.RBI;
public class ExceptionHandeling3 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// 1) ArithmeticException:
		int a = 0;
		int b = 20;
		try {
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
		} catch (ArithmeticException e) {
			System.out.println("Recovery Scenario 1:" + e.getMessage());
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println("Recovery Scenario 2 :" + e.getMessage());
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Recovery Scenario 3 :" + e.getMessage());
		} catch (NullPointerException e) {
			System.out.println("Recovery Scenario 4 :" + e.getMessage());
		} catch (Exception e) {
			System.out.println("Unknown Exception: "+ e.getMessage());
		}
	}

}
