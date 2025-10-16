package seleniumBasicFeatures;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Element_TextBox {

	@Test
	public void test2() {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/text-box");

		// How to maximize the browser.

		dr.manage().window().maximize();
		//enter full name
		
		//((JavascriptExecutor)driver).executeScript("scroll(0,400)");
		
		dr.findElement(By.xpath("//input[@id='userName']")).sendKeys("Vikas indve");
		//
		dr.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("vikasindve04@gmail.com");
		dr.close();
		
		
	}


}
