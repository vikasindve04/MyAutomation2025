package MyJavaPractice;

public class Animal {

	String color;
	int age;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Animal buzzo = new Animal();
		buzzo.eat();
		buzzo.run();
		 // initializing by reference variable--
		
		buzzo.age=10;
		buzzo.color="Black";
		System.out.println(buzzo.age);
		System.out.println(buzzo.color);
		
		buzzo.initObject("White", 8);
		 buzzo.display();
		int a = 5;
		int b= 10 ;
		a=a+b;//15
		b=a-b; //5
		a=a-b;//10
		System.out.println("After Swapping a=" +a+ "and b = " +b);
	}
	// By using method we can also initialize object.
	void initObject(String clr, int ag) {
		color=clr;
		age=ag;
		}
	void display() {
		System.out.println(color +""+ age);
	}

	public void eat() {
		System.out.println("i am eating ");
	}

	public void run() {
		System.out.println("I am running");
	}	
}