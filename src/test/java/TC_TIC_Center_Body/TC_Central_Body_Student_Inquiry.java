package TC_TIC_Center_Body;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Central_Body_Student_Inquiry extends Base {

	@Test
	public void Student_Assign_Center()
	{
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();

		PO_Central_Std_Inq.Assign_Center_Of_Student_Inq();
	}

}
