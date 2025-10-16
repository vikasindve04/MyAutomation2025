package com.sampleApplication.test;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Method;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class TC_Get_Method {
	@Test
	
	public void test1() {
		RestAssured.baseURI="http://dummy.restapiexample.com/api/v1/employees";
		RequestSpecification request=RestAssured.given();
		Response response=request.request(Method.GET);
		System.out.println(response.getStatusCode());
		System.out.println(response.asString());
		
		
	}

}
