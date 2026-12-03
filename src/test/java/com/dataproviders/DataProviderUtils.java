package com.dataproviders;

import java.util.Iterator;
import org.testng.annotations.DataProvider;
import com.dataproviders.api.bean.UserBean;
import csvReaderUtil.CSVReaderUtil;

public class DataProviderUtils {
	
    @DataProvider(name= "LoginAPIDataProvider", parallel= true)
    public static Iterator<UserBean> loginAPIDataProvider() {
    	return CSVReaderUtil.loadCSV("testData/Logincreds.csv");
    }
    
    //Data Provider needs to return something !
    //[]  Single dimensional Array
    //[][] 
    //Iterator

}