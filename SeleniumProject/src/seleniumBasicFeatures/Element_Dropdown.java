package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Element_Dropdown {

	@Test
	public void test1() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://sampleapp.tricentis.com/101/app.php");
		
		dr.manage().window().maximize();
		
		WebElement drd=dr.findElement(By.xpath("//select[@id='make']"));
		 Select sel=new Select(drd);
		 sel.selectByIndex(4);
		 Thread.sleep(2000);
		 sel.selectByValue("Porsche");
	}
}
