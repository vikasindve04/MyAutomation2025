package stringClass;

public class String3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="NagpurX";
		
		String revStr= new StringBuffer(str).reverse().toString();
		System.out.println(revStr);
		
		char [] arr=str.toCharArray();
		
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]);
		}
	}
	
	

}
