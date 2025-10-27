package TC_parallel_Testcases;

import java.util.Iterator;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Parallel_Inquiry extends Base {

	@Test(priority = 1)
	public void LMD_847_Inquiry_Form() throws InterruptedException {

		driver.get("http://192.168.0.231/lmd-website-nilesh/tic-inquiry");

		PO_Main_Inquiry.Inquiry_details();
		System.out.println(
				"============================ Service Center Inquiry Request Successfully ============================");

		driver.get("https://yopmail.com/en/");

		PO_WebSite_Service_Form.Mail_task();
		System.out.println("============================ Successfully Registerd Service Center Through Mail ============================");

	}

}
