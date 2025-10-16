package day3;

import org.testng.annotations.Test;

import io.restassured.http.Cookie;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.Map;
public class CookiesDemo {

	@Test(priority=1)
	public void testCookiesCapture() {
		
		given()
		
		.when()
		   .get("https://www.google.com/")
		.then()
		.cookie("AEC", "AaJma5tqRnrYAm9fF3s-pUkVjCjG2a_Mp0sifrLSkjv19XinDYXLLxhsxw")
		  .log().all();
	}
	@Test(priority=2)
	public void getCookiesInfo() {
		
	Response res=given()
		
		.when()
		   .get("https://www.google.com/");
		// get single cookie 
	
	  String cookie_value=  res.getCookie("AEC");
	  System.out.println("The Value of Cookie is==>"+cookie_value);
	  
	  //get all cookies info
	  
	  Map<String, String> cookies_values=res.getCookies();
	  
	  for(String k:cookies_values.keySet()) {
		  String Cookie_Value=res.getCookie(k);
		  System.out.println(k+ "     "+cookie_value);
	  }
	  
	}
	
}
