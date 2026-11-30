package com.api.tests;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import java.io.IOException;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.UserCredentials;
import static com.api.utils.SpecUtil.*;

public class LoginAPITest {
	
	private UserCredentials userCredentials;
	
@BeforeMethod(description = "Create the Payload for the Login API")
public void setup() {
	userCredentials = new UserCredentials("iamfd","password");
}
	
@Test(description= "Verifying If login api is working for FD user",groups = {"api","regression","smoke"})

public void loginAPITest() throws IOException{	    
	given()
	.spec(requestSpec(userCredentials))
	.when()
	.post("login")
	.then().spec(responseSpec_OK(DEFAULT_PORT))
	.body("message", equalTo("Success"))
	.body("message", Matchers.equalTo("Success")).body("data.token", notNullValue())
	.body(matchesJsonSchemaInClasspath("response-schema/loginAPIResponseSchema.json"));
  }

}
