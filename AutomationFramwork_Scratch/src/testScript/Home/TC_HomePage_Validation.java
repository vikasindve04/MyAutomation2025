package testScript.Home;



import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import configuration.Configuration;
import driver.Driver;
import functionLibrary.ApplicationLibrary;
import pages.Home.HomePage;

public class TC_HomePage_Validation extends Driver {
	WebDriver dr;
	HomePage hp;
	//ApplicationLibrary lib = new ApplicationLibrary();
	pages.Automobile.EnterVehicleData automobileEnterVehicleData;
	pages.Truck.EnterVehicleData truckEnterVehicleData;
	pages.Camper.EnterVehicleData camperEnterVehicleData;
	pages.MotorCycle.EnterVehicleData motorCycleEnterVehicleData;
	
	

	@BeforeClass	
	public void setup() {
		 
		dr = lib.launchBrowser("Chrome");
		HomePage hp = new HomePage(dr);
		automobileEnterVehicleData = new pages.Automobile.EnterVehicleData(dr);
		truckEnterVehicleData = new pages.Truck.EnterVehicleData(dr);
		camperEnterVehicleData = new pages.Camper.EnterVehicleData(dr);
		motorCycleEnterVehicleData = new pages.MotorCycle.EnterVehicleData(dr);
		//dr.get(Configuration.baseURL);
	}
	@BeforeMethod
	public void navigate() {
		  
		   dr.get(Configuration.baseURL);
	}
	@Test
	public void testAutomobileLink() {
		// Verify is Automobile link is present.
		HomePage hp = new HomePage(dr);
		Assert.assertTrue(hp.isAutomobilePresent(), "Automobile Link is not present");
		// Verify Automobile link is Clickable
		hp.ClickAutomobile();
		// Verify Enter Vehilce data page is displayed.

		Assert.assertTrue(automobileEnterVehicleData.isMakePresent(), "Enter Vehilce data page is Not displayed");
	}
	@Test
	public void testCamperLink() {
		// Verify is Camper link is present.
		HomePage hp = new HomePage(dr);
				Assert.assertTrue(hp.isAutomobilePresent(), "Camper Link is not present");
				// Verify Camper link is Clickable
				hp.ClickAutomobile();
				// Verify Enter Vehilce data page is displayed.

				Assert.assertTrue(automobileEnterVehicleData.isMakePresent(), "Enter Vehilce data page is Not displayed");
	}
	@Test
	public void testTruckLink() {

	}
	@Test
	public void testMotorcycleLink() {

	}

	@AfterClass
	public void tearDown() {
		this.dr.close();
	}

}
