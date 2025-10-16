package testScripts.Home;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import configuration.Configuration;
import driver.Driver;
import pages.Home.HomePage;

public class TC_HomePage_Validation extends Driver {

	WebDriver dr;
	HomePage homePage;
	pages.Automobile.EnterVehicleData automobileEnterVehicleData;
	pages.Truck.EnterVehicleData truckEnterVehicleData;
	pages.Motorcycle.EnterVehicleData motorCycleEnterVehicleData;
	pages.Camper.EnterVehicleData camperEnterVehicleData;

	@BeforeClass
	@Parameters("browser")
	public void setUp(String browser) {
		this.dr = lib.launchBrowser(browser);
		homePage = new HomePage(dr);
		automobileEnterVehicleData = new pages.Automobile.EnterVehicleData(dr);
		truckEnterVehicleData = new pages.Truck.EnterVehicleData(dr);
		motorCycleEnterVehicleData = new pages.Motorcycle.EnterVehicleData(dr);
		camperEnterVehicleData = new pages.Camper.EnterVehicleData(dr);
	}

	@BeforeMethod

	public void navigate() {

		dr.get(Configuration.url);
	}

	@Test(priority = 1)
	public void testAutomobileLink() {
		// Step 1 Verify automobile link is present on Home page.
		Assert.assertTrue(homePage.isAutomobilePresent(), "Automation link is not present");
		// verify automobile link is working
		homePage.clickAutomobile();
		// Verify Enter Vehicle data page is displaying.
		Assert.assertTrue(automobileEnterVehicleData.isMakePresent(), "Enter Vehicle data page is not displayed");
	}

	@Test(priority = 2)
	public void testTrucklink() {
		System.out.println(" Priority 2");
	}

	@Test(priority = 3)
	public void testCamperLink() {
		System.out.println(" Priority 3");
	}

	@Test
	public void testMotorcycleLink() {
		System.out.println(" Check Default Priority ");
	}

	@AfterMethod // this method annotation executes after every test execution.
	public void afterMethod(ITestResult result) {

		if (ITestResult.FAILURE == result.getStatus()) {

			try {
				lib.captureScreenshot(dr, result.getName());
			} catch (Exception e) {
				System.out.println("Exception while taking screenshot" + e.getMessage());
			}
		}
	}

	@AfterClass
	public void tearDown() {
		System.out.println(" check Teardown");
		dr.close();
	}
}
