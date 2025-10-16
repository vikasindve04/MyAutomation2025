package stringClass;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str="Automation";
		String reversed=new StringBuilder(str).reverse().toString();
		
		System.out.println(reversed);
		
		char[] arr=str.toCharArray();
		
		System.out.println(arr.length);
		/*for(char c:arr) {
			System.out.print(c);
		}*/
		for(int i=arr.length-1;i>=0;i--) {
			System.out.print(arr[i]);
		}
		
		System.out.println("PPPPPPPPPPPPPPPPPPPPPP");
		String newString="Vikas";
		char[] chr=newString.toCharArray();
		
		for(int i=chr.length-1;i>=0;i--) {
			System.out.print(chr[i]);
		}
		
	}

}
