package stringClass;

public class TestReverseString {
	public static void main(String[] args) {
		
		String str="Hridansh";
		
		
		String str2=new StringBuilder(str).reverse().toString();
		
		System.out.println(str2);
		
		char[] arr=str.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--) {
			
			System.out.print(arr[i]);
		}
	}

}
