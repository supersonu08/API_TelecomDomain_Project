package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.base.BaseTest;
import com.payload.ContactUser;
import com.payload.LoginUser;
import static io.restassured.RestAssured.*;

import java.util.HashMap;

import io.restassured.response.Response;

public class API_TestsP2 extends BaseTest {
	
	String token2;
	String id;
  @Test(priority = 1)
  public void  LogInUser() {
	  
	  LoginUser login = new LoginUser();
	  login.setEmail("navpargi123@gmail.com");
	  login.setPassword("apitestingproject");
	  
	  Response res = given()
			         .header("Content-Type","application/json")
			         .body(login)
			         .when().post("/users/login");
	  token2 = res.jsonPath().getString("token");
	 
	  
	 Assert.assertEquals(res.getStatusCode(),200);
	 Assert.assertTrue(res.getStatusLine().contains("OK"));
	  
	  System.out.println(res.asPrettyString());			  	  
  }
  
@Test(priority = 2)
public void AddContact() {
	
	ContactUser contact = new ContactUser();
	contact.setFirstName("John");
	contact.setLastName("Doe");
	contact.setBirthdate("1970-01-01");
	contact.setEmail("Doe@gmail.com");
	contact.setPhone("8005555555");
	contact.setStreet1("1 Main St.");
	contact.setStreet2("Apartment A");
	contact.setCity("Downtown");
	contact.setStateProvince("KS");
	contact.setPostalCode(12345);
	contact.setCountry( "USA");
			
	Response res = given()
	              .header("Content-Type","application/json")
	              .header("Authorization","Bearer "+ token2)
	              .body(contact)
	              
	              .when().post("/contacts");
	 id = res.jsonPath().getString("_id");
	Assert.assertEquals(res.getStatusCode(),201);
	Assert.assertTrue(res.getStatusLine().contains("Created"));
	System.out.println(res.asPrettyString());		
}

@Test(priority = 3)
public void GetContactList() {
	  
	      
     Response res = given()
       .header("Content-Type","application/json")
       .header("Authorization","Bearer "+ token2)
               
       .when().get("/contacts/");
      
     Assert.assertEquals(res.statusCode(),200);
     Assert.assertTrue(res.statusLine().contains("OK"));
     
     System.out.println(res.asPrettyString());           	  
}
@Test(priority = 4)
public void GetContact() {
	  
	      
     Response res = given()
       .header("Content-Type","application/json")
       .header("Authorization","Bearer "+ token2)
               
       .when().get("/contacts/"+id);
      
     Assert.assertEquals(res.statusCode(),200);
     Assert.assertTrue(res.statusLine().contains("OK"));
     
     System.out.println(res.asPrettyString());           	  
}

@Test(priority = 5)
public void UpdateContact1() {
	
	ContactUser contact = new ContactUser();
	contact.setFirstName("Jason");
	contact.setLastName("Doe");
	contact.setBirthdate("2000-08-08");
	contact.setEmail("Naveen123@gmail.com");
	contact.setPhone("73280599991");
	contact.setStreet1("1 Main St.");
	contact.setStreet2("Apartment A");
	contact.setCity("UDAIPUR");
	contact.setStateProvince("KS");
	contact.setPostalCode(12345);
	contact.setCountry( "INDIA");
			
	Response res = given()
	              .header("Content-Type","application/json")
	              .header("Authorization","Bearer "+ token2)
	              .body(contact)
	              
	              .when().put("/contacts/"+id);
	
	String email = res.jsonPath().getString("email");
	Assert.assertEquals(email,"naveen123@gmail.com");
	Assert.assertEquals(res.getStatusCode(),200);
	Assert.assertTrue(res.getStatusLine().contains("OK"));
	System.out.println(res.asPrettyString());		
}

@Test(priority = 6)
public void UpdateContact2() {
	
	   HashMap<String,String> contact = new HashMap<>();
	   contact.put("firstName", "NaveenOG");
	   
	
			
	Response res = given()
	              .header("Content-Type","application/json")
	              .header("Authorization","Bearer "+ token2)
	              .body(contact)
	              
	              .when().patch("/contacts/"+id);
	
	String name = res.jsonPath().getString("firstName");
	Assert.assertEquals(name,"NaveenOG");
	Assert.assertEquals(res.getStatusCode(),200);
	Assert.assertTrue(res.getStatusLine().contains("OK"));
	
	
	System.out.println(res.asPrettyString());		
}

@Test(priority = 7)
public void LogoutUser() {
			
	Response res = given()
	              .header("Content-Type","application/json")
	              .header("Authorization","Bearer "+ token2)
	              	              
	              .when().post("/users/logout");
	
	Assert.assertEquals(res.getStatusCode(),200);
	Assert.assertTrue(res.getStatusLine().contains("OK"));
	
	
	System.out.println(res.asPrettyString());		
}

}
