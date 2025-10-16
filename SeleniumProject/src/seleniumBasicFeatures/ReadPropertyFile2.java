package seleniumBasicFeatures;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadPropertyFile2 {

	@Test
	public void test1() throws IOException {
		
		String filePath ="E:\\MyAutomation2025\\MyAutomation2025\\BasicCoreJava\\src\\fileHandler\\TestData.properties";
		FileInputStream file=new FileInputStream(filePath);
		
		Properties p=new Properties();
		p.load(file);
		System.out.println(p.getProperty("name"));
		System.out.println(p.getProperty("Age"));
		System.out.println(p.getProperty("Surname"));
	}
}
