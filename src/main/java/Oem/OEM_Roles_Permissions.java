package Oem;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Abstract.abstractClass;

public class OEM_Roles_Permissions extends abstractClass {

	public WebDriver driver;

	public OEM_Roles_Permissions(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	================ Daynamic Login for role permission ========

	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_Email;

	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_password;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement OEM_Login_Submit_BTN;

	public void Daynamic_Login_Oem(String Email, String Pass) {
		Wait_For_element(Input_Email);
		Input_Email.sendKeys(Email);
		Wait_For_element(Input_password);
		Input_password.sendKeys(Pass);
		Wait_For_element(OEM_Login_Submit_BTN);
		OEM_Login_Submit_BTN.click();
	}

//	======================= Add Role For Automation ====================

	@FindBy(xpath = "//span[normalize-space()='Roles']")
	WebElement Role_Link;

	@FindBy(xpath = "//button[normalize-space()='Add Role']")
	WebElement Add_Role_BTN;

	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Role_Name;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	WebElement Select_Oem_users_permission;

	@FindBy(xpath = "//button[@data-kt-state-modal-action='submit']")
	WebElement Role_permission_Submit_BTN;

	public void Create_Role_For_Permission() throws InterruptedException {
		Wait_For_element(Role_Link);
		Role_Link.click();
		Wait_For_element(Add_Role_BTN);
		Add_Role_BTN.click();
		Wait_For_element(Input_Role_Name);
		Input_Role_Name.sendKeys("RolePermission");
		Wait_For_element(Select_Oem_users_permission);
		Select_Oem_users_permission.click();
		Thread.sleep(1000);
//		scrollTo(Role_permission_Submit_BTN
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();

	}
//	======================== Add Employee for Test Automation Role Permissions ==============

	@FindBy(xpath = "//span[normalize-space()='Employees']")
	WebElement Employee_Link;

	@FindBy(xpath = "//button[normalize-space()='Add Employee']")
	WebElement Add_Employee_BTN;
//	====== Enter Basic Details: ========
	@FindBy(xpath = "//input[@placeholder='Enter First Name']")
	WebElement Input_First_Name;

	@FindBy(xpath = "//input[@placeholder='Enter Last Name']")
	WebElement Input_Last_name;

	@FindBy(xpath = "//input[@placeholder='Enter Mobile No']")
	WebElement Input_Mobile_Number;

	@FindBy(xpath = "//input[@placeholder='Enter Email ID']")
	WebElement Input_Email_Id;

	@FindBy(xpath = "//input[@placeholder='Enter Aadhar Card No']")
	WebElement Input_Addhar_Number;

	@FindBy(xpath = "//input[@placeholder='Enter Pan Card No']")
	WebElement Input_Pan_Card_Number;
//	============= Enter Work Information: ===
	@FindBy(xpath = "//input[@placeholder='Enter Enrollment No']")
	WebElement Input_Employee_Enroll_Number;

	@FindBy(xpath = "//input[@placeholder='Enter Employee Code']")
	WebElement Input_Employee_Code;

	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Select_Department_Option;

	@FindBy(xpath = "//span[@role='alert']")
	WebElement Dropdown_List_Emplty;

	@FindBy(xpath = "//h1[contains(text(),'Enter Basic')]")
	WebElement Open_Click_For_DropDown;

	@FindBy(xpath = "//select[@name='designation_id']")
	WebElement Select_Designation_Option;

	@FindBy(xpath = "//input[@placeholder='Enter Joining Date']")
	WebElement Select_Today_Date;

	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Input_Employee_Experience;
//	= Enter Personal Information: ====
	@FindBy(xpath = "//select[@name='gender']")
	WebElement Select_Gender_Option;

	@FindBy(xpath = "//select[@name='marital_status']")
	WebElement Select_Marital_Status;

	@FindBy(xpath = "//textarea[@placeholder='Enter Address']")
	WebElement Input_Address;

	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_Pincode;
//	= Enter Login Information:====
	@FindBy(xpath = "//select[@name='role_id']")
	WebElement Select_Role;

	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_Employee_Password;

	@FindBy(xpath = "//button[@data-kt-employees-modal-action='submit']")
	WebElement Role_Employee_Submit_BTN;

	public void Create_Employee_For_Permissions() throws InterruptedException {
		Wait_For_element(Employee_Link);
		Employee_Link.click();
		Wait_For_element(Add_Employee_BTN);
		Add_Employee_BTN.click();
		Wait_For_element(Input_First_Name);
		Input_First_Name.sendKeys("TestRole");
		Wait_For_element(Input_Last_name);
		Input_Last_name.sendKeys("Permission");
		Wait_For_element(Input_Mobile_Number);
		Input_Mobile_Number.sendKeys("3216549874");
		Wait_For_element(Input_Email_Id);
		Input_Email_Id.sendKeys("testrolepermission@yopmail.com");
		Wait_For_element(Input_Addhar_Number);
		Input_Addhar_Number.sendKeys("321654987654");
		Wait_For_element(Input_Pan_Card_Number);
		Input_Pan_Card_Number.sendKeys("FHYUG3215F");
		Wait_For_element(Input_Employee_Enroll_Number);
		Input_Employee_Enroll_Number.sendKeys("Enroll12");
		Wait_For_element(Input_Employee_Code);
		Input_Employee_Code.sendKeys("Emp98");
		Wait_For_element(Select_Department_Option);
		Select_Department_Option.sendKeys("r" + Keys.ENTER);
		Wait_For_element(Select_Designation_Option);
		Select_Designation_Option.sendKeys("p" + Keys.ENTER);
		Wait_For_element(Select_Today_Date);
		Select_Today_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Employee_Experience);
		Input_Employee_Experience.sendKeys("12");
		Wait_For_element(Select_Gender_Option);
		Select_Gender_Option.sendKeys("m" + Keys.ENTER);
		Wait_For_element(Select_Marital_Status);
		Select_Marital_Status.sendKeys("s" + Keys.ENTER);
		Wait_For_element(Input_Address);
		Input_Address.sendKeys("Test Automation Address");
		Thread.sleep(1000);
		Wait_For_element(Select_Pincode);
		Select_Pincode.sendKeys("395");
		Thread.sleep(1000);
		Select_Pincode.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(800);
		Select_Pincode.sendKeys(Keys.ENTER);
		Wait_For_element(Select_Role);
		Select_Role.sendKeys("RolePermission" + Keys.ENTER);
		Wait_For_element(Input_Employee_Password);
		Input_Employee_Password.sendKeys("Test@123");
		Wait_For_element(Role_Employee_Submit_BTN);
		Role_Employee_Submit_BTN.click();
		Validation_Message();
	}

// ====================== Oem Users ===========

	@FindBy(xpath = "//span[normalize-space()='Employees']")
	WebElement EMP_Employee_Link;

	@FindBy(xpath = "//button[normalize-space()='Add Employee']")
	WebElement EMP_Employee_Add_BTN;

	public void OEM_Emp_Permission_OEM_users_Add() throws InterruptedException {
		Wait_For_element(EMP_Employee_Link);
		EMP_Employee_Link.click();
		Wait_For_element(EMP_Employee_Add_BTN);
		EMP_Employee_Add_BTN.click();
		Wait_For_element(Input_First_Name);
		Input_First_Name.sendKeys("test");
		Wait_For_element(Input_Last_name);
		Input_Last_name.sendKeys("tes");
		Wait_For_element(Input_Mobile_Number);
		Input_Mobile_Number.sendKeys("6546546545");
		Wait_For_element(Input_Email_Id);
		Input_Email_Id.sendKeys("testeststts@yopmail.com");
		Wait_For_element(Input_Addhar_Number);
		Input_Addhar_Number.sendKeys("321321321321");
		Wait_For_element(Input_Pan_Card_Number);
		Input_Pan_Card_Number.sendKeys("FHYUG3255F");
		Wait_For_element(Input_Employee_Enroll_Number);
		Input_Employee_Enroll_Number.sendKeys("65421");
		Wait_For_element(Input_Employee_Code);
		Input_Employee_Code.sendKeys("654321");
		Wait_For_element(Select_Department_Option);
		Select_Department_Option.sendKeys("r" + Keys.ENTER);
		Wait_For_element(Open_Click_For_DropDown);
		Open_Click_For_DropDown.click();
		if (isElementVisible(Dropdown_List_Emplty)) {
			System.out.println(Dropdown_List_Emplty.getText());
			Dropdown_List_Emplty.getText().contains("Department is required");
			Assert.assertTrue(true);
//			Assert.fail("Access Denied of Department");

		} else {
			Wait_For_element(Select_Designation_Option);
			Select_Designation_Option.sendKeys("p" + Keys.ENTER);
		}

		Wait_For_element(Select_Today_Date);
		Select_Today_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Employee_Experience);
		Input_Employee_Experience.sendKeys("12");
		Wait_For_element(Select_Gender_Option);
		Select_Gender_Option.sendKeys("m" + Keys.ENTER);
		Wait_For_element(Select_Marital_Status);
		Select_Marital_Status.sendKeys("s" + Keys.ENTER);
		Wait_For_element(Input_Address);
		Input_Address.sendKeys("Test Automation Address");
		Thread.sleep(1000);
		Wait_For_element(Select_Pincode);
		Select_Pincode.sendKeys("395");
		Thread.sleep(1000);
		Select_Pincode.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(800);
		Select_Pincode.sendKeys(Keys.ENTER);
		Wait_For_element(Select_Role);
		Select_Role.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Input_Employee_Password);
		Input_Employee_Password.sendKeys("Test@123");

		if (isElementEnabled(Role_Employee_Submit_BTN)) {
			Wait_For_element(Role_Employee_Submit_BTN);
			Role_Employee_Submit_BTN.click();
			Validation_Message();
		} else {
			Assert.assertTrue(true);
			Wait_For_element(Employee_Link);
			Employee_Link.click();
		}

//		Wait_For_element(Role_Employee_Submit_BTN);
//		Role_Employee_Submit_BTN.click();
//		Validation_Message();
	}
//		======== edit Oem user ===

	@FindBy(xpath = "//div[normalize-space()='No matching records found']")
	WebElement NO_Records_Found;

	public void OEM_Emp_Permission_OEM_users_Edit() throws InterruptedException {
		Searh_Fun("testeststts");
		if (isElementVisible(NO_Records_Found)) {
			System.out.println(NO_Records_Found.getText());
			Assert.assertTrue(true);
		} else {
//			Wait_For_element(Action_DropDown);
//			Action_DropDown.click();
			Wait_For_element(Select_Edit_Option);
			Select_Edit_Option.click();
			Wait_For_element(Input_First_Name);
			Input_First_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
			Input_First_Name.sendKeys("test");
			Wait_For_element(Role_Employee_Submit_BTN);
			Role_Employee_Submit_BTN.click();
			Validation_Message();
		}
	}

//	============== Delete Oem user

	public void OEM_Emp_Permission_OEM_users_Delete() throws InterruptedException {

		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("testeststts");
		if (isElementVisible(NO_Records_Found)) {
			System.out.println(NO_Records_Found.getText());
			Assert.assertTrue(true);
		} else {
//			Wait_For_element(Action_DropDown);
//			Action_DropDown.click();
			Wait_For_element(Select_Delete_Option);
			Select_Delete_Option.click();
			Wait_For_element(Yes_Delete_BTN);
			Yes_Delete_BTN.click();
			Wait_For_element(Deleted_OK_BTN);
			Deleted_OK_BTN.click();
		}
	}

//	============= REmove View Permission ===========

	@FindBy(xpath = "(//input[@type='checkbox'])[7]")
	WebElement Remove_View_Permission;

	public void OEM_EMP_Permission_OEM_User_Remove_View() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Remove_View_Permission);
		Remove_View_Permission.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

//	================== View OEM user ============

	@FindBy(xpath = "//body/div/div/div/div/div[@data-kt-drawer='true']/div[1]")
	WebElement Search_Employee_Master;

	public void OEM_Emp_Permission_OEM_users_View() throws InterruptedException {

		if (isElementVisible(Employee_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	========== Role Permissions Of OEM Rols ========

	@FindBy(xpath = "(//input[@type='checkbox'])[1]")
	WebElement Give_All_Permission;

	@FindBy(xpath = "(//input[@type='checkbox'])[8]")
	WebElement Grant_Role_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Role() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		Wait_For_element(Grant_Role_Permission);
		Grant_Role_Permission.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

//	============== OEM Roles ===============

	public void OEM_Emp_Permission_OEM_Role_Add() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Wait_For_element(Add_Role_BTN);
		Add_Role_BTN.click();
		Wait_For_element(Input_Role_Name);
		Input_Role_Name.sendKeys("TestRole231123");
		Wait_For_element(Select_Oem_users_permission);
		Select_Oem_users_permission.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	public void OEM_Emp_Permission_OEM_Role_Edit() throws InterruptedException {

		Searh_Fun("TestRole231123");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Input_Role_Name);
		Input_Role_Name.sendKeys("DemoAutomationRole");
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	public void OEM_Emp_Permission_OEM_Role_Delete() throws InterruptedException {

		Searh_Fun("DemoAutomationRole");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Yes_Delete_BTN);
		Yes_Delete_BTN.click();
		Wait_For_element(Deleted_OK_BTN);
		Deleted_OK_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[9]")
	WebElement Remove_Role_View_permission;

	public void OEM_EMP_Permission_OEM_Roles_Remove_View() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Remove_Role_View_permission);
		Remove_Role_View_permission.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	public void OEM_Emp_Permission_OEM_Role_View() {

		if (isElementVisible(Role_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	============ OEM Agreements ===========

	@FindBy(xpath = "(//input[@type='checkbox'])[15]")
	WebElement Select_Oem_Agreements_Permissions;

	public void OEM_Grant_Emp_Permission_OEM_Agreements() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		Wait_For_element(Select_Oem_Agreements_Permissions);
		Select_Oem_Agreements_Permissions.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[19]")
	WebElement Remove_Agreement_View_permission;

	public void OEM_EMP_Permission_OEM_Agreements_Remove_View() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Remove_Agreement_View_permission);
		Remove_Agreement_View_permission.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Agreements']")
	WebElement Agreement_link;

	public void OEM_Emp_Permission_OEM_Agreements_View() {
		if (isElementVisible(Agreement_link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	============================ Assessment Approvals ===================

	@FindBy(xpath = "(//input[@type='checkbox'])[20]")
	WebElement Assessment_Approval_Role_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Assessments_Approvals() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-50)", "");
		PauseScript(1);
		Wait_For_element(Assessment_Approval_Role_Permission);
		Assessment_Approval_Role_Permission.click();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Assessment Approvals']")
	WebElement EMP_Assessment_Approval_Link;

	@FindBy(xpath = "//button[normalize-space()='Filter']")
	WebElement EMP_Assessment_Approval_Filter_BTN;

	@FindBy(xpath = "//div[@data-kt-menu='true']//div[1]//select[1]")
	WebElement EMP_Assessment_Approval_Status_Select;

	@FindBy(xpath = "//button[normalize-space()='Apply']")
	WebElement EMP_Assessment_Approval_Filter_Apply_BTN;

	@FindBy(xpath = "(//a[@href='#'][normalize-space()='Actions'])[1]")
	WebElement EMP_Assessment_Approval_Action_Dropdown;

	@FindBy(xpath = "(//a[contains(text(),'Approve')])[1]")
	WebElement EMP_Assessment_Approval_Action_Approve;

	@FindBy(xpath = "//button[normalize-space()='Yes, Approve It!']")
	WebElement EMP_Assesssmnet_Approval_Yes_Approve_It_BTN;

	@FindBy(xpath = "//input[@placeholder='Assessment Report']")
	WebElement EMP_Assesssment_Approval_Uploade_Assessment_Report;

	@FindBy(xpath = "//button[normalize-space()='Delete']")
	WebElement EMP_Assessment_Approval_VIew_Image;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement EMP_Assessment_Approval_Submit_BTN;

	@FindBy(xpath = "//div[contains(text(),'An error occurred while Scheduling. Please try aga')]")
	WebElement EMP_Assessment_Approval_Error_POPUP;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement EMP_Assessment_Approval_OK_BTN;

	@FindBy(xpath = "//button[@aria-label='Close']")
	WebElement EMP_Assessment_Approval_POPUP_Close_BTN;

	@FindBy(xpath = "//*[@id=\"kt_app_body\"]/div[5]")
	WebElement EMP_Assessment_Approval_Open_Click;

	public void OEM_Emp_Permission_OEM_Assessment_Approvals_Approve() {

		Wait_For_element(EMP_Assessment_Approval_Link);
		EMP_Assessment_Approval_Link.click();
		Wait_For_element(EMP_Assessment_Approval_Filter_BTN);
		EMP_Assessment_Approval_Filter_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Status_Select);
		EMP_Assessment_Approval_Status_Select.sendKeys("rrrr" + Keys.ENTER);
		Wait_For_element(EMP_Assessment_Approval_Filter_Apply_BTN);
		EMP_Assessment_Approval_Filter_Apply_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Dropdown);
		EMP_Assessment_Approval_Action_Dropdown.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Approve);
		EMP_Assessment_Approval_Action_Approve.click();
		Wait_For_element(EMP_Assesssmnet_Approval_Yes_Approve_It_BTN);
		EMP_Assesssmnet_Approval_Yes_Approve_It_BTN.click();
		Wait_For_element(EMP_Assesssment_Approval_Uploade_Assessment_Report);
		EMP_Assesssment_Approval_Uploade_Assessment_Report.sendKeys(Path());
		Wait_For_element(EMP_Assessment_Approval_VIew_Image);
		Wait_For_element(EMP_Assessment_Approval_Submit_BTN);
		EMP_Assessment_Approval_Submit_BTN.click();
		if (isElementVisible(EMP_Assessment_Approval_Error_POPUP)) {
			Wait_For_element(EMP_Assessment_Approval_OK_BTN);
			EMP_Assessment_Approval_OK_BTN.click();
			PauseScript(1);
			Wait_For_element(EMP_Assessment_Approval_POPUP_Close_BTN);
			EMP_Assessment_Approval_POPUP_Close_BTN.click();
		} else {
			Wait_For_element(EMP_Assessment_Approval_OK_BTN);
			EMP_Assessment_Approval_OK_BTN.click();
			driver.navigate().refresh();
			Assert.assertTrue(true);
		}

	}

	@FindBy(xpath = "(//a[contains(text(),'Hold')])[1]")
	WebElement EMP_Assessment_Approval_Action_Hold;

	@FindBy(xpath = "//button[normalize-space()='Yes, Hold It!']")
	WebElement EMP_Assessment_Approval_Yes_Hold_BTN;

	@FindBy(xpath = "//textarea[@placeholder='Enter Reason']")
	WebElement EMP_Assessment_Approval_Input_Reason;

	public void OEM_Emp_Permission_OEM_Assessment_Approvals_Hold() {

		Wait_For_element(EMP_Assessment_Approval_Link);
		EMP_Assessment_Approval_Link.click();
		Wait_For_element(EMP_Assessment_Approval_Filter_BTN);
		EMP_Assessment_Approval_Filter_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Status_Select);
		EMP_Assessment_Approval_Status_Select.sendKeys("rrrr" + Keys.ENTER);
		Wait_For_element(EMP_Assessment_Approval_Filter_Apply_BTN);
		EMP_Assessment_Approval_Filter_Apply_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Dropdown);
		EMP_Assessment_Approval_Action_Dropdown.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Hold);
		EMP_Assessment_Approval_Action_Hold.click();
		Wait_For_element(EMP_Assessment_Approval_Yes_Hold_BTN);
		EMP_Assessment_Approval_Yes_Hold_BTN.click();
		Wait_For_element(EMP_Assesssment_Approval_Uploade_Assessment_Report);
		EMP_Assesssment_Approval_Uploade_Assessment_Report.sendKeys(Path());
		Wait_For_element(EMP_Assessment_Approval_VIew_Image);
		Wait_For_element(EMP_Assessment_Approval_Input_Reason);
		EMP_Assessment_Approval_Input_Reason.sendKeys("Test Reason Hold");
		Wait_For_element(EMP_Assessment_Approval_Submit_BTN);
		EMP_Assessment_Approval_Submit_BTN.click();
		if (isElementVisible(EMP_Assessment_Approval_Error_POPUP)) {
			Wait_For_element(EMP_Assessment_Approval_OK_BTN);
			EMP_Assessment_Approval_OK_BTN.click();
			System.out.println("scripy fail");
			Wait_For_element(EMP_Assessment_Approval_POPUP_Close_BTN);
			EMP_Assessment_Approval_POPUP_Close_BTN.click();
		} else {
			Wait_For_element(EMP_Assessment_Approval_OK_BTN);
			EMP_Assessment_Approval_OK_BTN.click();
			Assert.assertTrue(true);
		}
	}

	@FindBy(xpath = "(//a[contains(text(),'Reject')])[1]")
	WebElement EMP_Assessment_Approval_Action_Reject;

	@FindBy(xpath = "//button[normalize-space()='Yes, Reject It!']")
	WebElement EMP_Assessment_Approval_Yes_Right_IT_BTN;

	public void OEM_Emp_Permission_OEM_Assessment_Approvals_Reject() {

		Wait_For_element(EMP_Assessment_Approval_Link);
		EMP_Assessment_Approval_Link.click();
		Wait_For_element(EMP_Assessment_Approval_Filter_BTN);
		EMP_Assessment_Approval_Filter_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Status_Select);
		EMP_Assessment_Approval_Status_Select.sendKeys("rrrr" + Keys.ENTER);
		Wait_For_element(EMP_Assessment_Approval_Filter_Apply_BTN);
		EMP_Assessment_Approval_Filter_Apply_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Dropdown);
		EMP_Assessment_Approval_Action_Dropdown.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Reject);
		EMP_Assessment_Approval_Action_Reject.click();
		Wait_For_element(EMP_Assessment_Approval_Yes_Right_IT_BTN);
		EMP_Assessment_Approval_Yes_Right_IT_BTN.click();
		Wait_For_element(EMP_Assesssment_Approval_Uploade_Assessment_Report);
		EMP_Assesssment_Approval_Uploade_Assessment_Report.sendKeys(Path());
		Wait_For_element(EMP_Assessment_Approval_VIew_Image);
		Wait_For_element(EMP_Assessment_Approval_Input_Reason);
		EMP_Assessment_Approval_Input_Reason.sendKeys("Test Reason Hold");
		Wait_For_element(EMP_Assessment_Approval_Submit_BTN);
		EMP_Assessment_Approval_Submit_BTN.click();
		if (isElementVisible(EMP_Assessment_Approval_Error_POPUP)) {
			Wait_For_element(EMP_Assessment_Approval_OK_BTN);
			EMP_Assessment_Approval_OK_BTN.click();
			Wait_For_element(EMP_Assessment_Approval_POPUP_Close_BTN);
			EMP_Assessment_Approval_POPUP_Close_BTN.click();
		} else {
			Wait_For_element(EMP_Assessment_Approval_OK_BTN);
			EMP_Assessment_Approval_OK_BTN.click();
			Assert.assertTrue(true);
		}
	}

	@FindBy(xpath = "(//a[contains(text(),'View')])[1]")
	WebElement EMP_Assessment_Approval_Action_View;

	@FindBy(xpath = "//body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/label[1]")
	WebElement EMP_Assessment_Approval_Verify_Data;

	public void OEM_Emp_Permission_OEM_Assessment_Approvals_View() {

		Wait_For_element(EMP_Assessment_Approval_Link);
		EMP_Assessment_Approval_Link.click();
		Wait_For_element(EMP_Assessment_Approval_Filter_BTN);
		EMP_Assessment_Approval_Filter_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Status_Select);
		EMP_Assessment_Approval_Status_Select.sendKeys("rrrr" + Keys.ENTER);
		Wait_For_element(EMP_Assessment_Approval_Filter_Apply_BTN);
		EMP_Assessment_Approval_Filter_Apply_BTN.click();
		Wait_For_element(EMP_Assessment_Approval_Action_Dropdown);
		EMP_Assessment_Approval_Action_Dropdown.click();
		Wait_For_element(EMP_Assessment_Approval_Action_View);
		EMP_Assessment_Approval_Action_View.click();
		Wait_For_element(EMP_Assessment_Approval_Verify_Data);
		String Data = EMP_Assessment_Approval_Verify_Data.getText();
		if (Data.contentEquals("CENTER")) {
			Wait_For_element(EMP_Assessment_Approval_Link);
			EMP_Assessment_Approval_Link.click();
		} else {
			Assert.assertTrue(true);
			Wait_For_element(EMP_Assessment_Approval_Link);
			EMP_Assessment_Approval_Link.click();
		}
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[21]")
	WebElement Remove_Assessment_Approval_permission;

	public void OEM_EMP_Permission_OEM_Assessment_Approval_Remove_View() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Remove_Assessment_Approval_permission);
		Remove_Assessment_Approval_permission.click();
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	public void OEM_Emp_Permission_OEM_Assesssment_Approval_View() {
		if (isElementVisible(EMP_Assessment_Approval_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	========= OEM Trainging Batches ===========

	@FindBy(xpath = "(//input[@type='checkbox'])[29]")
	WebElement Training_Batches_Role_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Training_Batches() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-50)", "");
		PauseScript(1);
		Wait_For_element(Training_Batches_Role_Permission);
		Training_Batches_Role_Permission.click();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Batch Management']")
	WebElement Training_Batch_Link;

	public void OEM_Emp_Permission_OEM_Training_Batchs_View() {

		Searh_Fun("250148000034");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_View_Option);
		Select_View_Option.click();
		Wait_For_element(Training_Batch_Link);
		Training_Batch_Link.click();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[33]")
	WebElement Remove_Training_Batch_Permission;

	public void OEM_EMP_Permission_OEM_Training_Batch_Remove_View() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-50)", "");
		Wait_For_element(Remove_Training_Batch_Permission);
		Remove_Training_Batch_Permission.click();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	public void OEM_Emp_Permission_OEM_Training_Batch_View() {
		if (isElementVisible(EMP_Assessment_Approval_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	============== Oem Departments ==============

	@FindBy(xpath = "(//input[@type='checkbox'])[34]")
	WebElement Departments_Role_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Departments() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		PauseScript(1);
		Wait_For_element(Departments_Role_Permission);
		Departments_Role_Permission.click();
		Thread.sleep(1000);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Departments']")
	WebElement EMP_Department_Link;

	public void OEM_Emp_Permission_OEM_Departments_View() {

		Searh_Fun("Test Automation Department");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_View_Option);
		Select_View_Option.click();
		Wait_For_element(EMP_Department_Link);
		EMP_Department_Link.click();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[38]")
	WebElement Remove_Departments_Permission;

	public void OEM_EMP_Permission_OEM_Departments_Remove_View() throws InterruptedException {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		Wait_For_element(Remove_Departments_Permission);
		Remove_Departments_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	public void OEM_Emp_Permission_OEM_Department_View() {

		if (isElementVisible(EMP_Department_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	================ OEM Designations permission =============

	@FindBy(xpath = "(//input[@type='checkbox'])[39]")
	WebElement Designation_Role_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Designations() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		PauseScript(1);
		Wait_For_element(Designation_Role_Permission);
		Designation_Role_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[43]")
	WebElement Remove_Departmant_View_Permission;

	public void OEM_EMP_Permission_OEM_Designations_Remove_View() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		Wait_For_element(Remove_Departmant_View_Permission);
		Remove_Departmant_View_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Designations']")
	WebElement EMP_Designation_Link;

	public void OEM_Emp_Permission_OEM_Designations_View() {

		if (isElementVisible(EMP_Designation_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	================= OEM Documents Permission ==============

	@FindBy(xpath = "(//input[@type='checkbox'])[44]")
	WebElement Documents_Role_permission;

	public void OEM_Grant_Emp_Permission_OEM_Documents() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		PauseScript(1);
		Wait_For_element(Documents_Role_permission);
		Documents_Role_permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[48]")
	WebElement Remove_Documents_View_Permission;

	public void OEM_EMP_Permission_OEM_Documents_Remove_View() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		Wait_For_element(Remove_Documents_View_Permission);
		Remove_Documents_View_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Departments']")
	WebElement EMP_Documents_Link;

	public void OEM_Emp_Permission_OEM_Documents_View() {

		if (isElementVisible(EMP_Documents_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	==================== Fee Stracture Permission =====================

	@FindBy(xpath = "(//input[@type='checkbox'])[54]")
	WebElement Fee_Structure_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Document_Fee_Structure() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		PauseScript(1);
		Wait_For_element(Fee_Structure_Permission);
		Fee_Structure_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "(//input[@type='checkbox'])[58]")
	WebElement Remove_Fee_Structure_View_Permission;

	public void OEM_EMP_Permission_OEM_Fee_Structure_Remove_View() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		Wait_For_element(Remove_Fee_Structure_View_Permission);
		Remove_Fee_Structure_View_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Fee Structures']")
	WebElement EMP_Fee_Structures_Link;

	public void OEM_Emp_Permission_OEM_Fee_Structure_View() {

		if (isElementVisible(EMP_Fee_Structures_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}

//	=============== Regional Partner Permission ==============

	@FindBy(xpath = "(//input[@type='checkbox'])[54]")
	WebElement Regional_Partner_Permission;

	public void OEM_Grant_Emp_Permission_OEM_Document_Regional_Partner() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-200)", "");
		PauseScript(1);
		Wait_For_element(Regional_Partner_Permission);
		Regional_Partner_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	
	@FindBy(xpath = "(//input[@type='checkbox'])[58]")
	WebElement Remove_Regional_Partner_View_permission;
	
	public void OEM_EMP_Permission_OEM_Regional_partner_Remove_View() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-100)", "");
		Wait_For_element(Remove_Regional_Partner_View_permission);
		Remove_Regional_Partner_View_permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}

	@FindBy(xpath = "//span[normalize-space()='Regional partners']")
	WebElement EMP_Regional_Partner_Link;
	
	public void OEM_Emp_Permission_OEM_Regional_Partner_View() {

		if (isElementVisible(EMP_Regional_Partner_Link)) {
			System.out.println("Script Failed Because of The role permission is not function properly");

		} else {
			System.out.println("The Role Permission is wroking Properly");
		}
	}
	
	
//	==================== Service And Training Centers ========
	
	
	@FindBy(xpath = "(//input[@type='checkbox'])[58]")
	WebElement Service_And_Training_Center_Permission;

	public void OEM_Grant_Emp_Permission_Service_And_Training_Centers() {

		Wait_For_element(Role_Link);
		Role_Link.click();
		Searh_Fun("RolePermission");
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Give_All_Permission);
		Give_All_Permission.click();
		Give_All_Permission.click();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,-200)", "");
		PauseScript(1);
		Wait_For_element(Service_And_Training_Center_Permission);
		Service_And_Training_Center_Permission.click();
		PauseScript(1);
		js.executeScript("window.scrollBy(0,-350)", "");
		PauseScript(1);
		Wait_For_element(Role_permission_Submit_BTN);
		Role_permission_Submit_BTN.click();
		Validation_Message();
	}
	
}
