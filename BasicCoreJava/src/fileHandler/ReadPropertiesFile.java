package fileHandler;

import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

public class ReadPropertiesFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		System.out.println(System.getProperty("user.dir"));
		// E:\MyAutomation2025\MyAutomation2025\BasicCoreJava\src\fileHandler\TestData.properties

		// Step 1: FilePath
		String filePath = System.getProperty("user.dir") + "\\src\\fileHandler\\TestData.properties";

		// Step 2: Crate fileinput stream object
		FileInputStream file = new FileInputStream(filePath);

		// Step 3: Create Properties class object
		Properties p = new Properties();
		// Step 4: Call Load Function
		p.load(file);
		System.out.println(p.getProperty("name"));
		System.out.println(p.getProperty("Age"));
		System.out.println(p.getProperty("Surname"));
	}
}
