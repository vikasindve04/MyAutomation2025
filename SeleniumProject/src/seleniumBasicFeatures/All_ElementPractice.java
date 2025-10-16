package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class All_ElementPractice {
	@Test
	public void test1() {
		
		System.setProperty("webdriver.chrome.driver", "E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		
		WebDriver dr= new ChromeDriver();
		dr.get("https://sampleapp.tricentis.com/101/app.php");
		dr.manage().window().maximize();
		
		WebElement el=dr.findElement(By.xpath("//select[@id='make']"));
		Select sel=new Select(el);
		sel.selectByValue("Honda");
		
	}

}
