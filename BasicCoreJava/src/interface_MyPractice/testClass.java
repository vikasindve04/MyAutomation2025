package interface_MyPractice;

public class testClass implements myFirstInterface {

	@Override
	public void show() {
		System.out.println("Implements");
		
	}
	public static void main(String[] args) {
		testClass t=new testClass();
		t.show();
	}

}
