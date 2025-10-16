package collection_MyPractice;

import java.util.ArrayList;
import java.util.List;

public class CollectionClass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list=new ArrayList<>();
		list.add("Hridansh");
		list.add("Reyaansh");
		list.add("Harshu");
		list.add("Sargam");
		
		for(String str:list) {
			System.out.println(str);
		}
		
		//System.out.println(list);
	}

}
