package seleniumBasicFeature_MyPrc;

public class A {

	public static void main(String[] args) {

		A a = new A();
		a.test1();

	}

	public void test1() {
		String[] arr = { "vikas", "Monu" };
		System.out.println(arr[2]);
		
		try {
			System.out.println(arr[2]);
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
