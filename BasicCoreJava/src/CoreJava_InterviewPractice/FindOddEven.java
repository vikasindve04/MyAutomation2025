package CoreJava_InterviewPractice;

import java.util.Scanner;

public class FindOddEven {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scn = new Scanner(System.in);
		System.out.println("Enter any number");
		int number = scn.nextInt();
		if(number%2==0) {
			System.out.println("number is Even");
		}else {
			System.out.println("number is ODD");
		}
	}

}
