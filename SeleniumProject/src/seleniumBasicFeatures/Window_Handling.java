package seleniumBasicFeatures;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Window_Handling {
	@Test
	public void test1() throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		WebDriver dr = new ChromeDriver();
		dr.get("https://demoqa.com/browser-windows");
		dr.manage().window().maximize();
		Thread.sleep(2000);
		//WebDriver driver=null;
		WebDriverWait wait = new WebDriverWait(dr,5);
		
		
		dr.findElement(By.xpath("//button[@id='windowButton']")).click();
		dr.findElement(By.xpath("//button[@id='windowButton']")).click();
		dr.findElement(By.xpath("//button[@id='windowButton']")).click();
		String parentWin = dr.getWindowHandle();

		Set<String> wins = dr.getWindowHandles();

		for (String s : wins) {

			if(!s.equals(parentWin))
			{
			dr.switchTo().window(s);
			dr.close();
			}
			else {
				System.out.println(" You are on Parent window");
			}

		}
	}

}
