package CoreJava_InterviewPractice;

import java.util.Scanner;

import org.testng.annotations.Test;

public class palindrom_StringAndNumber {

	@Test
	public void test1() {
		
		 Scanner scanner = new Scanner(System.in);
	        
	        System.out.print("Enter a number: ");
	        int number = scanner.nextInt();
	        int reversed = 0;

	        while (number != 0) {
	            int digit = number % 10;       // Get the last digit
	            reversed = reversed * 10 + digit; // Append digit to reversed
	            number /= 10;                  // Remove the last digit
	        }

	        System.out.println("Reversed number: " + reversed);
	    }
	}

