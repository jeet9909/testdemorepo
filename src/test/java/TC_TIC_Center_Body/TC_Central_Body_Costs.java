package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Costs extends Base{
	
	@Test
	public void LMD_1042_Component_Cost_Master() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		
		PO_TIC_Quota_Cost.TIC_Add_Cost();
		
		PO_TIC_Quota_Cost.TIC_Edit_Cost();
		
		PO_TIC_Quota_Cost.TIC_Delete_Cost();
		
	}

}
