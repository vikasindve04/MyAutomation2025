package additionalAnnotation;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderConcept_MyPractice {

//	@Test(dataProvider="testData")
//	public void loginTest(String Unm,String pswd) {
//		
//		System.out.println("Enter User Name:" +Unm);
//		System.out.println("Enter Password" +pswd);
//		System.out.println("Click on Login");
//	}
	
	@DataProvider
	// here creating two d array 
	public static   String [][] testData()  {
		
		// Declare a 2D array of strings (row=3, coloumn=2)
		String [][] data= new String[3][2];
		//row1
		 data[0][0]="Username1";
		 data[0][1]="Password1";
		 //row 2
		 data[1][0]="Username2";
		 data[1][1]="password2";
		 //row3
		 data[2][0]="Username3";
		 data[2][1]="Password3";
				
		
		return data;
	}
	@Test
	public   void test1() {
		String[][] data= testData();
		
		for(int r=0;r<data.length;r++) {
			
			for(int c=0;c<data[0].length;c++)
			{
				System.out.println(data[r][c]);
			}
			System.out.println();
		}
		
	}
}
