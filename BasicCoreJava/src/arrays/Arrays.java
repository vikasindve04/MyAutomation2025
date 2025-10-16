package arrays;

public class Arrays {
	public static void main(String[] args) {

		String[] stds = new String[5];
		stds[0] = "Aman";
		stds[1] = "Kavita";
		stds[2] = "Sneha";
		stds[3] = "Subodh";
		stds[4] = "Sanket";
		System.out.println(stds.length);
		/*
		 * for (int i = 0; i < stds.length; i++) { System.out.println(stds[i]);
		 * 
		 * }
		 */
		// Reverese Order--
		for (int i =stds.length-1; i>=0 ; i--) {

			if (i == -1) {
				break;
			}
			System.out.println(stds[i]);

		}
		
	}

}
