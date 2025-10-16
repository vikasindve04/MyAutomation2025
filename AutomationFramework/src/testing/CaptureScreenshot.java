package testing;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureScreenshot {
	public static void main(String[] args) throws IOException {
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();

		// navigate to URL
		dr.get("https://demoqa.com/buttons");
		dr.manage().window().maximize();	
		
	    // To create reference of Take screenshot
		TakesScreenshot screenshot=(TakesScreenshot)dr;
		
		
		// Call method to capture screenshot.
		File src=screenshot.getScreenshotAs(OutputType.FILE);
		//copy files to specific location  
		// result.getname() method will return name of test case so that  screenshot name will be same as test case name
		String name=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		FileHandler.copy(src, new File("E:\\MyAutomation2025\\MyAutomation2025\\AutomationFramework\\Screenshots\\testing_"+name+".png"));
		
	}

}
