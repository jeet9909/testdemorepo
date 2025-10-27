package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Roles_Permissions extends Base {

	@Test(priority = 1)
	public void TC_All_Role_Permissions_OF_OEM() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.Create_Role_For_Permission();

		PO_OEM_Role_Permission.Create_Employee_For_Permissions();

	}

	@Test(priority = 2)
	public void TC_Oem_Users_Permission() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_users_Add();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_users_Edit();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_users_Delete();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_User_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_users_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 3)
	public void TC_Oem_Role_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Role();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Role_Add();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Role_Edit();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Role_Delete();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Roles_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Role_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 3)
	public void TC_Oem_Agreements_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Agreements();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Agreement.ADD_Agreement();
		System.out.println("=======================  OEM Add Agreement successfully =========================");
		PO_OEM_Agreement.Edit_Agreement();
		System.out.println("=======================  OEM Edit Agreement successfully =========================");
		PO_OEM_Agreement.Delete_Agreement();
		System.out.println("=======================  OEM Delete Agreement successfully =========================");

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Agreements_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Agreements_View();

		PO_OEM_Role_Permission.User_logout();

	}

//	@Test(priority = 4)
	public void TC_Oem_Assessment_Approvals_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Assessments_Approvals();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Assessment_Approvals_Approve();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Assessment_Approvals_Hold();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Assessment_Approvals_Reject();

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Assessment_Approvals_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Assessment_Approval_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Assesssment_Approval_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 5)
	public void TC_Oem_Training_Batches_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Training_Batches();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Batch_Manag.Add_Batch();
		System.out.println("========================= Oem Add Batch Successfully =======================");
		PO_OEM_Batch_Manag.Edit_Batch();
		System.out
				.println("========================= Oem Edit and Deactived Batch Successfully =======================");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Training_Batchs_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Training_Batch_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Training_Batch_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 6)
	public void TC_Oem_Departments_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Departments();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_TIC_Dep.Central_Body_Add_Department();
		System.out.println("============================ Oem Add Department Successfully ========================");
		PO_OEM_Department.Edit_Department();
		System.out.println("============================ Oem Edit Department Successfully ========================");
		PO_OEM_Department.Delete_Department();
		System.out.println("============================ Oem Delete Department Successfully ========================");

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Departments_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Department_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 7)
	public void TC_Oem_Designations_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Designations();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Designation.Add_Designation();
		System.out.println("=======================  Oem Add Designation successfully =========================");
		PO_OEM_Designation.Edit_Designation();
		System.out.println("=======================  Oem Edit Designation successfully =========================");
		PO_OEM_Designation.Delete_Designation();
		System.out.println("=======================  Oem Delete Designation successfully =========================");

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Designations_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Designations_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 8)
	public void TC_Oem_Documents_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Documents();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Documents.Add_Documents();
		System.out.println("======================= OEM Add Documents successfully =========================");
		PO_OEM_Documents.Edit_Documents();
		System.out.println("======================= OEM Edit Documents successfully =========================");
		PO_OEM_Documents.Delete_Documents();
		System.out.println("======================= OEM Delete Documents successfully =========================");

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Documents_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Documents_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 9)
	public void TC_Oem_Fee_Structure_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Document_Fee_Structure();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Fee.Add_Fee_Structure();
		System.out.println("============================ Oem Add Fee Structure Successfully ========================");
		PO_OEM_Fee.Edit_Fee_Structure();
		System.out.println("============================ Oem Edit Fee Structure Successfully ========================");
		PO_OEM_Fee.Delete_Fee_Structure();
		System.out
				.println("============================ Oem Delete Fee Structure Successfully ========================");

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Fee_Structure_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Fee_Structure_View();

		PO_OEM_Role_Permission.User_logout();

	}

	@Test(priority = 10)
	public void TC_Oem_Regional_Partner_Permission() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_OEM_Document_Fee_Structure();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_Regional_partners.GOTO_Regional();
		PO_Regional_partners.Add_Regional_Partner();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");
		PO_Regional_partners.GOTO_Regional();
		PO_Regional_partners.Edit_Regional_Owner();

//		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Regional_partner_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Regional_Partner_View();

		PO_OEM_Role_Permission.User_logout();

	}
	
	@Test(priority = 11)
	public void TC_Oem_Regional_Service_And_Training_Centers() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_Grant_Emp_Permission_Service_And_Training_Centers();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Fee.Add_Fee_Structure();
		System.out.println("============================ Oem Add Fee Structure Successfully ========================");
		PO_OEM_Fee.Edit_Fee_Structure();
		System.out.println("============================ Oem Edit Fee Structure Successfully ========================");
		PO_OEM_Fee.Delete_Fee_Structure();
		System.out
				.println("============================ Oem Delete Fee Structure Successfully ========================");

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("oem@gmail.com", "Oem@123!");

		PO_OEM_Role_Permission.OEM_EMP_Permission_OEM_Fee_Structure_Remove_View();

		PO_OEM_Role_Permission.User_logout();

		PO_OEM_Role_Permission.Daynamic_Login_Oem("testrolepermission@yopmail.com", "Test@123");

		PO_OEM_Role_Permission.OEM_Emp_Permission_OEM_Fee_Structure_View();

		PO_OEM_Role_Permission.User_logout();

	}
	
	
	
}
