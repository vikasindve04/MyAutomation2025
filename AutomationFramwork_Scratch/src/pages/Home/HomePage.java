package pages.Home;

import static org.testng.Assert.fail;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import functionLibrary.ApplicationLibrary;
import pages.Automobile.EnterVehicleData;

public class HomePage {

	WebDriver dr;
	ApplicationLibrary lib = new ApplicationLibrary();
	
	public HomePage(WebDriver dr) {

		this.dr = dr;
	}

	// WebElements--
	By automobile = By.xpath("//div[@class='main-navigation']/ul/li/a[@id='nav_automobile']");
	By truck = By.xpath("//div[@class='main-navigation']/ul/li/a[@id='nav_truck']");
	By camper = By.xpath("//div[@class='main-navigation']/ul/li/a[@id='nav_camper']");
	By motorcycle = By.xpath("//div[@class='main-navigation']/ul/li/a[@id='nav_motorcycle']");

	// Check if element is present

	public boolean isAutomobilePresent() {

		if (lib.isElementPresent(dr, automobile)) {
			return true;
		} else {
			return false;

		}
	}
	public boolean isTruckPresent() {

		if (lib.isElementPresent(dr, truck)) {
			return true;
		} else {
			return false;

		}
	}
	public boolean isCamperPresent() {

		if (lib.isElementPresent(dr, camper)) {
			return true;
		} else {
			return false;

		}
	}
	public boolean isMotorcyclePresent() {

		if (lib.isElementPresent(dr, camper)) {
			return true;
		} else {
			return false;

		}
	}
	// check if element is Clickable.
	public void ClickAutomobile() {
		if(isAutomobilePresent()) {
		dr.findElement(automobile).click();
		}
	}

	public void ClickTruck() {
		if(isTruckPresent())
		dr.findElement(truck).click();
	}

	public void ClickCamper() {
		if(isCamperPresent())
		dr.findElement(camper).click();
	}

	public void ClickMotorcycle() {
		if(isMotorcyclePresent())
		dr.findElement(motorcycle).click();
	}
}
