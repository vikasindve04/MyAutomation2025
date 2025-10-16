package day4;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;


public class TestApiResponse {
	@Test
	public void checkAPIrespsonseBody() {
		given()
			.contentType("application/json")
			.header("x-api-key", "reqres-free-v1")
		.when()
			.get("https://reqres.in/api/users/3")
		.then()
		.statusCode(200)
		.assertThat()
		.body("data.email", equalTo("emma.wong@reqres.in"))
		.body("data.first_name", equalTo("Emma"))
		.body("data.last_name", equalTo("Wong"))
			
		//.body("data[5].last_name", equalTo("Ramos"))
		.header("Content-Type", "application/json; charset=utf-8")
		.body("_meta.message", equalTo("This API is powered by ReqRes. Deploy your own backend in 30 seconds!"))
		
		.log().all();
	}
	
}
