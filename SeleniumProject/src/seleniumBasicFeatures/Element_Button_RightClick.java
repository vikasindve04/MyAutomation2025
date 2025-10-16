package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Element_Button_RightClick {
	@Test
	public void test1(){
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/buttons");
		
		dr.manage().window().maximize();
		// Double Click , right click , mouse Hover,drag and drop
		 Actions act=new Actions(dr);
		 WebElement Ele= dr.findElement(By.xpath("//button[@id='rightClickBtn']"));
		
		 ////a[@title='Login' and @class='_1TOQfO']
		 
		 act.contextClick(Ele).build().perform();
	}


}
