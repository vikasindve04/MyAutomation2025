package day1;

/*given() 
  here we provide pre requisites  (Content type, Set Cookies,add auth, add param, set header info etc)

when()
here we write code for get, post, put, delete.

then()
validate status code ,extract response ,extract header cookies & response body
*/

import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import  static org.hamcrest.Matchers.*;

import java.util.HashMap;
/*import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
*/
public class HTTPRequest {
	int id;
	@Test(priority=1)
	public void getUser() {
		given()
		.relaxedHTTPSValidation()
		.when()
		.get("https://reqres.in/api/users?page=2")
		.then()
		.statusCode(200)
		.body("page", equalTo(2))
		.log().all();
		
	}
	@Test(priority=2)
	public void createUser() {
		HashMap data=new HashMap();
		data.put("name", "Rahul RRX");
		data.put("job", "Leader2X");
		//System.out.println(hm);
		
		id=given()
		  .contentType("application/json")
		  .header("x-api-key", "reqres-free-v1")
		  .body(data)
		  .relaxedHTTPSValidation()
		.when()
		  .post("https://reqres.in/api/users")
		  .jsonPath().getInt("id");
		/*.then()
		   .statusCode(201)
		   
		   .log().all();*/
		System.out.println(id);
	}
	@Test(priority=3, dependsOnMethods= {"createUser"})
	public void UpdateUser() {
		HashMap data=new HashMap();
		data.put("name", "Mahesh Rao");
		data.put("job", "TL1");
		//System.out.println(hm);
		given()
		  .contentType("application/json")
		  .header("x-api-key", "reqres-free-v1")
		  .body(data)
		  .relaxedHTTPSValidation()
		.when()
		  .put("https://reqres.in/api/users/"+id)
		  .then()
		  .statusCode(200)
		  .log().all();
		 
		  
	}
	@Test(priority=4)
	public void deleteRequest() {
		given()
		.contentType("application/json")
		  .header("x-api-key", "reqres-free-v1")
		  .relaxedHTTPSValidation()
		.when()
		.when()
		  .delete("https://reqres.in/api/users"+id)
		.then()
		.statusCode(204)
		 .log().all();
	}

}
