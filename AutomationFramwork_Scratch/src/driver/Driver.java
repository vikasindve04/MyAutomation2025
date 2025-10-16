package driver;

import java.io.IOException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import functionLibrary.ApplicationLibrary;
import functionLibrary.ExcelFunctionLibrary2;

public class Driver  {

	public ApplicationLibrary lib;
	public ExcelFunctionLibrary2 excelLib;
	
	@BeforeSuite
	public void oneTimeSetup() throws IOException {
		
	  lib=new ApplicationLibrary();
	  
	  //excelLib=new ExcelFunctionLibrary2(Configuration.testDataPath);
	}
	@AfterSuite
	public void oneTimeTearDown() {
		
	}
}
