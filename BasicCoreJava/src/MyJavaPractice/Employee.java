package MyJavaPractice;

public class Employee {
	String EmpName;
	int Emp_ID;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Employee em=new Employee("Vikas", 1001);
		
		Employee em2=new Employee("Suyash", 1002);
		
		
		System.out.println("Name is : " +em.EmpName+" and ID: "+em.Emp_ID);
		System.out.println("Name is : " +em2.EmpName+" and ID: "+em2.Emp_ID);
		
	}
	public Employee(String name, int id) {

		this.EmpName=name;
		this.Emp_ID=id;
	}

}
