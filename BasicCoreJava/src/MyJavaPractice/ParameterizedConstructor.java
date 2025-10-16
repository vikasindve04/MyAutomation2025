package MyJavaPractice;

public class ParameterizedConstructor {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		new ParameterizedConstructor("Vikas", 20);
	}

	public ParameterizedConstructor(String name, int age) {
		
		System.out.println("Your name is: "+ name + " and age is :" + age);
	}
}
