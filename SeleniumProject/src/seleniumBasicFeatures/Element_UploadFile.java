package seleniumBasicFeatures;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Element_UploadFile {

	@Test
	public void test1() throws AWTException, InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();	
		dr.get("https://demoqa.com/upload-download");
		
		dr.manage().window().maximize();
		Thread.sleep(2000);
		dr.findElement(By.xpath("//label[@for='uploadFile']")).click();
		
		Robot robot =new Robot();
		
		StringSelection str=new StringSelection("E:\\MyAutomation2025\\MyAutomation2025\\AutomationFramework\\Screenshots\\testing.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(str,null);
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.delay(2000);
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}
}
