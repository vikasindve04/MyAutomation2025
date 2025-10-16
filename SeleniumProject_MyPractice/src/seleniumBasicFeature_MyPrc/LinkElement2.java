package seleniumBasicFeature_MyPrc;



import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LinkElement2 {
	public static void main(String[] args) {
		
		LinkElement2 lm=new LinkElement2();
		lm.printEvenNumber(0);
	}

	@Test(enabled=false)
	public void test1() {
		
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");
		WebDriver driver= new ChromeDriver();
		driver.get("https://demoqa.com/links");
		driver.manage().window().maximize();
		WebElement link=driver.findElement(By.id("simpleLink"));
		System.out.println(link.getText());
		
		//validate text of link.
		Assert.assertEquals(link.getText(), "HomeSSX");
		// varify link is working.
		
	}
	@Test(enabled=false)
	public void test2() {
		 int a=4;
		 int b=6;
		 a=a-b;//5
		 b=a+b;//10
		 a=b-a;//5
		 System.out.println("After Swapping A: "  +a+ " and B is: " +b);
		 
	}
	
	public void printEvenNumber(int num) {
		 if(num>100) {
			 return;			
		 }
		 System.out.println(num);
		 printEvenNumber(num+2);
	}

}
