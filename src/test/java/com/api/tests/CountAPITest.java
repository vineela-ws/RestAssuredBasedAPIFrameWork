package com.api.tests;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import static com.api.constant.Role.*;
import static io.restassured.module.jsv.JsonSchemaValidator.*;
import static io.restassured.RestAssured.*;
import java.io.IOException;
import static com.api.utils.SpecUtil.*;


public class CountAPITest {
	
	@Test(description= "Verifying If count api is giving correct response",groups = {"api","regression","smoke"})
	
	public void verifyCountAPIResponse() throws IOException {
		given()
	    .spec(requestSpecWithAuth(FD))
		.when()
		.get("/dashboard/count")
		.then()
		.spec(responseSpec_OK(DEFAULT_PORT))
		.body("message",equalTo("Success"))
		.body("data",notNullValue())
		.body("data.size()", equalTo(3))
		.body("data.count", everyItem(greaterThanOrEqualTo(0)))
		.body("data.label", everyItem(not(blankOrNullString())))
		.body("data.key", containsInAnyOrder("pending_for_delivery","created_today","pending_fst_assignment"))
		.body(matchesJsonSchemaInClasspath("response-schema/CountAPIResponseSchema-FD.json"));
	}
	
	@Test(description= "Verifying If count api is giving correct status code for Invalid Token",groups = {"api","nagative","regression","smoke"})
	
	public void countAPITest_MissingAuthToken() throws IOException {
		given()
		.spec(requestSpec())
		.when()
		.get("/dashboard/count")
		.then()
		.spec(responseSpec_TEXT(401));
	}

}
