package testScriptsEOE;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC_EOE1 {
	@Test(dataProvider ="dataProvider")
	
	public void test1(String NoOfSeats, String FuelType, String Gender,String Occupation) {
		System.out.println(NoOfSeats);
		System.out.println(FuelType);
		System.out.println(Gender);
		System.out.println(Occupation);
		
		System.out.println("********************************");
	}
	@DataProvider
	public String [][] dataProvider() {
		
		String [][] data=new String[2][4];
		
		data[0][0]="1";
		data[0][1]="Petrol";
		data[0][2]="Male";
		data[0][3]="JOB";
		
		data[1][0]="2";
		data[1][1]="Diesel";
		data[1][2]="Female";
		data[1][3]="Business";
		return data;
	}

}
