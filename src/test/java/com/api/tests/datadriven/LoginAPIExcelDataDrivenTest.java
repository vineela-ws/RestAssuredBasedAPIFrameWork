package com.api.tests.datadriven;

import static io.restassured.RestAssured.*;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.*;
import java.io.IOException;
import org.hamcrest.Matchers;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.request.model.UserCredentials;
import com.dataproviders.api.bean.UserBean;

import static com.api.utils.SpecUtil.*;

public class LoginAPIExcelDataDrivenTest {
		
@Test(description= "Verifying If login api is working for FD user",
      groups = {"api","regression","datadriven"},
      dataProviderClass = com.dataproviders.DataProviderUtils.class,
      dataProvider = "loginAPIExcelDataProvider"
	 )

public void loginAPITest(UserCredentials userCredentials) throws IOException{	    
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
