package com.api.tests;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import java.io.IOException;
import org.testng.annotations.Test;
import static com.api.utils.SpecUtil.*;
import static com.api.constant.Role.*;

public class UserDetailsAPITest {
	
	@Test(description= "Verifying If the UserDetails api response shown correctly",groups = {"api","regression","smoke"})
	
	public void userDetailsAPITest() throws IOException {
		
		given()
	    .spec(requestSpecWithAuth(FD))
		.when()
		.get("userdetails")
		.then()
		.spec(responseSpec_OK(DEFAULT_PORT))
		.body("message", equalTo("Success"))
		.body("data.id", equalTo(4))
		.and()
		.body(matchesJsonSchemaInClasspath("response-schema/userDetailsResponseSchema.json"));		
	}

}
