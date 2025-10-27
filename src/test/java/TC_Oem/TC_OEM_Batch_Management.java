package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Batch_Management extends Base{

	
	@Test
	public void LMD_66_Batch_Management() throws InterruptedException
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("========================= Oem Login Successfully =======================");
		PO_OEM_Batch_Manag.Add_Batch();
		System.out.println("========================= Oem Add Batch Successfully =======================");
		PO_OEM_Batch_Manag.Edit_Batch();
		System.out.println("========================= Oem Edit and Deactived Batch Successfully =======================");
		PO_OEM_Batch_Manag.User_logout();
		System.out.println("========================= Oem Logout Successfully =======================");
	}
}
