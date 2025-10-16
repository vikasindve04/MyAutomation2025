package functions;

public class FunctionParameters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sum(10, 20);
		sum(30, 40);
		sum(50, 60);
		sum(10,20,30);
		sum(10,"Str");

	}

	public static void sum(int a, int b) {
		System.out.println(a + b);
	}
	public static void sum(int a, int b, int c) {
		System.out.println(a + b +c );
	}
	public static void sum(int a, String c) {
		System.out.println(a+ " "+c);
	}
}
