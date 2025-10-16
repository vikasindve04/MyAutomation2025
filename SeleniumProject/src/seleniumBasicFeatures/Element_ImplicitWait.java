package seleniumBasicFeatures;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Element_ImplicitWait {
	
	@Test
	public void test1() {
		
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://www.flipkart.com/");
		
		//How to maximize browser
		dr.manage().window().maximize();
		dr.findElement(By.xpath("//a[@title='Login' and @class='_1TOQfO']")).click();
		WebElement el =dr.findElement(By.xpath("//span[text()='Women']"));
		Actions act=new Actions(dr);
		
		act.moveToElement(el).build().perform();
		dr.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		// implicit wait divide given wait time in equal amount and check for that interval 500 500 500 500
		 
		dr.findElement(By.xpath("//a[text()='Flats']")).click();
		// Explicit wait.
			
		WebDriverWait wt=new WebDriverWait(dr, 10);
		wt.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='iToJ4v Kaqq1s']/div[@class='PYKUdo']")));
		//act.dragAndDrop(dr.findElement(By.xpath("//div[@class='iToJ4v Kaqq1s']/div[@class='PYKUdo']"), target))
	
		act.dragAndDropBy(dr.findElement(By.xpath("//div[@class='iToJ4v Kaqq1s']/div[@class='PYKUdo']")), 50, 0).build().perform();
	}

}
