package com.api.utils;

import java.util.ArrayList;
import java.util.List;

import com.api.request.model.CreateJobPayload;
import com.api.request.model.Customer;
import com.api.request.model.CustomerAddress;
import com.api.request.model.CustomerProduct;
import com.api.request.model.Problems;
import com.dataproviders.api.bean.CreateJobBean;

public class CreateJobBeanMapper {
	
	private CreateJobBeanMapper(){
		
	}
	
	public static CreateJobPayload mapper(CreateJobBean bean) {
		
		int mstservicelocationid = Integer.parseInt(bean.getMst_service_location_id());
		int mstplatformid = Integer.parseInt(bean.getMst_platform_id());
		int oemid = Integer.parseInt(bean.getMst_oem_id());
		int Mstwarrentystatusid      = Integer.parseInt(bean.getMst_warrenty_status_id());
		
		Customer customer = new Customer(
				bean.getCustomer_first_name(),
			    bean.getCustomer_last_name(),
			    bean.getCustomer_mobile_number(),
			    bean.getCustomer_mobile_number_alt(),
			    bean.getCustomer_email_id(),
			    bean.getCustomer_email_id()
			);
		
		CustomerAddress customerAddress = new CustomerAddress(
			    bean.getCustomer_flat_number(),
			    bean.getCustomer_apartment_name(),
			    bean.getCustomer_street_name(),
			    bean.getCustomer_address__landmark(),
			    bean.getCustomer_address__area(),
			    bean.getCustomer_address__pincode(),
			    bean.getCustomer_address__country(),
			    bean.getCustomer_address__state()
			);
		
		int productId = Integer.parseInt(bean.getCustomer_product__product_id());
		int modelId = Integer.parseInt(bean.getCustomer_product__mst_model_id());

		CustomerProduct customerProduct = new CustomerProduct(
		    bean.getCustomer_product__dop(),
		    bean.getCustomer_product__serial_number(),
		    bean.getCustomer_product__imei1(),
		    bean.getCustomer_product__imei2(),
		    bean.getCustomer_product__popurl(),
		    productId,
		    modelId
		);
		
		List<Problems> problemList = new ArrayList<Problems>();

		int problemId = Integer.parseInt(bean.getProblems__id());

		Problems problem = new Problems(
		    problemId,
		    bean.getProblems__remark()
		);
		problemList.add(problem);

		CreateJobPayload payload = new CreateJobPayload(mstservicelocationid, mstplatformid, oemid, Mstwarrentystatusid, customer, customerAddress, customerProduct, problemList);
		
		return payload;
		
	}

}
