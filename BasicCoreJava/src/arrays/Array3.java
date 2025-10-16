package arrays;

public class Array3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String [] name=new String[3];
		name[0]="Vikas";
		name[1]="Anand";
		name[2]="Abhishek";
		//Anand,2, true
		
		Object[] obj=new Object[3];
		obj[0]="Anand";
		obj[1]=32;
		obj[2]=true;
		
		for(int i=0; i<obj.length;i++) {
			System.out.println(obj[i]);
		}
 
	}

}
