package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Quota_Schemes extends Base{
	
	@Test
	public void LMD_1041_Schemes_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
//		driver.get("http://192.168.8.55:5173/tic-central-body/auth");
		
//		PO_Central_Body.Login();
		PO_TIC_Sanction.Relogin_local();
		
		PO_TIC_Quota_Scheme.TIC_Add_Schemes();
		
		PO_TIC_Quota_Scheme.TIC_Edit_Schemes();
		
		PO_TIC_Quota_Scheme.User_logout();
	}

}
