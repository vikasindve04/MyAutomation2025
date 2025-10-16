package driver;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import functionLibrary.ApplicationLibrary;
import functionLibrary.ExcelFunctionLibrary;

public class Driver {
	public ApplicationLibrary lib;   //Global Variable
	public ExcelFunctionLibrary xlLib; //Global Variable
	

	@BeforeSuite
	public void oneTimeSetup() {
		
		lib=new ApplicationLibrary();
		xlLib=new ExcelFunctionLibrary();
		
		
// here we can write the logic for -----
  //Login to dependent machines.
 //Clear Database
// Delete Log files
// update flags web.Config file 
	 
	}
	@AfterSuite
    public void oneTimeTearDown() {
		
	}
}
