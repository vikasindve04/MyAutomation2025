package myfun;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated' method stub
		System.setProperty("webdriver.chrome.driver","E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		

		WebDriver dr=new ChromeDriver();
		//navigate to URL
		dr.get("https://www.selenium.dev/documentation/selenium_manager/");
		
		// How to maximize the browser.
		dr.manage().window().maximize();
		
	}

}
