package day1;

import org.testng.annotations.Test;
import org.testng.internal.thread.ThreadExecutionException;

/*import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static io.restassured.RestAssured.then;*/
import static io.restassured.RestAssured.*; 
/*
given()
       content type, set cookies, add authentication, add parameter,set headers info etc..
when()
        get, post, put, delete       
then()
       validate status code, extract response, extract headers cookies and response body.
*/
public class HTTPRequests {

	@Test
	public void getUser() {
		 
		given()
        .baseUri("https://jsonplaceholder.typicode.com") // Sample test API
    .when()
        .get("/users/1")
    .then()
        .statusCode(200);
}
}
