package TC_Training_Center;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Training_Center_Employees extends Base {

	@Test
	public void Test_Training_Employees() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center");

		PO_Training_Login.Training_Login();
		System.out.println("======================== Training Center Login Successfully ===========================");
		PO_Training_EMP.Training_Add_Employees();
		System.out.println("======================== Training Center Add Employee Successfully ===========================");
		PO_Training_EMP.Employees_Basic_Details_Section();
		System.out.println("======================== Training Center Employees_Basic_Details_Section Successfully ===========================");
		PO_Training_EMP.Employee_Work_Information();
		System.out.println("======================== Training Center Employee_Work_Information Successfully ===========================");
		PO_Training_EMP.Employee_Persoal_Information();
		System.out.println("======================== Training Center Employee_Persoal_Information Successfully ===========================");
		PO_Training_EMP.Employee_Login_Information();
		System.out.println("======================== Training Center Employee_Login_Information Successfully ===========================");
//		PO_Training_EMP.User_logout();
		System.out.println("======================== Training Center LogOut Successfully ===========================");
	}

}
