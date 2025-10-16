package com.sampleApplication.test;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_Post_Method {
	@Test
	public void test2() {
		RestAssured.baseURI = "http://dummy.restapiexample.com/api/v1/create";
		RequestSpecification request = RestAssured.given();
		Object body = "{\"name\":\"Anand Dolas\",\"salary\":\"43400\",\"age\":\"37\"}";
		Response response = request.request(Method.POST);
		System.out.println(response.getStatusCode());
		System.out.println(response.asString());

	}

}
