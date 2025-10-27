package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Quota_Sanction_Order_Details extends Base{

	@Test(priority = 1)
	public void LMD_1040_Grand_Master() throws InterruptedException
	{
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
		driver.get("https://staging.nirbharkaushal.com/tic-central-body/auth");
		
		
		PO_Central_Body.Login();
		
		PO_TIC_Quota_Grand.TIC_Add_Grand();
		
		PO_TIC_Quota_Grand.TIC_Edit_Grand();
		
		PO_TIC_Quota_Scheme.User_logout();
	}
	
	@Test(priority = 2)
	public void LMD_1041_Schemes_Master() throws InterruptedException
	{
		
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
		driver.get("https://staging.nirbharkaushal.com/tic-central-body/auth");
//		driver.get("http://192.168.8.55:5173/tic-central-body/auth");
		
//		PO_Central_Body.Login();
		PO_TIC_Sanction.Relogin_local();
		
		PO_TIC_Quota_Scheme.TIC_Add_Schemes();
		
		PO_TIC_Quota_Scheme.TIC_Edit_Schemes();
		
		PO_TIC_Quota_Scheme.User_logout();
	}
	
	@Test(priority = 3)
	public void LMD_1062_Sanction_Order_Details() throws InterruptedException
	{
//		driver.get("http://192.168.8.55:5173/tic-central-body/auth");
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
		driver.get("https://staging.nirbharkaushal.com/tic-central-body/auth");
		
		PO_TIC_Sanction.TIC_Central_Body_Local_Login();
		
		PO_TIC_Sanction.Relogin_local();
		
		PO_TIC_Sanction.Add_Sanction_Order_Details_Tab();
		
		PO_TIC_Sanction.Add_Sanction_Category_Wise_Target_tab();
		
		PO_TIC_Sanction.Add_Sanction_Course_Wise_Trade_Planning();
		
		PO_TIC_Sanction.Add_Sanction_Trade_Cost_Planning();
		
		PO_TIC_Sanction.User_logout();
		
	}
}
