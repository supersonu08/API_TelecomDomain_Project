package com.base;

import io.restassured.RestAssured;

public class BaseTest {
	
	public static String baseURL ="https://thinking-tester-contact-list.herokuapp.com";
	
	static {
		
		RestAssured.baseURI =baseURL;
	}
    
}
