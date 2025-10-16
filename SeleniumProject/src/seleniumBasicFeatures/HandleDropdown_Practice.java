package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class HandleDropdown_Practice {
	
	@Test
	public void test1() {
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://sampleapp.tricentis.com/101/app.php");
		
		dr.manage().window().maximize();
		
		WebElement ddr= dr.findElement(By.xpath("//select[@id='make']"));
		Select sel= new Select(ddr);
		
		sel.selectByValue("BMW");
		
	}
	@Test
	public void test2() {
		WebDriver dr = new ChromeDriver();
		WebElement ddr= dr.findElement(By.xpath("//select[@id='make']"));
		Select sel= new Select(ddr);
		
		sel.selectByValue("BMW");
	}

}
