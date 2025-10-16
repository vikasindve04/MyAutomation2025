package seleniumBasicFeatures;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class BrokenLinkAndOtherOperations {
	@Test
	public void test1() {
		
		System.setProperty("webdriver.chrome.driver", "E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://www.eddymens.com/blog/page-with-broken-pages-for-testing-53049e870421");
		driver.manage().window().maximize();
		List<WebElement> list=driver.findElements(By.tagName("a"));
		System.out.println("Total Links on Page" + list.size());
		for(WebElement link:list) {
			String url=link.getAttribute("href");
			//System.out.println(url);
			if(url==null || url.isEmpty()) {
				System.out.println("Broken link is "+ link.getText());
				continue;
			}
		}
	}
	
}

