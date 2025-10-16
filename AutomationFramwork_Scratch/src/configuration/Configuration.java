package configuration;

public class Configuration {

	public static final String baseURL = "https://sampleapp.tricentis.com/101/index.php";
	public static final String chromeDriverpath = System.getProperty("user.dir")+"\\BrowserDrivers\\"+"chromedriver.exe";
  //public static final String chromeDriverpath=System.getProperty("user.dir")+"\\BrowserDrivers\\"+"chromedriver.exe";
	
	public static final String firefoxDriverpath = System.getProperty("user.dir")+"\\BrowserDrivers\\geckodriver.exe";
	public static final String testDataPath = System.getProperty("user.dir")+"\\src\\testData\\TestData.xlsx";
}
