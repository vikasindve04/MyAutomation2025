package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Element_RadioButton {
	
	@Test
	public void test4() {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/radio-button");
		dr.manage().window().maximize();
		dr.findElement(By.xpath("//label[@for='yesRadio']")).click();
	}

}
