package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Element_Practice_Form {

	@Test
	public void test1() {
		
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		
		 WebDriver dr=new ChromeDriver();
		 dr.get("https://demoqa.com/automation-practice-form");
		 dr.findElement(By.xpath("//input[@id='firstName']")).sendKeys("Firts Name");
		 dr.findElement(By.xpath("//input[@id='lastName']")).sendKeys("Last name");
		 dr.findElement(By.xpath("//input[@id='userEmail']")).sendKeys("User@email.com");
	}
}
