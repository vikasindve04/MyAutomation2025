package seleniumBasicFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Element_Button {
	FunctionLibrary fl=new FunctionLibrary();
	
	@Test
	@Parameters("browser")
	public void test1( String browser) {
		
		//fl.launchBrowser("chrome");

		// navigate to URL
		WebDriver dr=fl.launchBrowser(browser);
		dr.get("https://demoqa.com/buttons");
		dr.manage().window().maximize();
		
		//dr.findElement(By.xpath("//button[@id='doubleClickBtn']"));
		
		dr.findElement(By.xpath("//button[text()='Click Me']")).click();
	}

}
