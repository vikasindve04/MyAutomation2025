package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Element_IFrame {
	@Test
	public void test1() throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		WebDriver dr = new ChromeDriver();
		// navigate to URL
	
		dr.get("https://paytmmall.com/");

		dr.manage().window().maximize();
		dr.findElement(By.xpath("//div[text()='Log In/Sign Up']")).click();
		Thread.sleep(7000);
		
		   System.out.println("testttt");
        // dr.switchTo().frame(0);
		
		//WebElement iframe=dr.findElement();
		
		//dr.switchTo().frame(dr.findElement(By.xpath("//iframe[@id='oauth-iframe']")));
		
		WebDriverWait wait= new WebDriverWait(dr, 2000);
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(By.id("oauth-iframe")));
		
		//dr.findElement(By.xpath("//a[text()='privacy policy']")).click();
		// switch to another frame
		
		 /*WebElement privacyLink = wait.until(
		            ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='privacy policy']")));
		        privacyLink.click();*/
		     
	}
	

}
