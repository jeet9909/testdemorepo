package TC_parallel_Testcases;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Parallel_Register extends Base{

	
	@Test(priority = 2)
	public void Submit_Service_Center_Form() throws InterruptedException
	{
		driver.get("https://yopmail.com/en/");
		
		PO_WebSite_Service_Form.Mail_task();
		System.out.println("============================ Successfully Registerd Service Center Through Mail ============================");
	}
}
