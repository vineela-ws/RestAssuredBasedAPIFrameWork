package com.database.dao;

import java.sql.SQLException;

import org.testng.Assert;

import com.api.request.model.Customer;
import com.database.model.CustomerDBModel;

public class DemoDaoRunner {

	public static void main(String[] args) throws SQLException {
		CustomerDBModel customerDBdata = CustomerDao.getCustomerInfo();
		System.out.println(customerDBdata);
		System.out.println(customerDBdata.getFirst_name());
		System.out.println(customerDBdata.getEmail_id());
		System.out.println(customerDBdata.getMobile_number());

		Customer customer = new Customer("Miracle", "Muller", "790-363-6677", "", "Nona_Lehner27@gmail.com", "");

		System.out.println(customer.first_name());

		Assert.assertEquals(customerDBdata.getFirst_name(), customer.first_name());
	}

}
