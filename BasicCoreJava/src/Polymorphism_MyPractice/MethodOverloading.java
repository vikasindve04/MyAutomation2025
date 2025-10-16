package Polymorphism_MyPractice;

public class MethodOverloading {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodOverloading mo=new MethodOverloading();
		mo.show(4);
		mo.main(8);
		mo.show("Vikas");
	}
	public void show(int a) {
		System.out.println(a);
	}
	public void  show() {
		System.out.println(2);
	}
	public void  show(String str) {
		System.out.println(str);
	}
	public static void main(int b) {
		System.out.println(b);

		
	}
}
