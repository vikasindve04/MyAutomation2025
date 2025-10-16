package functionLibrary;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import configuration.Configuration;

public class ApplicationLibrary {
	
	WebDriver driver;
	public WebDriver launchBrowser(String browserName) {
		
		if (browserName.equals("Chrome")) {
			System.setProperty("webdriver.chrome.driver",Configuration.chromeDriverpath);
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		} else if (browserName.equals("firefox")) {
			System.setProperty("webdrive.gecko.driver", Configuration.firefoxDriverpath);
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		}
		return driver;
	}

	public boolean isElementPresent(WebDriver dr, By element) {
		List<WebElement> ele = dr.findElements(element);
		if (ele.size() > 0) {
			return true;
		} else {
			return false;
		}
	}
}