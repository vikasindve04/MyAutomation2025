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
	//Webelement
	
	//By make=By.xpath("//select[@id='make']");
	By enginePerformance= By.xpath("//input[@id='engineperformance']");
	By dateOfManufacture=By.xpath("//input[@id='dateofmanufacture']");
	By make=By.xpath("//select[@id='make']");
	/* 
	 need to find remaining  element on page. 
	 */
	//Visibility test cases..
	public boolean  isMakePresent() {
		if (lib.isElementPresent(dr, make))
		return true;
		else {
			return false;
		}
	}
	public boolean  isEnginePerformancePresent() {
		if (lib.isElementPresent(dr, enginePerformance))
		return true;
		else {
			return false;
		}
	}
	// Actions
	public void enterEnginePerformance(int kw) {
		if(lib.isElementPresent(dr, enginePerformance)) {
			dr.findElement(enginePerformance).sendKeys(""+kw);
		}
	}

}
