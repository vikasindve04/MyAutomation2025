package testing;

import org.testng.annotations.Test;

import driver.Driver;

public class Testing extends Driver {
	

	@Test
	public void test1()
	{
		lib.launchBrowser("chrome");
		System.out.println("Hee");
	}
}
