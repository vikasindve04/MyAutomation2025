package seleniumBasicFeatures;

public class testString {

	public static void main(String[] args) {

		String str = "Fire";
		char[] ch = str.toCharArray();
		String result = "";

		for (int i = ch.length - 1; i >= 0; i--) {
			System.out.print(ch[i]);
		}
		System.out.println("");
		// Check if String is Palindrome
		String str1 = "Madaam";
		char[] ch2 = str.toCharArray();
		String str2 = new StringBuilder(str1).reverse().toString();
		// System.out.println(str2);
		if (str2.equalsIgnoreCase(str1)) {
			System.out.println("String is Palindrome");
		} else {
			System.out.println("String is NOT Palindrome");
		}
		
		 //Remove Dublicate char
		
		String original="Programming";
		 String resultNew="";
		 char[] chr=original.toCharArray();
		 System.out.println(chr.length);
		 for(int i=0;i<=chr.length-1;i++)
		 {
			 char chnew=original.charAt(i);
			 if(resultNew.indexOf(chnew)==-1) {
				 resultNew+=chnew;
			 }
			 
		 }
		 System.out.println(resultNew);
	}

}
