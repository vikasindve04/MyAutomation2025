package exceptionHandelingPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class CheckedException {

	public static void main(String[] args) throws InterruptedException, IOException   {
		// TODO Auto-generated method stub

		
		System.out.println("Vikas");
		//1. Unhandled InterruptedException
		Thread.sleep(5000);
		System.out.println("Indve");
		
		//2. Unhandled FileNotFoundException
		
		FileInputStream file=new FileInputStream("");
		
		Properties p=new Properties();
		//3. IOException
		p.load(file);
	}

}
