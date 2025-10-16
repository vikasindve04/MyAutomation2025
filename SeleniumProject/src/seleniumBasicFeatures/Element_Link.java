package seleniumBasicFeatures;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Element_Link {
	

	@Test
	public void test1()  {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/links");

		// How to maximize the browser.

		dr.manage().window().maximize();

		// By Webelemnet id-
		// WebElement wb = dr.findElement(By.id("simpleLink"));

		// by Xpath
		
		WebElement wb = dr.findElement(By.xpath("//a[@id='simpleLink']"));
		//WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
		//WebElement element = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@id='simpleLink']")));
		//element.click();

		Assert.assertEquals(wb.getText(), "Home");

		String parentWindow = dr.getWindowHandle();

		Set<String> wins = dr.getWindowHandles();
		int numOfWins = wins.size();
		wb.click();

		wins = dr.getWindowHandles();
		int numOfwinAfterClick = wins.size();

		Assert.assertEquals(numOfwinAfterClick, numOfWins + 1);
		// Switch window if we have two windows

		for (String s : wins) {

			if (!s.equals(parentWindow)) {
				dr.switchTo().window(s);
			}
			System.out.println(s);
		}
		// if we have multiple windows.
		for (String s : wins) {

			dr.switchTo().window(s);
			if (dr.getTitle().equals("ToolsQA")) {
				break;
			}
			// System.out.println(s);
		}
		WebElement element = dr.findElement(By.xpath("//img[@class='banner-image']"));
		element.click();
		dr.close();
	}
	
}
