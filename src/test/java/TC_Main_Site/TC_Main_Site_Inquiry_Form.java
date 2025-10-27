package TC_Main_Site;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Main_Site_Inquiry_Form extends Base{
	
	
	@Test(priority = 1)
	public void LMD_847_Inquiry_Form() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/tic-inquiry");
		
		PO_Main_Inquiry.Inquiry_details();
	}
	
	@Test(priority = 2)
	public void Submit_Service_Center_Form() throws InterruptedException
	{
		driver.get("https://yopmail.com/en/");
		
		PO_WebSite_Service_Form.Mail_task();
	}

}
