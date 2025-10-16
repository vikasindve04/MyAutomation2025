package oops.encapsulation;

public class UserDetails {

	private int age;
	public void sum(int a, int b) {
		
		System.out.println(a+b);
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		if(age>0)
		this.age = age;
	}
	
}
