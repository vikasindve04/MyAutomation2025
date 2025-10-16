package collection_MyPractice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class SetInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// We use set interface for Unique values.. Set does not allow duplicate 
		//here we can not use primitive type data.. 
		//we have to use Class for that e.g we can not use int bu to can user Integer
		Set<Integer> ids=new HashSet<>();
		ids.add(1);
		ids.add(2);
		ids.add(2);
		ids.add(4);
		//Collections.reverse(ids);
		/*for(int i:ids) {
			System.out.println(i);
		}*/
		Set<String> data=new HashSet<>();// return randaom data
		data.add("Aikas");
		data.add("Bridansh");
		data.add("Ceyaansh");
		data.add("Dikas");
		//Collections.sort(data);
		for(String s:data) {
			System.out.println(s);
		}
		//Convert Set to a List and Sort It
		//List<String> sortedList = new ArrayList<>(data);
       // Collections.sort(sortedList);
       // System.out.println(sortedList); 
		
        System.out.println("***********************LinkedHashSet***********************");
        data=new LinkedHashSet<>();// return data in insertion order 
        data.add("Vikas");
		data.add("Hridansh");
		data.add("Reyaansh");
		data.add("Vikas");
		for(String s:data) {
			System.out.println(s);
		}
		 System.out.println("*********************TreeSet*************************");
	        data=new TreeSet<>(); //Dafault Sorted ascending orderr.
	        data.add("Aikas");
			data.add("Bridansh");
			data.add("Ceyaansh");
			data.add("Dikas");
			for(String s:data) {
				System.out.println(s);
			}
	}

}
