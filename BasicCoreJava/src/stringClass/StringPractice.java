package stringClass;

public class StringPractice {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
// WAP to reverse String without using reverse();
		
		String str="Reyaansh";
		char[] arr=str.toCharArray();
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]);
		}
		System.out.println("*******************************************");
		String str1="Hridansh";
		String newStr= new StringBuilder(str1).reverse().toString();
		System.out.println(newStr);
	}
	// WAP to reverse String  using reverse();
	

	
}
