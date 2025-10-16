package fileHandler;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class ReadPropertyFile_MyPRC {

	@Test
	public void test1() throws IOException {
		
		String path="E:\\MyAutomation2025\\MyAutomation2025\\BasicCoreJava\\src\\fileHandler\\TestData.properties";
	
		FileInputStream file= new FileInputStream(path);
		Properties pr= new Properties();
		pr.load(file);
		System.out.println(pr.getProperty("name"));
		System.out.println(pr.getProperty("name"));
		System.out.println(pr.getProperty("Age"));
		System.out.println(pr.getProperty("Surname"));
		//-------------------reverse String using String Builder----------------
		 String originalStr=pr.getProperty("name");
		 StringBuilder str=new StringBuilder(originalStr);
		 
		String revStr= str.reverse().toString();
		System.out.println(revStr);
		System.out.println("***********************************");
		//-------------------reverse String without using String Builder----------------
		char [] arr=originalStr.toCharArray();
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]);
		}
	}

}
