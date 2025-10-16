package additionalAnnotation;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderComcept_MyPrc2 {

	@Test(dataProvider="vikas")
	public void loginTest(String UNM, String Pass) {

		System.out.println("Enter username "+ UNM);
		System.out.println("Enter Password "+ Pass);
		System.out.println("Click Login ");
	}

	@DataProvider(name="vikas")
	public String[][] testData() {

		String[][] data = new String[3][2];
		// Row 1
		data[0][0] = "Username1";
		data[0][1] = "Password1";
		// Row 2
		data[1][0] = "Username2";
		data[1][1] = "Password2";
		// Row 3
		data[2][0] = "Username3";
		data[2][1] = "Password3";
		return data;

	}

	// Retrieve data using For loop
	@Test
	public void test1() {
		String[][] data2 = testData();
		// System.out.println(data2.length);
		// System.out.println(data2[0].length);
		for (int r = 0; r < data2.length; r++) {
			for (int c = 0; c < data2[0].length; c++) {
				//System.out.print(data2[r][c] + "||");
			}
			//System.out.println("**");

		}
	}
	

}