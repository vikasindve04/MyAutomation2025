package Polymorphism_MyPractice;

public class MethodOverriding2 extends MethodOverriding1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverriding2 mt2 = new MethodOverriding2();

		mt2.calculate(10, 20);
		
		MethodOverriding1 mt1 = new MethodOverriding1();
		mt1.calculate(30, 20);
	}
	public void calculate(int a,int b) {
		System.out.println(a-b);
	}

}
