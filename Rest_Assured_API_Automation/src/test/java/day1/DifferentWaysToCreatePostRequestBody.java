package day1;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import groovy.util.logging.Log;
import io.restassured.internal.support.FileReader;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import java.io.File;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
/*
 * Post Request Body Using Hashmap
 * Post Request body using creation using org.json
 *  Using POJO class
 * Using External Jar files 
 *  * */
import java.util.Properties;

public class DifferentWaysToCreatePostRequestBody {

	//@Test
	public void testPostUsingHashmap() {

		HashMap data = new HashMap();
		data.put("name", "Vikas");
		data.put("job", "Leader");

		String courseArr[] = { "C", "C++" };
		data.put("Course", courseArr);
		given()
		.contentType("application/json")
		.header("x-api-key", "reqres-free-v1")
		.body(data)
				.relaxedHTTPSValidation()
		.when()
		   .post("https://reqres.in/api/users")
		.then().statusCode(201)
				.body("name", equalTo("Vikas"))
				.body("job", equalTo("Leader"))
				.body("Course[0]", equalTo("C"))
				.body("Course[1]", equalTo("C++"))
				.header("Content-Type", "application/json; charset=utf-8")
				.log().all();

	}
	//creation using org.json
	//@Test
	public void testPostUsingJsonLibrary() {

		JSONObject jsonObj=new JSONObject();
		jsonObj.put("name", "Ram");
		jsonObj.put("job", "Teacher");
		String courseArr[] = {"Python", "Java" };
		jsonObj.put("Course", courseArr);
		
	given()
		.contentType("application/json")
		.header("x-api-key", "reqres-free-v1")
		.body(jsonObj.toString())
				.relaxedHTTPSValidation()
	.when()
		      .post("https://reqres.in/api/users")
	.then()
		
		        .statusCode(201)
				.body("name", equalTo("Ram"))
				.body("job", equalTo("Teacher"))
				.body("Course[0]", equalTo("Python"))
				.body("Course[1]", equalTo("Java"))
				.header("Content-Type", "application/json; charset=utf-8")
				.log().all();

	}
	//creation using POJO Class
		@Test
		public void testPostUsingPOJO() {

			Pojo_PostRequest data=new Pojo_PostRequest();
			
			data.setName("Shyam");
			data.setRole("God");
			String courseArr[] = {"Python", "Java" };
			data.setCourse(courseArr);
		given()
			.contentType("application/json")
			.header("x-api-key", "reqres-free-v1")
			.body(data)
					.relaxedHTTPSValidation()
		.when()
			      .post("https://reqres.in/api/users")
		.then()
			
			        .statusCode(201)
					.body("name", equalTo("Shyam"))
					.body("role", equalTo("God"))
					.body("course[0]", equalTo("Python"))
					.body("course[1]", equalTo("Java"))
					.header("Content-Type", "application/json; charset=utf-8")
					.log().all();
		}
		//creation POST request using External JSON File Class
				@Test
				public void testPostUsingExternalJSONFile() {

					
					
				given()
					.contentType("application/json")
					.header("x-api-key", "reqres-free-v1")
					//.body(data)
							.relaxedHTTPSValidation()
				.when()
					      .post("https://reqres.in/api/users")
				.then()
					
					        .statusCode(201)
							.body("name", equalTo("Shyam"))
							.body("role", equalTo("God"))
							.body("course[0]", equalTo("Python"))
							.body("course[1]", equalTo("Java"))
							.header("Content-Type", "application/json; charset=utf-8")
							.log().all();
				}
}
