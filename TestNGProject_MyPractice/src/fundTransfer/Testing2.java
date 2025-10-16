package fundTransfer;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Testing2 {
	@BeforeMethod
	public void testBeforeMethod() {
		System.out.println("Before method testing2 class");
	}
	@AfterMethod
	public void testAfterMethod() {
		System.out.println("After method testing2 class");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("Before Class testing2");
	}@AfterClass
	public void afterClass() {
		System.out.println("After Class testing2");
	}
	
	@Test
	public void test1() {
		System.out.println("Test case 1");
	}
	@Test
	public void test2() {
		System.out.println("Test case 2");
		System.out.println(10/0);
	}
}
