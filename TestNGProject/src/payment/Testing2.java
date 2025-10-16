package payment;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testing2 {

	@BeforeTest
	public void beforePaymentModule() {
		System.out.println("Before fund transfer Module");
	}
	@AfterTest
	public void afterPaymentModule() {
		System.out.println("after fund transfer Module");
	}

	@BeforeClass
	public void beforeclass() {
		System.out.println("befor  testing class.");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After Class testing");
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("befor method testing class.");

	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("After method testing class.");
	}

	@Test
	public void test1() {
		System.out.println(" Test case 1");
	}

	@Test
	public void test2() {
		System.out.println(" Test case 2");
	}

	@Test
	public void test3() {
		System.out.println(" Test case 3");
		System.out.println(10 / 0);
	}
}
