package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Reasons extends Base{
	
	@Test
	public void LMD_1043_TIC_Reason_Master() throws InterruptedException 
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
		
		PO_Central_Body.Login();
		
		PO_TIC_Reason.TIC_Add_Reason();
		
		PO_TIC_Reason.TIC_Edit_Reaason();
		
		PO_TIC_Reason.TIC_Delete_Reason();
	}

}
