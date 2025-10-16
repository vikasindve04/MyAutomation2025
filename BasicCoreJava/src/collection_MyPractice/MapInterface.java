package collection_MyPractice;

import java.util.HashMap;
import java.util.Map;

public class MapInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
					//MAP
		//Hashmap				//Hashtable
	//Newly added Class 	//Legacy/Synchronized
	//Allows Null key		//Doesn't allows null key.
		
		Map<Integer,String> map=new HashMap<>();
		map.put(1, "Vikas");
		map.put(2, "Hridansh");
		map.put(3, "Reyaansh");
		map.put(4, "Harshu");
		 System.out.println(map.get(2));
	}

}
