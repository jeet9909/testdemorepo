package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Student_Transfer extends Base {

	@Test
	public void LMD_1547_Student_Transfer() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_Std_Tran.Requesting_Student_Transfer();
	}
}
