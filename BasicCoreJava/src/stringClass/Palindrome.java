package stringClass;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="madam";
		if(isPalindrome(str)) {
			System.out.println("is palindrome");
		}
		else {
			System.out.println("Not Palindrome");
		}
		
	}
	public static boolean isPalindrome(String input) {
		 
		String reversed=new StringBuilder(input).reverse().toString();
		
		return input.equalsIgnoreCase(reversed);
	}

}
