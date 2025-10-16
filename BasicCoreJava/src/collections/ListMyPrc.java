package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class ListMyPrc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> list = new LinkedList<>();
		list.add("Vikas");
		list.add("Suyash");
		list.add("Golu");
		list.add("Motu");
		list.add("patlu");
		Collections.sort(list);
		for (String str : list) {
			System.out.println(str);
		}
		System.out.println("****************************************");

		String[][] data = new String[3][2];

		data[0][0] = "Vikas";
		data[0][1] = "Prakash";
		data[1][0] = "Bharat";
		data[1][1] = "Rohan";
		data[2][0] = "Tota";
		data[2][1] = "Sattu";

		for (int r = 0; r < data.length; r++) {

			for (int c = 0; c < data[r].length; c++) {

				System.out.println(data[r][c]);
			}
			System.out.println();
		}
		String str = "Vikas";
		char[] revStr = str.toCharArray();

		for (int i = revStr.length - 1; i>= 0; i--) {
			System.out.print(revStr[i]);
		}
	}

}
