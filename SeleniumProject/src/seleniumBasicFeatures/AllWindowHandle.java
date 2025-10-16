package seleniumBasicFeatures;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AllWindowHandle {

	@Test
	public void test1() {
		System.setProperty("webdriver.chrome.driver", "E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
	}
}
