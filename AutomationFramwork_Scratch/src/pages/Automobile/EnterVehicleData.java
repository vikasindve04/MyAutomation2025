package pages.Automobile;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import functionLibrary.ApplicationLibrary;

public class EnterVehicleData {

	WebDriver dr;
	ApplicationLibrary lib = new ApplicationLibrary();
	public EnterVehicleData(WebDriver dr) {
		
		this.dr=dr;
	}
	// WebElements-------
	By make=By.id("make");
	By EnginePerformance=By.id("engineperformance");
	// need to add more elements present on page.
	
	//Visibility
	public boolean isMakePresent() {
		
		if(lib.isElementPresent(dr, make)) {
			return true;
		}
		else {
			return false;
		}
	}
public boolean isEnginePerformancePresent() {
		
		if(lib.isElementPresent(dr, EnginePerformance)) {
			return true;
		}
		else {
			return false;
		}
	}
//Actions 
public void enterEnginePerformance(int data) {
	dr.findElement(EnginePerformance).sendKeys(""+data);
	  
}
}
