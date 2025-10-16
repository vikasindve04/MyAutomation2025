package stringClass;

public class String2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="Vikas";
		
		String revStr=new StringBuilder(str).reverse().toString();
		System.out.println(revStr);
		String str2="Reyaansh";
		  char [] arr= str2.toCharArray();
		  
		  /*for (char c:arr) {
			  System.out.print(c);
		  }*/
		  for(int i=arr.length-1;i>=0;i--) {
			  System.out.print(arr[i]);  
		  }
		  for(int i=0;i<=arr.length-1;i++) {
			  System.out.print(arr[i]);  
		  }
	}
     
}
