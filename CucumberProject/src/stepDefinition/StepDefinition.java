package stepDefinition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import org.openqa.selenium.chrome.ChromeDriver;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class StepDefinition {
	WebDriver dr;

	@Given("^application is up and running\\.$")
	public void application_is_up_and_ruuning() throws Throwable {
		System.setProperty("webdriver.chrome.driver",
				"E:\\MyAutomation2025\\MyAutomation2025\\Drivers\\chromedriver.exe");

		dr = new ChromeDriver();
		// navigate to URL
		dr.get("https://www.flipkart.com/");
		// How to maximize browser
		dr.manage().window().maximize();
		
	}
	@When("^I enter valid credentials$")
	public void i_enter_valid_credentials() throws Throwable {
		dr.findElement(By.xpath("//a[@class='_1TOQfO' and @title='Login']")).click();
		dr.findElement(By.xpath("//input[@class='r4vIwl BV+Dqf']")).sendKeys("Vikasindve04@gmail.com");
		
		dr.findElement(By.xpath("//button[@class='QqFHMw twnTnD _7Pd1Fp']")).click();
	}
	@Then("^I should be logged in to application$")
	public void i_should_be_logged_in_to_application() throws Throwable {
		System.out.println("Home Page is displayed.");
		System.out.println(dr.getTitle());
	}

	@When("^I enter (.*) and (.*)$")
	public void enter_login_details(String userName, String password) {

		System.out.println("Username is " + userName + ", password:" + password);
		//dr.findElement(By.xpath("//a[@class='_1TOQfO' and @title='Login']")).click();
		dr.findElement(By.xpath("//input[@class='r4vIwl BV+Dqf']")).sendKeys(userName);
		
		dr.findElement(By.xpath("//button[@class='QqFHMw twnTnD _7Pd1Fp']")).click();
	}
}
