package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Oem_Designation extends Base{
	
	@Test
	public void LMD_71_Designation_Master() throws InterruptedException
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth/");
		
		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("=======================  Oem Login successfully =========================");
		PO_OEM_Designation.Add_Designation();
		System.out.println("=======================  Oem Add Designation successfully =========================");
		PO_OEM_Designation.Edit_Designation();
		System.out.println("=======================  Oem Edit Designation successfully =========================");
		PO_OEM_Designation.Delete_Designation();
		System.out.println("=======================  Oem Delete Designation successfully =========================");
		PO_OEM_Designation.User_logout();
		System.out.println("=======================  Oem Logout successfully =========================");
	}

}
