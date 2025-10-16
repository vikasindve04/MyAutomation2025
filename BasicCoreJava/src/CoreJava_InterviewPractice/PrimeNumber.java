package CoreJava_InterviewPractice;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter Number");
		int num = scn.nextInt();
		PrimeNumber pm = new PrimeNumber();
		if (isPrime(num)) {
			System.out.println("Number is prime");
		} else {
			System.out.println("Number is NOT prime");
		}
		
	}

	public static boolean isPrime(int num) {

		for (int i = 2; i <= i / num; i++) {
			if (num % i == 0) {
				return false;
			}

		}
		return true;
	}

}
