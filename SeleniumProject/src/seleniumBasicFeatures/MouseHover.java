package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class MouseHover {
	@Test
	public void test1(){
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		//dr.get("https://demoqa.com/buttons");
		dr.get("https://www.flipkart.com/");
		
		dr.manage().window().maximize();
		// Double Click , right click , mouse Hover,drag and drop
		//dr.findElement(By.xpath("//span[@role='button' and @class='_30XB9F']")).click();
		
		dr.findElement(By.xpath("//a[@aria-label='Mobiles & Tablets']")).click();
		// //div[@class='_3ETuFY']/div[@class='_3ETuFY']
		
		WebElement drag= dr.findElement(By.xpath("//div[@class='iToJ4v Kaqq1s']"));
		
		//drag operation
		Actions act=new Actions(dr);
		act.dragAndDropBy(drag, 50, 0).build().perform();
		//dr.findElement(By.xpath("//a[text()='Jeans']")).click();
		
	}

}
