package additionalAnnotation;

public class TestString {
	 String orStr="Hridansh";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		TestString obj=new TestString();
		
		String str=new StringBuilder(obj.orStr).reverse().toString();
		System.out.println(str);
		obj.test();

	}
	public  void test() {
		 char [] arr=orStr.toCharArray();
		 
		 for(int i=arr.length-1; i>=0 ;i--) {
			 System.out.print(arr[i]);
		 }
		
	}

}
