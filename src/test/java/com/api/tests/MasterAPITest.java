package com.api.tests;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import java.io.IOException;
import static com.api.constant.Role.*;
import org.testng.annotations.Test;

import static com.api.utils.SpecUtil.*;

public class MasterAPITest {
	
	@Test(description= "Verifying If master api is giving correct response",groups = {"api","regression","smoke"})
	
	public void masterAPITest() throws IOException {
		
		given()
	    .spec(requestSpecWithAuth(FD))
		.when()
		.post("master")  //default content-type application/url-formencoded
		.then()
		.spec(responseSpec_OK(DEFAULT_PORT))
		.body("message", equalTo("Success"))
		.body("data",notNullValue())
		.body("data",hasKey("mst_oem"))
		.body("data",hasKey("mst_model"))
		.body("$",hasKey("message"))
		.body("$",hasKey("data"))
		.body("data.mst_oem.size()",equalTo(2))
		.body("data.mst_model.size()",greaterThan(0))
		.body("data.mst_oem.id",everyItem(notNullValue()))
		.body("data.mst_oem.name",everyItem(notNullValue()))
		.body(matchesJsonSchemaInClasspath("response-schema/MasterAPIResponseSchema.json"));
	}
	
	@Test(description= "Verifying If master api is giving correct status code for Invalid Token",groups = {"api","nagative","regression","smoke"})
	
	public void masterAPITest_MissingAuthToken() throws IOException {
		given()
		.spec(requestSpec())
		.when()
		.post("master")
		.then()
		.spec(responseSpec_TEXT(401));
	}

}
