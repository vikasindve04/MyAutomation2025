package basicFunctions;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ParametersConcept {
	@Test
	@Parameters({"browser","instance"})
	public void launchBrowser(String br,int a) {
		System.out.println("Launch "+br+ a +" Browser");

	}

}
