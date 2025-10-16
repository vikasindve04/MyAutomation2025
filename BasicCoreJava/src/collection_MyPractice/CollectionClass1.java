package collection_MyPractice;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class CollectionClass1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String [][] data=new String[3][3];
		
		//Collection is a framework that provide an architure which allows user to manipulate  
		// group of data/objects. we use collection where data gows or shrink.
		
		
		                  //Collection
		   //List (interface)						// Set (INtetface)
	
	//Array list  linked list	vector			//Hashset  linkedHashset    //Tree set
		
		
		//we can not create object of list and set because they are Interface
		 // but we can take reference;
		// Collections are present in java.util
		
		//Array list use dynamic array to store the data. 
		     // it is better in accessing data and sorting the data.
		
		//Linked list use doubly linked list.
		      //its better in manipulate
		
		List<String> list=new ArrayList<>();
		//List<String> list=new LinkedList<>();  here we can also use linkedList as both are class and both derived
		//List<String> list1=new Vector<>(); here we can also use Vector 
		list.add("vikas");
		list.add("Hridansh");
		list.add("Reyaansh");
		list.add("Harshu");
		System.out.println(list);
System.out.println("*********************************************");
		//list.add(0, "vvv");
		//Collections.sort(list); 
		for(String s:list) {
		
		 System.out.println(s);
		 
		 
	}int a=5;
	 int b=10;
	  a=a+b;//15
	  b=a-b;//15-10=5
	  a=a-b;//15-5=10
	 System.out.println("The New Valueof a is :" + a+" andvalue of b is : "+ b);
	}

}
