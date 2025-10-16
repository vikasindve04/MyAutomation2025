package CoreJava_InterviewPractice;



public class PrintEvenNumber {

	public static void main(String[] args) {
		PrintEvenNumber pe=new PrintEvenNumber();
		pe.PrintEvenNumberTill100(0);
	}
	public void PrintEvenNumberTill100(int num) {
		
		if(num>100) {
			return;
		}
		else {
			System.out.println(num);
			PrintEvenNumberTill100(num+2);
		}
	}
}
