package seleniumBasicFeatures;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Elements_Alert {
	@Test
	public void  test1() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();
		dr.get("https://demoqa.com/alerts");
		dr.manage().window().maximize();
		
		// Simple alert accept.
		/*dr.findElement(By.xpath("//button[@id='alertButton']")).click();
		Alert alt=dr.switchTo().alert();
		alt.accept();*/
		
		// alert Dismiss or cancel.
		/*dr.findElement(By.xpath("//button[@id='confirmButton']")).click();
		Alert alt=dr.switchTo().alert();
		alt.dismiss();*/
		
		// Prompt box--
		Thread.sleep(2000);
		dr.findElement(By.xpath("//button[@id='promtButton']")).click();
		Thread.sleep(2000);
		Alert alt=dr.switchTo().alert();
		
		alt.sendKeys("Vikas Indve");
		alt.accept();
		}

}
