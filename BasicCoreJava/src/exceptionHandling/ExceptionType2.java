package exceptionHandling;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ExceptionType2 {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		System.out.println("Vikas");
		
		//Exception 1.  InterruptedException
		Thread.sleep(5000);
		 System.out.println("Anand");
		
		//Exception 2.  FileNotFoundException
		FileInputStream file=new FileInputStream("");
		
		// Exception 3. IOException
		Properties prp=new Properties();
		
		//Exception 4. FileNotFoundException
		prp.load(file);
	}

}
