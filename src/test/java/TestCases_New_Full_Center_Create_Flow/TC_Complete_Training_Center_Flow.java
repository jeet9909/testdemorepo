package TestCases_New_Full_Center_Create_Flow;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.json.JSONException;
import org.testng.annotations.Test;

import Android_Apps.Faculty_Android_App;
import Android_Apps.Student_Android_App;
import Android_Apps.Student_Login;
import Android_Apps.Training_Cetner_App;
import Resource.Base;
import io.appium.java_client.android.AndroidDriver;

public class TC_Complete_Training_Center_Flow extends Base {

	@Test(priority = 1)
	public void LMD_847_Inquiry_Form() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/tic-inquiry");
//		driver.get("https://staging.nirbharkaushal.com/hayasa/tic-inquiry");

		PO_Training_Center_Inquiry.Inquiry_details();
		System.out.println(
				"============================ Service Center Inquiry Request Successfully ============================");
	}

	@Test(priority = 3)
	public void LMD_64_Training_Center_Register_From_Mail() throws InterruptedException {
		driver.get("https://yopmail.com/en/");

		PO_Training_Center_Mail.Mail_task();
	}

	@Test(priority = 4)
	public void Training_Center_Request_Approved_OEM() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ============================");

		PO_TIC_Req_Accept.Request_Approved();

	}

	@Test(priority = 5)
	public void Uploade_Media_Urls_From_APK() throws JSONException, IOException, InterruptedException {
		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.TIC_Login_Auth_Token();
		System.out.println("Script is runnable");

		String response = captureNetworkResponse("auth/login");
		System.out.println("Network response in testCase1: " + response);
		System.out.println("Successfully capture Response");
		Thread.sleep(2000);

		PO_TIC_Media.Fetch_Generated_Berrar_Token();
		System.out.println("Succcessfully Captuer Token");

	}

	@Test(priority = 6)
	public void TC_Training_Center_Login_From_Mail() throws InterruptedException, JSONException, IOException {

		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.Training_Center_Login_From_Mail();
		PO_TIC_MAIl.Verify_Traing_Center_Edit_Profile();
		System.out.println("Script is runnable");
// ==================== need to check again ========================
//		PO_TIC_MAIl.Training_Center_Documents_Tab();
		PO_TIC_MAIl.Training_Center_Bank_Details();
		PO_TIC_MAIl.Training_Center_Facility_Details();
		PO_TIC_MAIl.Training_Center_JobRole_Infra_Details();
		PO_TIC_MAIl.Training_Center_Centers_Areas();

	}

//	@Test
//	public void Upload_Training_Center_Images_Through_Apk() throws MalformedURLException, URISyntaxException {
//		
//		driver.quit();
		
//		Appium_Configration(getApkFileName("center"));
		
//		Training_Cetner_App tic = new Training_Cetner_App(driverapp);
		
//		tic.Dynamic_login_Of_Training_Center();
		
//		Appium_Tear_Down();
		
//	}
	
	@Test(priority = 7)
	public void Upload_Media_URl_With_Newman() throws JSONException, IOException {

		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.Training_Center_Login_From_Mail();
		PO_TIC_MAIl.Verify_Traing_Center_Edit_Profile();
		System.out.println("Script is runnable");

//		PauseScript(1);
		String response2 = captureNetworkResponseOFEditprofile("edit-profile-training-centers");
		System.out.println("Network response in testCase1: " + response2);
		System.out.println("Successfully capture Response");

		PauseScript(5);
		PO_TIC_Media.Fetch_Typs_IDs();
		System.out.println("Successfully capture All ID'S ");

//		PO_TIC_Media.Modify_TIC_Login_Collection();
		PO_TIC_Media.runpostmancollection_Training_Center();
		System.out.println("Successfully Run Training center Collection");
//		PauseScript(5);
		PO_TIC_Media.runpostmancollection_Classroom();
		System.out.println("Successfully Run Classroom Collection");
//		PauseScript(5);
		PO_TIC_Media.runpostmancollection_Laboratry();
		System.out.println("Successfully Run laboratry Collection");
//		PauseScript(5);
		PO_TIC_Media.runpostmancollection_Male_Washroom();
		System.out.println("Successfully Run Male Washroom Collection");
//		PauseScript(5);
		PO_TIC_Media.runpostmancollection_Female_Washroom();
		System.out.println("Successfully Run Female Washroom Collection");

		System.out.println("Succesfully Run postman Collection");

	}

	@Test(priority = 8)
	public void Complete_Edit_Profile() {
		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.Training_Center_Login_From_Mail();

		PO_TIC_MAIl.Verify_Traing_Center_Edit_Profile();

		PO_TIC_MAIl.Training_Center_Complete_Edit_Profile();

		PO_TIC_MAIl.Training_Center_Virtual_Inpection();
	}

	@Test(priority = 9)
	public void Schedule_And_Approval_Of_Virtual_Inspection() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ============================");

		PO_OEM_Vir_Assem.Daynamic_Virtual_Assessment_Schedule();

		PO_OEM_Vir_Assem.Daynamic_Virtual_Inspection_Approval();
	}

	@Test(priority = 10)
	public void Verify_And_Add_Toolkit_Payment() {
		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.Training_Center_Login_From_Mail();
//	============ Check Ones need the mauanl intrupt=======
		PO_TIC_MAIl.Verify_Virtual_Assessment_Approved_From_TIC();

		PO_Training_Payment.Training_Add_Payment_Details();
	}

	@Test(priority = 11)
	public void Approved_Payment_Reconcile_OEM() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem/auth");

		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ============================");

		PO_OEM_Payment_rec.Status_Managed_TO_Approve();

		PO_OEM_Disp.Payment_Pending_To_Dispatched();

	}

	@Test(priority = 12)
	public void Verify_And_Request_For_Psychical_Assessment() {
		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.Training_Center_Login_From_Mail();

		PO_TIC_MAIl.Verify_Toolkit_Payment_Approved_From_TIC();

		PO_TIC_MAIl.Apply_Physical_Assessment();
	}

	@Test(priority = 13)
	public void Scheduled_And_Approve_Physical_Assessment_OEM() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem");
//
//		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
//		System.out.println("============================ Oem Login Successfully ============================");

		System.out.println(driver.getCurrentUrl());
		PauseScript(5);
		String response3 = captureNetworkResponseOFOEM("auth/login");
		PO_OEM_ChangePassword.Oem_Login_From_Mwethods();
		System.out.println("Network response in testCase1: " + response3);
//		System.out.println("Successfully capture Response");
		Thread.sleep(2000);

		PO_TIC_Media.Fetch_Generated_Berrar_Token_Of_OEM();
		System.out.println("Succcessfully Captuer Token");

		PO_OEM_Physical_Ass.Physical_Assessment_Schedule();

	}

	@Test(priority = 14)
	public void Approve_Physical_Assessment() {

		driver.get("https://yopmail.com/en/");

		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
		PO_TIC_MAIl.Training_Center_Login_From_Mail();
		PO_TIC_MAIl.Verify_Toolkit_Payment_Approved_From_TIC();
		System.out.println("Script is runnable");

		PO_TIC_Media.runpostmancollection_Physical_Assessment();
		System.out.println("Successfully Run laboratry Collection");
	}

	@Test(priority = 15)
	public void Approve_Final_Inspection_And_Active_The_Center() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/oem");

		PO_OEM_ChangePassword.Login("oem@gmail.com", "Oem@123!");
		System.out.println("============================ Oem Login Successfully ============================");

		PO_OEM_Final_Ass.Daynamic_Final_Assessment_Approve();
	}

	@Test(priority = 16)
	public void Training_Center_Masters() throws InterruptedException {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		driver.get("https://yopmail.com/en/");

//		PO_TIC_MAIl.Get_Training_Cred_From_Mail();
//		PO_TIC_MAIl.Training_Center_Login_From_Mail();
		PO_TIC_MAIl.Training_Center_Login();

		PO_Training_Roles.Training_Center_Add_Role();
//		PO_Training_Roles.Training_Center_Delete_Role();

		PO_Training_Dept.Training_Add_Department();
//		PO_Training_Dept.Training_Center_Delete_Department();

		PO_Training_Desg.Training_Add_Designation();

		PO_Training_EMP.Training_Add_Employees();
		PO_Training_EMP.Employees_Basic_Details_Section();
		PO_Training_EMP.Employee_Work_Information();
		PO_Training_EMP.Employee_Persoal_Information();
		PO_Training_EMP.Employee_Is_Faculty_Details();
		PO_Training_EMP.Employee_Login_Information();

//		PO_Training_Payment.Training_Add_Payment_Details();

	}

	@Test(priority = 17)
	public void Student_Inquiry_Without_TicCode() throws InterruptedException {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

		PO_Main_Site_STD_Inq.Search_Inquiry();

		PO_Main_Site_STD_Inq.Inquiry_Without_TIC_Code();

		PauseScript(2);
	}

	@Test(priority = 18)
	public void Assign_Center_From_Central_Body() {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_Std_Inq.Assign_Center_Of_Student_Inq();

	}

	@Test(priority = 19)
	public void Training_Center_Student_Confirm() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		driver.get("http://192.168.8.40:5174/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();
		PO_TIC_Std_Con.Confirm_Student_Inquiry();

	}

	@Test(priority = 20)
	public void Student_Transfer_Request_From_TIC_Central_Body() {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_Std_Tran.Requesting_Student_Transfer();

	}

	@Test(priority = 21)
	public void Accept_Student_Transfer_Request_From_Tic_Central_Body_By_Training_center() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		driver.get("http://192.168.8.40:5174/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();
		PO_TIC_Std_Con.Confirm_Student_Inquiry();
	}

	@Test(priority = 22)
	public void Students_Course_Inquires_For_Batch_Of_Transfred_Students() {
		for (int i = 0; i < 2; i++) {
			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

			PO_Main_Site_STD_Inq.Search_Inquiry_For_Student_Transfer();

			PO_Main_Site_STD_Inq.Inquiry_With_TIC_Code();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

			PO_TIC_MAIl.Training_Center_Login_For_Transferd_Student();
			PO_TIC_Std_Con.Confirm_Student_Inquiry();
			PO_TIC_Std_Con.User_logout();
		}

	}

	@Test(priority = 23)
	public void Requesting_Student_Transfer_For_Batch_of_Transferd_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_Std_Tran.Requesting_Student_Transfer();
	}

	@Test(priority = 24)
	public void Accept_All_Transfred_Student_From_TIC() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Std_Tran.Accept_Student_Transfer();

	}

	@Test(priority = 25)
	public void Create_Batch_OF_Transfred_Student() {

		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Create_Batch_For_Transfred_Students();
		PO_TIC_Batch_Create.Store_Vaule_Of_Created_Batch();
	}

	@Test(priority = 26)
	public void Approving_Transfred_Students_Batch_From_Central_Body() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_man_Batch.Accept_Student_Batch();
	}

	@Test(priority = 27)
	public void Add_Start_Date_Of_Transfred_Student_Batch() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Add_Batch_Start_And_End_Date();
	}

	@Test(priority = 28)
	public void Student_Course_Inquiry_For_Batch_Creation() {
		int Std_no = 1;
		for (int i = 0; i < 14; i++) {
			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

			PO_Main_Site_STD_Inq.Search_Inquiry_For_Batch_Creation();
			PO_Main_Site_STD_Inq.Inquiry_Without_TIC_Code();

//			PauseScript(2);
//
//			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");
//
//			PO_Central_Body.Login();
//			System.out.println(
//					"============================ TIC Central BOdy Login Successfully ========================");
//
//			PO_Central_Std_Inq.Assign_Center_Of_Student_Inq();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//			driver.get("http://192.168.8.55:5173/khushbu/nirbhar_qa/training-center/auth");

			PO_TIC_MAIl.Training_Center_Login();
			PO_TIC_Std_Con.Confirm_Student_Inquiry();
			PO_TIC_Std_Con.User_logout();

			System.out.println("Student Confirmed " + Std_no);
			Std_no++;
		}
	}

	@Test(priority = 29)
	public void Create_Batch_Of_Confim_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Create_Batch_For_Confirmed_Student();
		PO_TIC_Batch_Create.Store_Vaule_Of_Created_Batch();

	}

	@Test(priority = 30)
	public void Accept_Created_Batch_of_Confirmed_Students_Request() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_man_Batch.Accept_Student_Batch();
	}

	@Test(priority = 31)
	public void Adding_Start_Date_For_Confirmed_Student_Batch() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Add_Batch_Start_And_End_Date();
	}

	@Test(priority = 32)
	public void Student_Course_Inquiry_For_Non_Granted_Courses_Batch_Creation() {
		int Std_no = 1;
		for (int i = 0; i < 32; i++) {
			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

			PO_Main_Site_STD_Inq.Search_Inquiry_For_Non_Granted_Courses_Batch_Creation();
			PO_Main_Site_STD_Inq.Inquiry_Without_TIC_Code();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

			PO_Central_Body.Login();
			System.out.println(
					"============================ TIC Central BOdy Login Successfully ========================");

			PO_Central_Std_Inq.Assign_Center_Of_Non_Granted_Course_Student_Inq();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

			PO_TIC_MAIl.Training_Center_Login();
			PO_TIC_Std_Con.Confirm_Non_Granted_Course_Student_Inquiry();
			PO_TIC_Std_Con.User_logout();

			System.out.println("Student Confirmed " + Std_no);
			Std_no++;
		}
	}

	@Test(priority = 33)
	public void Create_Batch_Of_Non_Granted_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Create_Batch_For_Non_Granted_Students();
		PO_TIC_Batch_Create.Store_Vaule_Of_Created_Batch();
	}

	@Test(priority = 34)
	public void Accept_Request_Created_Batch_of_Non_Granted_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_man_Batch.Accept_Student_Batch();
		PO_Central_man_Batch.User_logout();
	}

	@Test(priority = 35)
	public void Adding_Start_Date_For_Confirmed_Non_Granted_Student_Batch() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Add_Batch_Start_And_End_Date();
		PO_TIC_Batch_Create.User_logout();
	}

	@Test(priority = 36)
	public void Student_Course_Inquiry_For_Granted_And_Transfred_Courses_Batch_Creation() {
//		======================== Students For assign by central body ===========
		int Std_no = 1;
		for (int i = 0; i < 10; i++) {
			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

			PO_Main_Site_STD_Inq.Search_Inquiry_For_Batch_Creation();
			PO_Main_Site_STD_Inq.Inquiry_Without_TIC_Code();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

			PO_Central_Body.Login();
			System.out.println(
					"============================ TIC Central BOdy Login Successfully ========================");

			PO_Central_Std_Inq.Assign_Center_Of_Student_Inq();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

			PO_TIC_MAIl.Training_Center_Login();
			PO_TIC_Std_Con.Confirm_Student_Inquiry();
			PO_TIC_Std_Con.User_logout();

			System.out.println("Student Confirmed " + Std_no);
			Std_no++;
		}
//		=============== Student Assign direct into tic =============================
		for (int i = 0; i < 10; i++) {
			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

			PO_Main_Site_STD_Inq.Search_Inquiry_For_Student_Transfer();

			PO_Main_Site_STD_Inq.Inquiry_With_TIC_Code();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

			PO_TIC_MAIl.Training_Center_Login();
			PO_TIC_Std_Con.Confirm_Student_Inquiry();
			PO_TIC_Std_Con.User_logout();
			System.out.println("Student Confirmed " + Std_no);
			Std_no++;
		}

//		============= Student Are Came via student transfer from another tic =============
		for (int i = 0; i < 10; i++) {
			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/index");

			PO_Main_Site_STD_Inq.Search_Inquiry_For_Student_Transfer();

			PO_Main_Site_STD_Inq.Inquiry_With_TIC_Code_For_Student_Transfer();

			PauseScript(2);

			driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

			PO_TIC_MAIl.Training_Center_Login_For_Transferd_Student();
			PO_TIC_Std_Con.Confirm_Student_Inquiry();
			PO_TIC_Std_Con.User_logout();
			System.out.println("Student Confirmed " + Std_no);
			Std_no++;
		}

	}

	@Test(priority = 37)
	public void Accept_Students_For_Mix_batch_Creation() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_Std_Tran.Requesting_Student_Transfer();
		User_logout();

	}

	@Test(priority = 38)
	public void Accept_Transfred_Student_From_TIC_For_Mix_Batch() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Std_Tran.Accept_Student_Transfer();

	}

	@Test(priority = 39)
	public void Create_Mix_Batch_For_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Create_Batch_For_Confirmed_Student();
		PO_TIC_Batch_Create.Store_Vaule_Of_Created_Batch();
	}

	@Test(priority = 40)
	public void Accept_Request_Created_Batch_of_Mix_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/tic-central-body/auth");

		PO_Central_Body.Login();
		System.out.println("============================ TIC Central BOdy Login Successfully ========================");

		PO_Central_man_Batch.Accept_Student_Batch();
		PO_Central_man_Batch.User_logout();
	}

	@Test(priority = 41)
	public void Adding_Start_Date_For_Mixed_Students() {
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");

		PO_TIC_MAIl.Training_Center_Login();

		PO_TIC_Batch_Create.Add_Batch_Start_And_End_Date();
		PO_TIC_Batch_Create.User_logout();
	}

//	public AndroidDriver driverapp;

//	@Test(priority = 41)
//	public void Faculty_App_Full_Access() throws MalformedURLException, InterruptedException, URISyntaxException {
//
////		driver.close();
////		========== Appium Code =========
//
//		Appium_Configration("Faculty");
//		Faculty_Android_App fac = new Faculty_Android_App(driverapp);
////		==================== Faculty App Login =============
//		Thread.sleep(10000);
//		fac.Faculty_App_Login();
//		fac.Faculty_Dashboard_Pagination();
//		fac.Faculty_Holiday_Pagination();
//		fac.Faculty_My_Attendance_log();
//		fac.Faculty_Notice();
//
//		fac.Faculty_Logout();
//		Appium_Tear_Down();
//	}
//
//	@Test(priority = 42)
//	public void Create_Faculty_For_Faculty_App() throws InterruptedException {
//
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//
//		PO_TIC_MAIl.Training_Center_Login();
//
//		PO_Training_EMP.Training_Add_Employees();
//		PO_Training_EMP.Employees_Basic_Details_Section();
//		PO_Training_EMP.Employee_Work_Information();
//		PO_Training_EMP.Employee_Persoal_Information();
//		PO_Training_EMP.Employee_Is_Faculty_Details();
//		PO_Training_EMP.Employee_Login_Information();
//
//		User_logout();
//	}
//
//	@Test(priority = 43)
//	public void Daynamic_Faculty_App_Login() throws InterruptedException, MalformedURLException, URISyntaxException {
//
//		driver.get("https://yopmail.com/en/");
//
//		PO_Fac_App.Capture_Factuly_App_Login_Creds();
//
//		driver.close();
//
//		Appium_Configration(getApkFileName("Faculty"));
//		Faculty_Android_App fac = new Faculty_Android_App(driverapp);
//
//		fac.Faculty_Daynmic_login();
//
//		Appium_Tear_Down();
//	}
//
//	@Test(priority = 44)
//	public void Faculty_App_Notice_Push_Notification() throws URISyntaxException, InterruptedException, IOException {
//
//		Appium_Configration(getApkFileName("Faculty"));
//		Faculty_Android_App fac = new Faculty_Android_App(driverapp);
//		fac.Faculty_App_Login();
//		
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		PO_TIC_MAIl.Training_Center_Login();
//		PO_TIC_Notice.Create_Notice_For_Faculty();
//		PO_TIC_Notice.User_logout();
//		driver.close();
//		
//		fac.Verify_latest_Uploded_Notice_In_Faculty_App();
//		Appium_Tear_Down();
//	}
//	
//	
//	@Test(priority = 45)
//	public void Student_Notice_Verify_Push_Notification() throws MalformedURLException, URISyntaxException, InterruptedException
//	{
//		
//		Appium_Configration(getApkFileName("student"));
//		
//		Student_Android_App std = new Student_Android_App(driverapp);
//		
//		std.Student_Static_login();
//		
//		
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		PO_TIC_MAIl.Training_Center_Login();
//		PO_TIC_Notice.Create_Notice_For_Student();
//		PO_TIC_Notice.User_logout();
//		driver.close();
//		
//		std.Verify_latest_Uploded_Notice_In_Student_App();
//		PauseScript(2);
//		std.Student_logout();
//		
//		Appium_Tear_Down();
//	}
//	
//	@Test(priority = 46)
//	public void Notice_From_Training_Center_For_Both() throws MalformedURLException, URISyntaxException, InterruptedException {
//		
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		PO_TIC_MAIl.Training_Center_Login();
//		PO_TIC_Notice.Create_Notice_For_Student_And_Faculty();
//		PO_TIC_Notice.User_logout();
//		driver.quit();
//		
//		Appium_Configration(getApkFileName("faculty"));
//		
//		Faculty_Android_App fat = new Faculty_Android_App(driverapp);
//		
//		fat.Faculty_App_Login();
//		fat.Student_Notice_From_Tic();
//		fat.Faculty_Logout();
//		
//		Appium_Tear_Down();
//		
//		Appium_Configration(getApkFileName("student"));
//		
//		Student_Android_App sat = new Student_Android_App(driverapp);
//		
//		sat.Student_Static_login();
//		sat.Notice_From_Tic();
//		sat.Student_logout();	
//		
//		Appium_Tear_Down();
//	}
//	
//	
//	@Test(priority = 47)
//	public void Faculty_App_Holiday_Functionality() throws URISyntaxException, InterruptedException, IOException {
//		
//		Appium_Configration(getApkFileName("faculty"));
//		Faculty_Android_App fac = new Faculty_Android_App(driverapp);
//		fac.Faculty_App_Login();
//		
//		
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		PO_TIC_MAIl.Training_Center_Login();
//		PO_TIC_Holiday.Create_Daynamic_Holiday();
//		PO_TIC_Notice.User_logout();
//		driver.close();
//		
//		fac.Faculty_App_Verify_daynamic_Holiday_list_Curd();
//		fac.Faculty_Logout();
//		Appium_Tear_Down();
//		
//		Appium_Configration(getApkFileName("student"));
//		
//		Student_Android_App sat = new Student_Android_App(driverapp);
//		
//		sat.Student_Static_login();
//		sat.Student_App_Verify_daynamic_Holiday_list_Curd();
//		sat.Student_logout();
//		
//		Appium_Tear_Down();
//
//	}
//	@Test(priority = 48)
//	public void Delete_Holiday_From_TIC() {
//		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/training-center/auth");
//		PO_TIC_MAIl.Training_Center_Login();
//		PO_TIC_Holiday.Delete_last_Created_Holiday();
//		PO_TIC_Notice.User_logout();
//		driver.close();
//	}
//	
//	@Test(priority = 49)
//	public void Take_Dynamic_Student_Attendance_From_Faculty_App() throws MalformedURLException, URISyntaxException, InterruptedException {
//		
//		driver.quit();
//		Appium_Configration(getApkFileName("faculty"));
//		Faculty_Android_App fat = new Faculty_Android_App(driverapp);
//		fat.Faculty_App_Login();
//		fat.Faculty_Take_Student_Attendance();
//		
//		Appium_Tear_Down();
//		
//	}
//	
//	/*
//	 * @Test(priority = 48) public void Faculty_App_Attendance_Of_Faculty() {
//	 * PO_TIC_Media.runpostmancollection_faculty_attendance_Assessment();
//	 * 
//	 * }
//	 */
//	
//	@Test(priority = 50)
//	public void Create_Exam_For_Running_Batch() {
//		
//	}
}
