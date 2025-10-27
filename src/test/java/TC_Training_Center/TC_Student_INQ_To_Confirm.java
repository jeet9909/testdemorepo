package TC_Training_Center;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Student_INQ_To_Confirm extends Base{
	
	@Test(priority = 16)
	public void Student_Inquiry_Without_TicCode() throws InterruptedException {

//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");
		

		PO_Main_Site_STD_Inq.Search_Inquiry();

		PO_Main_Site_STD_Inq.Inquiry_Without_TIC_Code();

	}

	@Test(priority = 17)
	public void Assign_Center_From_Central_Body() {
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_Std_Inq.Assign_Center_Of_Student_Inq();
		 
	}
	
	@Test(priority = 18)
	public void Training_Center_Student_Confirm()
	{
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		driver.get("http://192.168.8.40:5174/training-center/auth");
//		for(int i = 1; i<=436 ; i++) {
			
		PO_TIC_MAIl.Training_Center_Login();
		
		PO_TIC_Std_Con.Confirm_Student_Inquiry();
//		}
	}

}
