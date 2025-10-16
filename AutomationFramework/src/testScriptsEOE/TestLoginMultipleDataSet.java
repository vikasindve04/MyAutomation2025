package testScriptsEOE;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestLoginMultipleDataSet {

	@Test(dataProvider="loginData")
	private void loginTest(String UserName, String Password) {
		// TODO Auto-generated method stub

		System.out.println("Username is :"+ UserName + " and Password is: " + Password);
	}

	@DataProvider(name="loginData")
	public String [][]loginData(){
		
		/*return new String[][] {
	        {"user1", "pass1"},
	        {"user2", "pass2"}
	    };*/
		String [][] data=new String[2][2];
		
		data[0][0]="User1";
		data[0][1]="pass1";
		data[1][0]="User2";
		data[1][1]="User3";
		return data;
	}
}
