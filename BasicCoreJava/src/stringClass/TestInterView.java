package stringClass;

public class TestInterView {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// WebDriver Dr= ChromeDriver();

		String orStr = "Vikas";

		String revStr = new StringBuilder(orStr).reverse().toString();
		System.out.println(revStr);

		char[] arr = orStr.toCharArray();

		for (int i = arr.length - 1; i >= 0; i--) {
			System.out.print(arr[i]);
		}
		System.out.println("*****************************");
		String original = "My name is so and so";
		// char [] str3=str2.toCharArray();
		String modified = original.replace(" ", "-");
		System.out.println(modified);
		// Check If String is palindrom

		String givenStr = "madam";
		String palindrome = "";

		char[] arr2 = givenStr.toCharArray();
		for (int i = arr2.length - 1; i >= 0; i--) {
			palindrome += arr2[i];
		}
		System.out.println(palindrome);
		if (givenStr.equals(palindrome)) {
			System.out.println(" Given string is Palindrome");
		} else {
			System.out.println(" Given string is NOT Palindrome");
		}
		String s1="Ram";
		String s2="Sita";
		
		s1=s1+s2;// RamSita
		  //
		s2=s1.substring(0,s1.length()-s2.length());
		s1=s1.substring(s2.length());	
		
		System.out.println("S1=" + s1);
		System.out.println("S2="+ s2);
	}

}
