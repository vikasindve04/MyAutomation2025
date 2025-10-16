package interface_MyPractice;

public class multipleInheritanceUsingInterface implements interfaceA, interfaceB {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    multipleInheritanceUsingInterface mh= new multipleInheritanceUsingInterface();
    mh.showA();
    mh.showB();
	}

	public void showA() {
         System.out.println("Show A method");
	}

	public void showB() {
		System.out.println("Show B method");
	}
}
