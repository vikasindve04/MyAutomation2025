package arrays;

public class TwoDimensionalArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[][] data = { { "User1", "Pass1" }, { "User2", "Pass2" }, { "User3", "Pass3" } };

		for (int r = 0; r <data.length; r++) {
			for (int c = 0; c < data[r].length; c++) {
				
				System.out.print (data[r][c]+" ");

			}
			System.out.println();

		}

	}

}
