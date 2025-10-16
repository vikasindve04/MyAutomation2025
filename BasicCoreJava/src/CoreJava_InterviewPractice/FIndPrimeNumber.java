package CoreJava_InterviewPractice;

import java.util.Scanner;

public class FIndPrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scn = new Scanner(System.in);
		System.out.println("Enter a number");
		int number = scn.nextInt();
		if (checkPrimeNumber(number)) {
			System.out.println("Number is prime");
		} else {
			System.out.println("Number is NOT prime");
		}
		//FIndPrimeNumber.printPrimeNumber();
		
		String str="Vikas Indve";
	System.out.println(str.replace(" ", ""));	
	}

	public static boolean checkPrimeNumber(int num) {

		for (int i = 2; i <= num / 2; i++) {
			if (num % i == 0) {
				return false;
			}
		}
		return true;

	}
	
	public static void printPrimeNumber() {
		for(int i=2;i<=100;i++) {
			if(i%2!=0)
			{
				System.out.println(i);
			}
			
		}
	}
}
