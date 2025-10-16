package inheritance_MyPractice;

public class User2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Mobile mb = new Mobile();
		Telephone tp = new Telephone();
		Smartphone smp = new Smartphone();

		mb.calling();
		tp.calling();
		mb.texting();
		smp.videoCalling();
	}

}
