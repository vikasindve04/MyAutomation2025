package day3;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
public class HeadersDemo {

	@Test(priority=1)
	public void testHeader() {
		//here we are validating header values
		given()
		
		.when()
		   .get("https://www.google.com/")
		.then()
		//here we are validating header values
		.header("Content-Type", "text/html; charset=ISO-8859-1")
		.and()// this is optional 
		.header("Server", "gws")
		.and()// this is optional 
		.header("Content-Encoding", "gzip")
		  .log().headers();
	}
	// here how to capture information from header
	@Test(priority=2)
	public void getHeader() {
		
	Response res=given()
		
		.when()
		   .get("https://www.google.com/");
	//here we are just getting the header values
	
	//get single header value
	       String headerValue=res.getHeader("Content-Type");
	       System.out.println(headerValue);
	       
	      // get all header information
	       Headers allHeadersValue=res.getHeaders();
		//System.out.println(allHeadersValue);
	       for(Header hd:allHeadersValue) {
	    	   System.out.println(hd.getName()+""+hd.getValue());
	       }
	}
}
