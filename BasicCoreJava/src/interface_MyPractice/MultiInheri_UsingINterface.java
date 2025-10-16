package interface_MyPractice;

public class MultiInheri_UsingINterface implements interfaceC ,interfaceD{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MultiInheri_UsingINterface mu=new MultiInheri_UsingINterface();
		mu.showD();
		mu.showC();
	}

	@Override
	public void showC() {
		// TODO Auto-generated method stub
		System.out.println("Show C");
	}

	@Override
	public void showD() {
		// TODO Auto-generated method stub
		System.out.println("Show D");
	}

}
