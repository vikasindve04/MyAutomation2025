package oops.adstraction;

public class BankUser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RBI bank = new ICICI();
		BankUser bank1=new BankUser();
		
		bank1.bankFeature(bank);
	}
	public void sum(int a) {
		
	}
	public void bankFeature(RBI bank) {
		
		bank.creditCard();
		bank.currentAccount();
		bank.saving();
		bank.debitCard();
		
		
	}

}
