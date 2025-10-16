package day4;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class ParsingJSONResponseData {
	@Test
	public void testJSONResponse() {
		
		//Approch 1
		/*given()
			  .header("x-api-key", "reqres-free-v1")
			  .contentType("application/json")
		.when()
				.get("https://reqres.in/api/users?page=2")
		.then()
				.statusCode(200)
				.header("content-type", "application/json; charset=utf-8");*/
		//Approach 2
	Response res=
			given()// here res is the variable which will hold  the entire response return by the get method
		.header("x-api-key", "reqres-free-v1")
		  .contentType("application/json")
		.when()
		.get("https://reqres.in/api/users?page=2");// here we can use TestNg Assertion here instead of then()
		assertEquals(res.getStatusCode(), 200);
		assertEquals(res.contentType(), "application/json; charset=utf-8");
		assertEquals(res.header("Transfer-Encoding"), "chunked");
	}

}
