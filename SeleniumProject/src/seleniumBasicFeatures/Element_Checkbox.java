package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Element_Checkbox {
	@Test
	public void test3() {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/checkbox");
		dr.manage().window().maximize();
		dr.findElement(By.xpath("//button[@aria-label='Toggle']")).click();
		
		//dr.findElement(By.xpath("//button[@aria-label='Toggle']")).click();
		
		//label[@for='tree-node-desktop']
		 dr.findElement(By.xpath("//label[@for='tree-node-documents']")).click();
		 dr.findElement(By.xpath("//button[@title=\"Toggle\"]")).click();
		//
	}

}
