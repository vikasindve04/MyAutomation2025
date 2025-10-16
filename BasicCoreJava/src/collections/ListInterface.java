package collections;

import java.util.ArrayList;
import java.util.List;

public class ListInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*List<String> list=new ArrayList<>();
		list.add("Vikas");
		list.add("Hridhansh");
		list.add("Reyaansh");
		list.add("Priti");
		
		for(String s:list) {
			System.out.println(s);
		}*/
		List list1=new ArrayList<>();
		list1.add(10);
		list1.add("Anand");
		list1.add(true);
		for(Object obj:list1) {
			System.out.println(obj);
		}
		
	}

}
