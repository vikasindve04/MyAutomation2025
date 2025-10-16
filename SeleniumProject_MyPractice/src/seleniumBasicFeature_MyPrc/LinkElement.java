package seleniumBasicFeature_MyPrc;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class LinkElement {
	
	@Test
	public void test1(){
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		
		WebDriver dr = new ChromeDriver();
		
		dr.get("https://sampleapp.tricentis.com/101/app.php");
		 //((JavascriptExecutor) dr).executeScript("window.open();");
		dr.manage().window().maximize();
		WebElement autoMobile= dr.findElement(By.xpath("//div[@class=\"main-navigation\"]//a[@id=\"nav_automobile\"]"));
		String linkText=autoMobile.getText();
		 System.out.println(linkText); 
		autoMobile.click();
		 
		WebElement el=dr.findElement(By.id("make"));
		
		Select sel=new Select(el);
		
		sel.selectByValue("Ford");
		((JavascriptExecutor) dr).executeScript("window.open('');");
		
	}

}
