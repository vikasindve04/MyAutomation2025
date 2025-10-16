package additionalAnnotation;

import java.io.IOException;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import readExcel.ExcelFunctionLibrary;

public class DataProviderConcept {
	@Test(dataProvider="testData2")
	public void loginTest(String unm, String Pswd) {

		System.out.println("Enter Username: "+ unm);
		System.out.println("Enter Password: "+ Pswd);
	
		System.out.println("Click Login ");
		System.out.println("***********************************************************");

	}
	
	// Username  password
	// Username1 password1
	// Username2 password2
	// Username3 password3
	/*@Test
	public void test1() {
		String [][] data=testData();
		for(int r=0;r<data.length;r++) {
			for(int c=0; c<data[0].length;c++) {
				System.out.print(data[r][c]+"  ");
			}
			System.out.println();
		}
	}*/
	// Below is Hard coded value.
	/*@DataProvider  
	public static String [][] testData() {
		
		String [][] data=new String[3][3];
		
		//Row1
		data[0][0]="username1";
		data[0][1]="password1";
		data[0][2]="1234";
		//Row2
		data[1][0]="username2";
		data[1][1]="password2";
		data[1][2]="5678";
		//Row 3
		data[2][0]="username3";
		data[2][1]="password3";
		data[2][2]="4455";
		
		return data;
		
	}*/
	
	// here we are providing userdefine value
	@DataProvider  
	public static String [][] testData2() throws IOException {
		ExcelFunctionLibrary efLib=new ExcelFunctionLibrary();
		
		int rowCnt=efLib.getNumberOfRows("TestData");
		int colCnt=efLib.getNumberOfColumns("TestData", 1);
		System.out.println(rowCnt);
		System.out.println(colCnt);		
		String [][] data=new String[rowCnt][colCnt];
	
		for(int r=0;r<rowCnt;r++) {
			for(int c=0;c<colCnt;c++) {
				data [r][c]=efLib.getCellData("Testdata", r, c); 
			}
		}
		return data;
		
	}

}
