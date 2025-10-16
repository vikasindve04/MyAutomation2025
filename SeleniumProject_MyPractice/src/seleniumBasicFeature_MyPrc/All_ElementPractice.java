package seleniumBasicFeature_MyPrc;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.concurrent.TimeUnit;

import javax.xml.ws.Response;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class All_ElementPractice {

	@Test
	public void test1() {

		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		WebDriver dr = new ChromeDriver();
		dr.get("https://demoqa.com/text-box");
		dr.manage().window().maximize();
		WebElement txtFname = dr.findElement(By.xpath("//input[@id='userName']"));
		txtFname.sendKeys("Vikas");
		WebElement txtEmail = dr.findElement(By.xpath("//input[@id='userEmail']"));
		txtEmail.sendKeys("vikasindve04@gmail.com");
		WebElement txtCurrentAddress = dr.findElement(By.xpath("//textarea[@id='currentAddress']"));
		txtCurrentAddress.sendKeys("Indore-Pune");
		WebElement txtPermanentAddress = dr.findElement(By.xpath("//textarea[@id='permanentAddress']"));
		txtPermanentAddress.sendKeys("Indore-Pune");
		// Here i have applied Implicit Wait
			//dr.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
		// Below is explicit wait
			WebDriverWait wait=new WebDriverWait(dr, 10);
			wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='submit']")));
			  // Cast the driver to JavascriptExecutor
	        JavascriptExecutor js = (JavascriptExecutor) dr;

	        // Scroll down by 500 pixels (0 for horizontal, 500 for vertical)
	        js.executeScript("window.scrollBy(0, 500);");
		dr.findElement(By.xpath("//button[@id='submit']")).click();
		String para = dr.findElement(By.xpath("//p[@id=\"name\"]")).getText();
		System.out.println(para);
		// Assert.assertEquals(para, "Vikas");

		dr.findElement(By.xpath("//li[@id=\"item-1\"]/span[contains(text(),\"Check Box\")]")).click();
		dr.findElement(By.xpath("//button[@title=\"Toggle\"]")).click();
		dr.findElement(By.xpath("//input[@id=\"tree-node-downloads\"]")).click();
		
	}
	public void test2() throws AWTException {
		
		Robot robot=new Robot();
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.delay(10);
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		// Implicit Wait
		WebDriver dr = new ChromeDriver();
		
		// Explicit wait..
		
	}

}
