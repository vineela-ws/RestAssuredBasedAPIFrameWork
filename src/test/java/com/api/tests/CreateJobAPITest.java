package com.api.tests;

import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
import com.api.constant.Role;
import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import static com.api.utils.DateTimeUtil.*;
import com.api.utils.SpecUtil;

import static io.restassured.module.jsv.JsonSchemaValidator.*;

import static io.restassured.RestAssured.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CreateJobAPITest {

	@Test

	public void createJobAPITest() throws IOException {
		Customer customer = new Customer("Vineela", "Amaraneni", "7045663553", "", "vineela@gmail.com", "");
		CustomerAddress customerAddress = new CustomerAddress("E 404","Vasant Galaxy","Ban nagar","Inorbit","Hyderabad","411039","India","Telangana");
		CustomerProduct customerProduct = new CustomerProduct(getTimeWithDaysAgo(10),"99970332084732","99970332084732","99970332084732",getTimeWithDaysAgo(10),1,1);
		Problems problems = new Problems(1,"Battery Issue");
		List<Problems> problemList= new ArrayList<Problems>();
		problemList.add(problems);
		
		CreateJobPayload createJobPayload = new CreateJobPayload(0, 2, 1, 1, customer, customerAddress, customerProduct, problemList);

		given()
		.spec(SpecUtil.requestSpecWithAuth(Role.FD, createJobPayload))
		.when()
		.post("/job/create")
		.then()
		.spec(SpecUtil.responseSpec_OK(DEFAULT_PORT))
		.body(matchesJsonSchemaInClasspath("response-schema/CreateJobAPIResponseSchema.json"))
		.body("message",equalTo("Job created successfully. "))
		.body("data.mst_service_location_id", equalTo(1))
		.body("data.job_number", startsWith("JOB_"));
	}

}
