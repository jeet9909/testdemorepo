package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Quota_Grand_Master extends Base{
	
	@Test
	public void LMD_1040_Grand_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
		
		PO_Central_Body.Login();
		
		PO_TIC_Quota_Grand.TIC_Add_Grand();
		
		PO_TIC_Quota_Grand.TIC_Edit_Grand();
		
		PO_TIC_Quota_Scheme.User_logout();
	}

}
