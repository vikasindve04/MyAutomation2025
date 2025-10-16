package seleniumBasicFeatures;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class FunctionLibrary {

	//public WebDriver 

//	@Test
	
	public WebDriver launchBrowser(String browser) {
		
		WebDriver driver=null;
		
		if(browser.equals("firefox")) {
		System.setProperty("webdriver.gecko.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\geckodriver.exe");
		
		driver=new FirefoxDriver();

		}else if(browser.equals("chrome")) {
			System.setProperty("webdriver.chrome.driver",
					"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
			
			driver=new ChromeDriver();
		}

		
		//driver.get("https://demoqa.com/buttons");
		//driver.manage().window().maximize();
		return driver;
	}
}
	
