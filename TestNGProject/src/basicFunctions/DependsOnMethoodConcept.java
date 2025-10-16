package basicFunctions;

import org.testng.annotations.Test;

public class DependsOnMethoodConcept {

	@Test
	public void launchBrowser() {
		System.out.println("launchBrowser 1");
		//System.out.println(10/0);
	}
	@Test(dependsOnMethods="launchBrowser")
	public void login() {
		System.out.println("login");
	}
	@Test (dependsOnMethods="login" ,priority=1)
	public void logOut() {
		System.out.println("logOut");
	}
	@Test(dependsOnMethods="login")
	public void verifyHomepage() {
		System.out.println("verifyHomepage");
		
	}
}
