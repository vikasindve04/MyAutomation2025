package seleniumBasicFeature_MyPrc;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class FirstSeleniumClass {

	@Test
	public void launchBrowser() {
		// System.out.println("Launch Browser");
		// System.setProperty("webdriver.chrome.driver",
		// "E:\\MyAutomation2025\\MyAutomation2025\\AutomationFramework\\BrowserDrivers\\chromedriver.exe");
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		
		WebDriver dr = new ChromeDriver();
		
		dr.get("https://sampleapp.tricentis.com/101/app.php");
		 ((JavascriptExecutor) dr).executeScript("window.open();");
		dr.manage().window().maximize();
		
	}
}
