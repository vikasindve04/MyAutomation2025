package fundTransfer;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testing {


@BeforeSuite
	public void beforeSuit() {
		System.out.println("Before fundTransfer Suit");
	}
@AfterSuite
public void afterSuit() {
	System.out.println("after fundTransfer suit");
}
	@BeforeTest
	public void beforefundTransferModule() {
		System.out.println("Before fundTransfer Module");
	}

	@AfterTest
	public void afterfundTransferModule() {
		System.out.println("After fundTransfer Module");
	}

	@BeforeMethod
	public void testBeforeMethod() {
		System.out.println("Before method testing class");
	}

	@AfterMethod
	public void testAfterMethod() {
		System.out.println("After method testing class");
	}

	@BeforeClass
	public void beforeClass() {
		System.out.println("Before Class testing");
	}

	@AfterClass
	public void afterClass() {
		System.out.println("After Class testing");

		System.out.println("*******************************");
	}

	@Test (priority=1)
	public void test1() {
		System.out.println("Test case 1");
	}

	@Test (priority=2)
	public void test2() {
		System.out.println("Test case 2");
		System.out.println(10 / 0);
	}
	/*@Test (priority=0)
	public void reverseString() {
		String orStr="Vikas";
		String  sb=new StringBuilder(orStr).reverse().toString();
		System.out.println(sb);
	}
	@Test
	public void reStringwithoutStringBuilder(){
		 String orStr1="Reyaansh";
		 char [] arr=orStr1.toCharArray();
		 for(int i=arr.length-1;i>0 ;i--) {
			 System.out.print(arr[i]);
		 }
	}//7 
*/}
