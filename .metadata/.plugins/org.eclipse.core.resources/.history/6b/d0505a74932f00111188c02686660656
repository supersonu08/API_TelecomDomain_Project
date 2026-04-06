package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.payload.CreateUser;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class API_TestsP1 extends BaseTest{
	
	String token1;
	
  @Test(priority =1)
  public void AddNewUser() {
	  
	      CreateUser user = new CreateUser();
	      user.setFirstName("Naveen1");
	      user.setLastName("Pargi1");
	      user.setEmail("testapi"+ System.currentTimeMillis()+ "@gmail.com");
	      user.setPassword("apipass1");
	  	 
       Response res = given()
         .header("Content-Type","application/json")
         .body(user)
         
         .when().post("/users");
       
       token1 = res.jsonPath().getString("token");
         
       Assert.assertEquals(res.statusCode(),201);
       Assert.assertTrue(res.statusLine().contains("Created"));
       
       System.out.println(res.asPrettyString());           	  
  }
  
  @Test(dependsOnMethods = "AddNewUser")
  public void GetUserProfile() {
	  
	      
       Response res = given()
         .header("Content-Type","application/json")
         .header("Authorization","Bearer "+ token1)
                 
         .when().get("/users/me");
        
       Assert.assertEquals(res.statusCode(),200);
       Assert.assertTrue(res.statusLine().contains("OK"));
       
       System.out.println(res.asPrettyString());           	  
  }

  @Test(dependsOnMethods = "GetUserProfile")
  public void UpdateUser() {
	  
	      CreateUser user = new CreateUser();
	      user.setFirstName("Naveen2");
	      user.setLastName("Pargi2");
	      user.setEmail("testapi"+ System.currentTimeMillis()+ "@gmail.com");
	      user.setPassword("apipass2");
	  	 
       Response res = given()
         .header("Content-Type","application/json")
         .header("Authorization","Bearer "+ token1)
         .body(user)
         
         .when().patch("/users/me");
       
       token1 = res.jsonPath().getString("token");
         
       Assert.assertEquals(res.statusCode(),200);
       Assert.assertTrue(res.statusLine().contains("OK"));
       
       System.out.println(res.asPrettyString());       
       }
}
