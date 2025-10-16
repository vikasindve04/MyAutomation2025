package testScript.Home;

import org.junit.BeforeClass;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import configuration.Configuration;
import driver.Driver;
import pages.Home.HomePage;

public class TestIssue extends Driver {

	WebDriver dr;

	@BeforeMethod
	public void navigate() {

		//dr.get(Configuration.baseURL);
	}

	@BeforeClass
	public void setup() {

		dr = lib.launchBrowser("Chrome");
		//HomePage hp = new HomePage(dr);
		dr.get(Configuration.baseURL);
	}

	@Test
	public void test1() {
		System.out.println("Teeeet");
	}
}
