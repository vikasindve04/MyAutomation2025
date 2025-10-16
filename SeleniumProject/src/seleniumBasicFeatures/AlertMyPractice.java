package seleniumBasicFeatures;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AlertMyPractice {

	@Test
	public void test1() {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();
		dr.get("https://demoqa.com/alerts");
		dr.manage().window().maximize();
		JavascriptExecutor js=(JavascriptExecutor)dr;
		js.executeScript("window.scrollBy(0, 500);");
		// Simple Alert Move and Accept
			/*dr.findElement(By.xpath("//button[@id='alertButton']")).click();
		
			Alert alt=dr.switchTo().alert();
			alt.accept();*/
		// alert Dismiss or cancel.
		   dr.findElement(By.xpath("//button[@id='confirmButton']")).click();
		    Alert alt=dr.switchTo().alert();
		    alt.dismiss();
	}
	
}
