package stringClass;

import org.testng.annotations.Test;

public class stringPractice2 {

	@Test
	public void reStringwithoutStringBuilder(){
		 String orStr1="Reyaansh";
		 char [] arr=orStr1.toCharArray();
		 for(int i=arr.length-1;i>=0 ;i--) {
			 System.out.print(arr[i]);
		 }
	}
}
