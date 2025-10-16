package day1;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONObject;
import org.testng.annotations.Test;
public class DifferentWaysToCreatePostData {
	// Using JSON 
	//Using Hashmap
	//Using org.json
	//Using POJO Class
	//Using External File
	

	@Test
	public void usingJSONData() {
		
		
		JSONObject data= new JSONObject();
		data.put("name", "Rahul");
		data.put("role", "manager");
		String courseArr[]= {"Maths","English"} ;
		data.put("course", courseArr);
		
		given()
			.contentType("application/json")
			.header("x-api-key", "reqres-free-v1")
			.body(data.toString())
		.when()
			.post("https://reqres.in/api/users")
		.then()
		.statusCode(201).assertThat()
			.body("name", equalTo("Rahul"))
			.body("role", equalTo("manager"))
			.body("course[0]",equalTo("Maths"))
			.body("course[1]",equalTo("English"))
			.log().all();
		
	}
	
}
