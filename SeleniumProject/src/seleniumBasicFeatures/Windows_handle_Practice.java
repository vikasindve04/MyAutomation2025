package seleniumBasicFeatures;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Windows_handle_Practice {
	@Test

	public void testWindowHandle() throws InterruptedException {

		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// Navigate to URL
		dr.get("https://demoqa.com/browser-windows");
		// Maximize browser
		dr.manage().window().maximize();
		Thread.sleep(2000);

		//to open new tab.
		//dr.findElement(By.xpath("//button[@id='tabButton']")).click();
		
		// To Open New WIndow
		Thread.sleep(2000);
		dr.findElement(By.xpath("//button[@id='windowButton']")).click();

		String parentWindow = dr.getWindowHandle();
		Set<String> wins = dr.getWindowHandles();
		//wins = dr.getWindowHandles();
		//int numOfwinAfterClick = wins.size();
		// int numOfWins = wins.size();
		// Assert.assertEquals(numOfwinAfterClick, numOfWins + 1);
		for (String s : wins) {
			if (!s.equals(parentWindow)) {
				dr.switchTo().window(s);
				System.out.println(dr.getTitle());
				dr.close();
			}
		}
	}
}
