package com.dataproviders;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.testng.annotations.DataProvider;

import com.api.request.model.CreateJobPayload;
import com.api.utils.CreateJobBeanMapper;
import com.dataproviders.api.bean.CreateJobBean;
import com.dataproviders.api.bean.UserBean;
import csvReaderUtil.CSVReaderUtil;

public class DataProviderUtils {
	
    @DataProvider(name= "LoginAPIDataProvider", parallel= true)
    public static Iterator<UserBean> loginAPIDataProvider() {
    	return CSVReaderUtil.loadCSV("testData/Logincreds.csv",UserBean.class);
    }
    
    //Data Provider needs to return something !
    //[]  Single dimensional Array
    //[][] 
    //Iterator
    
    @DataProvider(name= "CreateJobAPIDataProvider", parallel= true)
    public static Iterator<CreateJobPayload> CreateJobAPIDataProvider() {
    	Iterator<CreateJobBean> createJobBeanInterator =  CSVReaderUtil.loadCSV("testData/CreateJobData.csv",CreateJobBean.class);
    	
    	List<CreateJobPayload> payloadList = new ArrayList<CreateJobPayload>();
    	CreateJobBean tempBean;
    	CreateJobPayload tempPayload;
    	
    	while(createJobBeanInterator.hasNext()) {
    		tempBean = createJobBeanInterator.next();
    		tempPayload = CreateJobBeanMapper.mapper(tempBean);
    		payloadList.add(tempPayload);
    	}
    	return payloadList.iterator();
    }

}