package com.test1;

import static org.testng.Assert.assertEquals;

import java.io.File;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.Story;
import io.restassured.RestAssured;
import io.restassured.response.Response;



public class getrequest {
	
	/*@Test
	public void GetRequest() {
	RestAssured.baseURI="https://reqres.in/api/"	;
	
	given().header("x-api-key", "reqres-free-v1").when()*/
	@Epic("User Management")
	@Feature("Create User API")
	@Story("Valid user creation")
	@Severity(SeverityLevel.CRITICAL)
	public class CreateUserTest {
		
		@BeforeSuite
		public void cleanAllureResults() {
		    File resultsDir = new File("./allure-results");
		    if (resultsDir.exists()) {
		        for (File file : resultsDir.listFiles()) {
		            file.delete();
		        }
		    }
		}

	    @Test
	    public void createUserTest() {
	        String payload = "{ \"name\": \"Vishnu\", \"job\": \"QA\" }";

	        Allure.step("Send POST request to /users" + "Vishnu");
	        Response response = given()
	        			.header("x-api-key", "reqres-free-v1\r\n")
	        			.header("Content-Type", "application/json")
	        			.header("x-id","8e86f965d094b5690fcaac943ffb89c5")
	                                .body(payload)
	                            .when()
	                                .post("https://reqres.in/api/users");

	        Allure.addAttachment("Request Payload", "application/json", payload);
	        Allure.addAttachment("Response Body", "application/json", response.asString());

	        assertEquals(response.getStatusCode(), 201);
	    }
	}
	
	}


