package seleniumBasicFeatures;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Element_Webtable {
	@Test
	public void test2() {
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();
		// Maximize browser
				dr.manage().window().maximize();
		//Navigate to URL
		dr.get("https://www.w3schools.com/html/html_tables.asp");
		List<WebElement> rows= dr.findElements(By.xpath("//table[@id='customers']/tbody/tr"));
		for(int r=2;r<=rows.size();r++) {
			
			List<WebElement> columns= dr.findElements(By.xpath("//table[@id='customers']/tbody/tr["+r+"]/td"));
			
			for(int c=1;c<=columns.size();c++) {
				WebElement ele=dr.findElement(By.xpath("//table[@id='customers']/tbody/tr["+r+"]/td["+c+"]"));
				 System.out.println(ele.getText());
			}
		}
		
	}

}
