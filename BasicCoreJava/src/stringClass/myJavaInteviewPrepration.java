package stringClass;

public class myJavaInteviewPrepration {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Program for Reverse String...
		String name="Reyaansh";
		
		String outputString="";
		
		for(int i=name.length()-1;i>=0;i--) {
			
			outputString=outputString+name.charAt(i);
		}
		System.out.println(outputString);
		
		
		// Program to swap given String...
		
		String s1="Ram";
		String s2="Sita";
		
		s1=s1+s2;
		
		s2=s1.substring(0,s1.length()-s2.length());
		s1=s1.substring(s2.length());	
		
		System.out.println("S1=" + s1);
		System.out.println("S2="+ s2);
		
	
	// Program to Print Fibonaci series...
	   int [] num=new int[] {0,1,2,3,4,5,6,7,8,9};
	   
	   num[0]=0;
	   num[1]=1;
	   
	   for(int i=2;i<=num.length-1;i++) {
		   
		  num[i]=num[i-1]-num[i-2];
	   }
	   //---------------
	   
	}
}
