package seleniumBasicFeatures;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;


import org.testng.annotations.Test;

public class Element_Calander {
	@Test
	public void test1() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		// dr.get("https://demoqa.com/buttons");
		dr.get("https://sampleapp.tricentis.com/101/app.php");

		dr.manage().window().maximize();

		dr.findElement(By.id("nav_automobile")).click();
		Thread.sleep(2000);
		dr.findElement(By.xpath("//button[@id='opendateofmanufacturecalender']")).click();
		String expYear = "2024";
		String expMonth = "March";
		String expDate = "10";
		Thread.sleep(4000);
		WebElement year = dr.findElement(By.xpath("//span[@class='ui-datepicker-year']"));
		String actYear = year.getText();

		while (!actYear.equals(expYear)) {
			dr.findElement(By.xpath("//a[@title='Prev']")).click();
			actYear = dr.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
			}

		// month
		WebElement month = dr.findElement(By.xpath("//span[@class='ui-datepicker-month']"));
		String actMonth = month.getText();
		while (!actMonth.equals(expMonth)) {
			dr.findElement(By.xpath("//a[@title='Prev']")).click();
			actMonth = dr.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
		}

		// date
		dr.findElement(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a[text()='"+expDate+"']")).click();
	}

}
