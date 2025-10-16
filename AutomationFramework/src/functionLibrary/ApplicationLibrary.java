package functionLibrary;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import configuration.Configuration;

public class ApplicationLibrary {
	
	/*
	 * Author:
	 * Date:
	 * Description:
	 * Param:
	 */
	WebDriver driver = null;
	// Launch Browser
	public WebDriver launchBrowser(String browser) {
		
		if (browser.equals("chrome")) {
			System.setProperty("webdriver.chrome.driver", Configuration.chromeDriverpath);
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		} else if (browser.equals("firefox")) {
			System.setProperty("webdriver.gecko.driver", Configuration.firefoxDriverpath);
			driver = new FirefoxDriver();

		}
		return driver;
	}
	/*
	 * Author:
	 * Date:
	 * Description:
	 * Param:
	 */  
	public boolean isElementPresent(WebDriver dr, By element) {

		List<WebElement> ele = dr.findElements(element);

		if (ele.size() > 0)
		{ 
			return true;
		
		}
		else {
			return false;
		}
	}
	public void captureScreenshot(WebDriver dr, String fileName) throws IOException {
		 // To create reference of Take screenshot
		TakesScreenshot screenshot=(TakesScreenshot)dr;
		
		
		// Call method to capture screenshot.
		File src=screenshot.getScreenshotAs(OutputType.FILE);
		//copy files to specific location  
		// result.getname() method will return name of test case so that  screenshot name will be same as test case name
		String timeStamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		FileHandler.copy(src, new File(Configuration.screenshotPath+fileName+"_"+timeStamp+".png"));
		
	}
}
