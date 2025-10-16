package day4;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

public class MapExampleMyPRC {

	@Test
	public void test1() {
		
		HashMap<String, String> data=new HashMap<String, String>();
		data.put("name", "Vikas");
		
		data.put("Role", "Manager");
		System.out.println(data);
		
	}
}
