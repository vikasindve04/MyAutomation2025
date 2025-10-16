package Polymorphism_MyPractice;

public class Test2_MORR2 extends Test1_MORR1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test1_MORR1 tt1 = new Test1_MORR1();
		tt1.methodOrr(40,30);
		
		Test2_MORR2 tt2=new Test2_MORR2();
		tt2.methodOrr(40,30);
	}

	public void methodOrr(int a, int b) {
		System.out.println(a-b);
	}
}
