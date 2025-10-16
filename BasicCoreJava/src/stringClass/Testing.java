package stringClass;

public class Testing {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name = "Vikas Indve";

		/*
		 * System.out.println(name.length()); System.out.println(name.concat(" BBB"));
		 * 
		 * System.out.println(name.indexOf("k"));
		 * System.out.println(name.equals("VIKAS"));
		 * System.out.println(name.equalsIgnoreCase("Vikas"));
		 * System.out.println(name.charAt(3)); System.out.println(name.trim());
		 * System.out.println(name.toUpperCase());
		 * System.out.println(name.toLowerCase());
		 * 
		 * System.out.println(name.substring(2)); System.out.println(name.substring(2,
		 * 4)); System.out.println(name.replace('k', 'l'));
		 */

		// Important - Split

		String[] str = name.split("I");
		for (String s : str) {
			System.out.println(s);
		}
		System.out.println("********************************************");
		String str1 = "Reyaansh";
		System.out.println(str1.length());
		int count = 0;

		for (int i = 0; i < str1.length(); i++) {

			if (str1.charAt(i) == 'R') {

				count++;
			}
		}
		System.out.println(count);
		//System.out.println(System.getProperty("user.dir"));
			
	}
}
