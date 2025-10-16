package day3;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class PathAndQueryParameter {
	
	//https://reqres.in/api/users?pages=2&id=5
	                     //path
	@Test
	public void testQueryAndPathParameter() {
		
		given()
			.pathParam("myPath", "users") // path parameter
			.queryParam("page", 2)//query pameter
			.queryParam("id", 5)// query parameter
			.header("x-api-key", "reqres-free-v1")
		.when()
			.get("https://reqres.in/api/{myPath}") // here parameter will automatically pick
		.then()
			.statusCode(200)
			.header("Transfer-Encoding", "chunkedx")
			.header("Server", "cloudflarex")
			.log().all();
	}

}
