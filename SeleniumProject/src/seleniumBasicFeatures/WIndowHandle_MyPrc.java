package seleniumBasicFeatures;

import java.awt.Window;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WIndowHandle_MyPrc {

	@Test
	public void test1() {

		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/links");

		// How to maximize the browser.

		dr.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)dr;
		js.executeScript("window.scrollBy(0,500);");
		WebElement wb = dr.findElement(By.xpath("//a[@id='simpleLink']"));
		Assert.assertEquals(wb.getText(), "Home");
		String parentWindow=dr.getWindowHandle();	
		Set<String> winList=dr.getWindowHandles();
		int numberOfWindows=winList.size();
		wb.click();
		winList=dr.getWindowHandles();
		int numberofWinAfterClick=winList.size();
		
		Assert.assertEquals(numberofWinAfterClick, numberOfWindows+1);
		// Switch window if we have two windows
		for(String s:winList) {
			if(!s.equals(parentWindow)) {
				dr.switchTo().window(s);
			}
			System.out.println(s);
		}
	}
}
