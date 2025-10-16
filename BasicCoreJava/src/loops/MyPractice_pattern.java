package loops;

public class MyPractice_pattern {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("----------Pattern 1----------");
		for (int i = 1; i <= 4; i++) {

			for (int j = 1; j <= i; j++) {
				System.out.print(i);
			}
			System.out.println("");
		}
		System.out.println("----------Pattern 2----------");
		for (int i = 4; i >= 1; i--) {

			for (int j = 1; j <= i; j++) {
				System.out.print(i);
			}
			System.out.println("");
		}
		System.out.println("----------Pattern 3----------");
		for (int i = 4; i >= 1; i--) {

			for (int j = 1; j <= i; j++) {
				System.out.print(i);

			}
			System.out.println("");

		}
	}
}
