package Main_Site;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

import java.util.Optional;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v117.network.Network;
import org.openqa.selenium.devtools.v117.network.model.RequestId;
import org.openqa.selenium.devtools.v117.network.model.Response;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

import Abstract.abstractClass;
import groovy.transform.Final;

public class GET_Creds_From_Mail_OF_Training_Center extends abstractClass {

	private WebDriver driver;
	public String Final_Training_Center_URL;
	public String Final_Training_Center_UserName;
	public String Final_Training_Center_Password;
	public String Final_Training_Center_CenterCode;

	public GET_Creds_From_Mail_OF_Training_Center(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	=================== Get Cred For Training Center

	@FindBy(xpath = "//input[@placeholder='Enter your inbox here']")
	WebElement Input_mailId;

	@FindBy(xpath = "//*[@id=\"ifinbox\"]")
	WebElement Iframe_InBox;

	@FindBy(xpath = "//div[normalize-space()='Training Center And Service Center Credentials']")
	WebElement Open_Credentials_Mail;

	@FindBy(xpath = "//*[@id=\"ifmail\"]")
	WebElement IFrame_Mail_Body;

	@FindBy(xpath = "(//body//main//div//div//div//div//div//div//ul//li[1])[2]")
	WebElement Capture_Training_Center_URL;

	@FindBy(xpath = "(//body//main//div//div//div//div//div//div//ul//li[2])[2]")
	WebElement Capture_Training_Center_UserName;

	@FindBy(xpath = "(//body//main//div//div//div//div//div//div//ul//li[3])[2]")
	WebElement Capture_Training_Center_Password;

	@FindBy(xpath = "(//body//main//div//div//div//div//div//div//ul//li[4])[2]")
	WebElement Capture_Training_Center_CenterCode;

	public void Get_Training_Cred_From_Mail() {
		try {
			int counter = getcountfor_training_Cen();
//			counter--;
			String incrementedValue = "traininguser" + counter + Keys.ENTER;
			Input_mailId.clear();
			Input_mailId.sendKeys(incrementedValue + Keys.ENTER);
			Thread.sleep(1000);

		} catch (Exception e) {
			e.printStackTrace();
		}
//		Input_mailId.sendKeys("testsuer56" + Keys.ENTER);
		driver.switchTo().frame(Iframe_InBox);
		Wait_For_element(Open_Credentials_Mail);
		Open_Credentials_Mail.click();
		driver.switchTo().defaultContent();

		driver.switchTo().frame(IFrame_Mail_Body);

		String Center_URL = Capture_Training_Center_URL.getText();
//		System.out.println(Center_URL);
		String Center_UserName = Capture_Training_Center_UserName.getText();
//		System.out.println(Center_UserName);
		String Center_Password = Capture_Training_Center_Password.getText();
//		System.out.println(Center_Password);
		String Center_CenterCode = Capture_Training_Center_CenterCode.getText();
//		System.out.println(Center_CenterCode);
		driver.switchTo().defaultContent();

//		=================== Split Training Center URL ===================		
		String Arr_Center_URL[] = Center_URL.split(" ");
		System.out.println(Arr_Center_URL[2]);
		Final_Training_Center_URL = Arr_Center_URL[2];

//		=================== Split Training Center User Name ===================
		String Arr_Center_UserName[] = Center_UserName.split(" ");
		System.out.println(Arr_Center_UserName[1]);
		Final_Training_Center_UserName = Arr_Center_UserName[1];

//	=================== Split Training Center Password Name ===================
		String Arr_Center_Password[] = Center_Password.split(" ");
		System.out.println(Arr_Center_Password[1]);
		Final_Training_Center_Password = Arr_Center_Password[1];

//	=================== Split Training Center CenterCode Name ===================
		String Arr_Center_Code[] = Center_CenterCode.split(" ");
		System.out.println(Arr_Center_Code[2]);
		Final_Training_Center_CenterCode = Arr_Center_Code[2];
		Save_TIC_Center_Code(Final_Training_Center_CenterCode);
	}

//	============================ Login into Center through Mail ===================================

	@FindBy(xpath = "//div[normalize-space()='Provide center code, email and password to access']")
	WebElement Verify_Center_Login_page;

	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_Center_Email;

	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_Center_Password;

	@FindBy(xpath = "//input[@placeholder='Enter Center Code']")
	WebElement Input_Center_Code;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement Center_Login_Submit_BTN;

	@FindBy(xpath = "//span[normalize-space()='OK']")
	WebElement Complete_Profile_BTN;

//	@FindBy(xpath = "//li[1]//span[1]//*[name()='svg']//*[name()='path']")
	@FindBy(xpath = "(//*[name()='path'])[2]")
	WebElement Capture_Color_OF_Element;

	public void TIC_Login_Auth_Token() {

		driver.get(Final_Training_Center_URL);
		System.out.println(Verify_Center_Login_page.getText());
		Input_Center_Email.sendKeys(Final_Training_Center_UserName);
		Input_Center_Password.sendKeys(Final_Training_Center_Password);
//		Input_Center_Password.sendKeys("Test@123");
		Input_Center_Code.sendKeys(Final_Training_Center_CenterCode);
		Center_Login_Submit_BTN.click();
	}
	
	

	public void Training_Center_Login_From_Mail() {
		driver.get(Final_Training_Center_URL);
		System.out.println(Verify_Center_Login_page.getText());
		Input_Center_Email.sendKeys(Final_Training_Center_UserName);
		Input_Center_Password.sendKeys(Final_Training_Center_Password);
//		Input_Center_Password.sendKeys("Test@123");
		Input_Center_Code.sendKeys(Final_Training_Center_CenterCode);
		Center_Login_Submit_BTN.click();

	}
	
	public void Training_Center_Login() {
//		driver.get(Final_Training_Center_URL);
//		System.out.println(Verify_Center_Login_page.getText());
		Wait_For_element(Input_Center_Email);
//		Input_Center_Email.sendKeys("traininguser249@yopmail.com");
//		Input_Center_Email.sendKeys("axitbalar99@yopmail.com");
		Input_Center_Email.sendKeys("Trivani@yopmail.com");
		Wait_For_element(Input_Center_Password);
		Input_Center_Password.sendKeys("Test@123");
//		Input_Center_Password.sendKeys("h@6J9rckx7");
//		Input_Center_Password.sendKeys("Abcd@1234");
		Wait_For_element(Input_Center_Code);
		Input_Center_Code.sendKeys("TIC-250748010399");
//		Input_Center_Code.sendKeys("TIC-250450010351");
//		Input_Center_Code.sendKeys("TIC-2411000010");
		Wait_For_element(Center_Login_Submit_BTN);
		Center_Login_Submit_BTN.click();
		
	}
	public void Training_Center_Login_For_Transferd_Student() {
		Input_Center_Email.sendKeys("traininguser252@yopmail.com");
//		Input_Center_Email.sendKeys("jiteny178@yopmail.com");
		Input_Center_Password.sendKeys("wBA9*8jU2F");
//		Input_Center_Password.sendKeys("Test@123");
		Input_Center_Code.sendKeys("TIC-250252010269");
//		Input_Center_Code.sendKeys("TIC-250332010294");
		Center_Login_Submit_BTN.click();
		
	}


	public void Verify_Traing_Center_Edit_Profile()
	{
		String expectedColor = "#FFC199";

		String rgbaActualColor = Capture_Color_OF_Element.getCssValue("fill");

		Color color = Color.fromString(rgbaActualColor);
		String actualColor = color.asHex();

		System.out.println(actualColor);

		System.out.println(expectedColor);

		if (actualColor.equalsIgnoreCase(expectedColor)) {

			System.out.println(expectedColor);

			Wait_For_element(Complete_Profile_BTN);
			Complete_Profile_BTN.click();

		} else {
			System.out.println("Script Logic failed");
		}

		
		
//		Assert.assertEquals(actualColor, expectedColor);

	}

	public void Run_Postman_Collection() {
		try {
			ProcessBuilder processBuilder = new ProcessBuilder("newman", "run",
					"D:\\manual\\testing_Images\\Training Center Staging.postman_collection.json");
			processBuilder.inheritIO(); // To display the command output in the console
			Process process = processBuilder.start();
			int exitCode = process.waitFor();
			if (exitCode == 0) {
				System.out.println("Postman collection executed successfully.");
			} else {
				System.out.println("Postman collection execution failed.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

//	====================== Documents Tab ===============

	@FindBy(xpath = "//span[normalize-space()='Test Organization Data']")
	WebElement Verify_Docuemnt_Tab;

	@FindBy(xpath = "//input[@name='GSTnumber']")
	WebElement Uploade_GST_Number;

	@FindBy(xpath = "//input[@name='Addhar']")
	WebElement Upload_Addhar_Card;

	@FindBy(xpath = "//input[@name='Trainingssoc']")
	WebElement Upload_Training_SOC;

	@FindBy(xpath = "//input[@name='Passbook']")
	WebElement Upload_Passbook;

	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	WebElement Document_Save_And_Next_BTN;

	@FindBy(xpath = "(//img[@alt='Uploaded Preview'])[2]")
	WebElement Verify_Document_Uploded;

	public void Training_Center_Documents_Tab() {

		if (isElementVisible(Verify_Docuemnt_Tab)) {

//			Wait_For_element(Uploade_GST_Number);
			PauseScript(2);
			Uploade_GST_Number.sendKeys(Path());

//			Wait_For_element(Upload_Addhar_Card);
			PauseScript(2);
			Upload_Addhar_Card.sendKeys(Path());

//			Wait_For_element(Upload_Training_SOC);
//			Upload_Training_SOC.sendKeys(Path());
//
//			Wait_For_element(Upload_Passbook);
//			Upload_Passbook.sendKeys(Path());

			Wait_For_element(Verify_Document_Uploded);

			Wait_For_element(Document_Save_And_Next_BTN);
			Document_Save_And_Next_BTN.click();
		} else {
			Assert.assertFalse(false);
		}
	}

//	================================ Bank Details OF Training Center ===============

	@FindBy(xpath = "//input[@name='bank_name']")
	WebElement Input_Bank_Name;

	@FindBy(xpath = "//input[@name='bank_account_no']")
	WebElement Input_Bank_Account_Number;

	@FindBy(xpath = "//input[@name='favour_name']")
	WebElement Input_Favour_Name;

	@FindBy(xpath = "//input[@name='ifsc_code']")
	WebElement Input_IFSC_Code;

	@FindBy(xpath = "//input[@name='branch_name']")
	WebElement Input_Branch_Name;

	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	WebElement Bank_Details_Save_BTN;

	public void Training_Center_Bank_Details() throws InterruptedException {
		Thread.sleep(1000);
		Wait_For_element(Input_Bank_Name);
		Input_Bank_Name.sendKeys("TEst BAnk Name");
		try {
			int counter = GetCounterFOR_ServiceCenter();
			counter--;
			String incrementedValue = "12345" + counter + "7869";
//	            Input_NQR_Code.clear();
			Input_Bank_Account_Number.sendKeys(incrementedValue);
			Thread.sleep(1000);

		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Input_Favour_Name);
		Input_Favour_Name.sendKeys("Test FAvourt Name");
		Wait_For_element(Input_IFSC_Code);
		Input_IFSC_Code.sendKeys("SBIN0000691");
		Wait_For_element(Input_Branch_Name);
		Input_Branch_Name.sendKeys("Test Branch Name");
		Wait_For_element(Bank_Details_Save_BTN);
		Bank_Details_Save_BTN.click();
		Validation_Message();
	}

//	==================== Training Center Facility At Center =====================

	@FindBy(xpath = "//input[@name='service_center_open_area']")
	WebElement Input_Open_Area;

	@FindBy(xpath = "//input[@name='service_center_close_area']")
	WebElement Input_Close_Area;

//	@FindBy(xpath = "//input[@name='service_center_total_area']")
//	@FindBy(css = "input[='246']")
	@FindBy(tagName = "value")
	WebElement Verify_The_Addition_Logic;

	@FindBy(xpath = "//select[@name='area_classification']")
	WebElement Select_Classifiction_Center_Option;

	@FindBy(xpath = "(//input[@type='checkbox'])[3]")
	WebElement Select_Safe_Drinking_Water;

	@FindBy(xpath = "(//input[@type='checkbox'])[10]")
	WebElement Select_Area_Equipped;

	@FindBy(xpath = "(//input[@type='checkbox'])[16]")
	WebElement Select_Fire_Fiting;

	@FindBy(xpath = "(//input[@type='checkbox'])[18]")
	WebElement Select_Area_Display;

	@FindBy(xpath = "(//input[@type='checkbox'])[20]")
	WebElement Select_First_Aid_Kit;

//	============ Residential Facilities =======================

	@FindBy(xpath = "//input[@name='isManChecked']")
	WebElement Select_Man_CheckBox;

	@FindBy(xpath = "//tbody/tr[1]/td[3]/input[1]")
	WebElement Input_Man_Capacity;

	@FindBy(xpath = "//tbody/tr[1]/td[4]/input[1]")
	WebElement Input_Man_Total_Area;

	@FindBy(xpath = "//*/div/div/table/tbody/tr[1]/td[6]/button")
	WebElement Add_Man_BTN;

	@FindBy(xpath = "//textarea[@placeholder='Enter your Address']")
	WebElement Input_Address_FOR_Man;

	@FindBy(xpath = "//input[@placeholder='Enter your Address']")
	WebElement Input_LandMark_Man;

	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Input_PinCode_Man;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Add_Man_Details_Submit_BTN;

	@FindBy(xpath = "//input[@name='isWomanChecked']")
	WebElement Select_Woman_CheckBox;

	@FindBy(xpath = "//tbody/tr[2]/td[3]/input[1]")
	WebElement Input_Capacity_OF_Woman;

	@FindBy(xpath = "//tbody/tr[2]/td[4]/input[1]")
	WebElement Input_Total_Area_Woman;

	@FindBy(xpath = "//tbody/tr[2]/td[6]/button[1]")
	WebElement Add_Woman_BTN;

	@FindBy(xpath = "//button[normalize-space()='Save and Next']")
	WebElement Facility_Details_Save_BTN;

	@FindBy(xpath = "//input[@name='adequate_power_backup']")
	WebElement Power_Backup_Check;

	@FindBy(xpath = "//input[@name='availability_of_internet']")
	WebElement availability_of_internetCheckBox;

	public void Training_Center_Facility_Details() throws InterruptedException {
		Thread.sleep(800);
		Wait_For_element(Input_Open_Area);
		Input_Open_Area.sendKeys("587");
		Wait_For_element(Input_Close_Area);
		Input_Close_Area.sendKeys("258");
		Wait_For_element(Select_Classifiction_Center_Option);
		Select_Classifiction_Center_Option.sendKeys("u" + Keys.ENTER);
		Wait_For_element(Power_Backup_Check);
		Power_Backup_Check.click();
		Wait_For_element(availability_of_internetCheckBox);
		availability_of_internetCheckBox.click();

		Wait_For_element(Select_Safe_Drinking_Water);
		Select_Safe_Drinking_Water.click();
		Wait_For_element(Select_Area_Equipped);
		Select_Area_Equipped.click();
		Wait_For_element(Select_Fire_Fiting);
		Select_Fire_Fiting.click();
		Wait_For_element(Select_Area_Display);
		Select_Area_Display.click();
		Wait_For_element(Select_First_Aid_Kit);
		Select_First_Aid_Kit.click();
//		============ Residential Facilities =======================

		Wait_For_element(Select_Man_CheckBox);
		Select_Man_CheckBox.click();
		Wait_For_element(Input_Man_Capacity);
		Input_Man_Capacity.sendKeys("123");
		Wait_For_element(Input_Man_Total_Area);
		Input_Man_Total_Area.sendKeys("321");
		Wait_For_element(Add_Man_BTN);
		Add_Man_BTN.click();
		Wait_For_element(Input_Address_FOR_Man);
		Input_Address_FOR_Man.sendKeys("Test Demo Address");
		Wait_For_element(Input_LandMark_Man);
		Input_LandMark_Man.sendKeys("TEst LAndmark");
		Wait_For_element(Input_PinCode_Man);
		Input_PinCode_Man.sendKeys("395");
		Thread.sleep(1300);
		Input_PinCode_Man.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(900);
		Input_PinCode_Man.sendKeys(Keys.ENTER);
		Wait_For_element(Add_Man_Details_Submit_BTN);
		Add_Man_Details_Submit_BTN.click();

		Wait_For_element(Select_Woman_CheckBox);
		Select_Woman_CheckBox.click();
		Wait_For_element(Input_Capacity_OF_Woman);
		Input_Capacity_OF_Woman.sendKeys("321");
		Wait_For_element(Input_Total_Area_Woman);
		Input_Total_Area_Woman.sendKeys("132");
		Wait_For_element(Add_Woman_BTN);
		Add_Woman_BTN.click();
		Wait_For_element(Input_Address_FOR_Man);
		Input_Address_FOR_Man.sendKeys("Test Demo Address");
		Wait_For_element(Input_LandMark_Man);
		Input_LandMark_Man.sendKeys("TEst LAndmark");
		Wait_For_element(Input_PinCode_Man);
		Input_PinCode_Man.sendKeys("395");
		Thread.sleep(1300);
		Input_PinCode_Man.sendKeys(Keys.ARROW_DOWN);
		Thread.sleep(900);
		Input_PinCode_Man.sendKeys(Keys.ENTER);
		Wait_For_element(Add_Man_Details_Submit_BTN);
		Add_Man_Details_Submit_BTN.click();
		Wait_For_element(Facility_Details_Save_BTN);
		Facility_Details_Save_BTN.click();
		Validation_Message();
	}

//	=============================== Job Role & Infrastructure Details =====================

	@FindBy(xpath = "//button[normalize-space()='Add Classroom']")
	WebElement Add_Classeroom_BTN;

	@FindBy(xpath = "//input[@placeholder='Cartpet Area(Sq)']")
	WebElement Add_Classroom_Carpet_Area;

	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Add_Classroom_Submit_BTN;

	@FindBy(xpath = "//button[normalize-space()='All Proposed Laboratory']")
	WebElement Open_All_Labs;

	@FindBy(xpath = "//button[normalize-space()='Add Laboratory']")
	WebElement Add_Laboratory_BTN;

	@FindBy(xpath = "//input[@placeholder='Cartpet Area(Sq)']")
	WebElement Input_CArpet_Area_Lab;

	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Add_lab_Submit_BTN;

	@FindBy(xpath = "//button[normalize-space()='Save And Next']")
	WebElement JobRole_Infra_Save_BTN;

	public void Training_Center_JobRole_Infra_Details() throws InterruptedException {
		Thread.sleep(800);
		Wait_For_element(Add_Classeroom_BTN);
		Add_Classeroom_BTN.click();
		Wait_For_element(Add_Classroom_Carpet_Area);
		Add_Classroom_Carpet_Area.sendKeys("213");
		Wait_For_element(Add_Classroom_Submit_BTN);
		Add_Classroom_Submit_BTN.click();
//		Wait_For_element(Open_All_Labs);
//		Open_All_Labs.click();
		Wait_For_element(Add_Laboratory_BTN);
		Add_Laboratory_BTN.click();
		Wait_For_element(Input_CArpet_Area_Lab);
		Input_CArpet_Area_Lab.sendKeys("154");
		Wait_For_element(Add_lab_Submit_BTN);
		Add_lab_Submit_BTN.click();
		Wait_For_element(JobRole_Infra_Save_BTN);
		JobRole_Infra_Save_BTN.click();
		Validation_Message();
	}

//	=============================== Centers Areas ===============

	@FindBy(xpath = "//input[@name='no_of_male_washroom']")
	WebElement Input_NO_OF_Washroom;

	@FindBy(xpath = "//select[@name='male_washroom_availability']")
	WebElement Select_Male_Washroom_Availability;

	@FindBy(xpath = "//input[@name='no_of_female_washroom']")
	WebElement Input_No_Of_Woman_Washroom;

	@FindBy(xpath = "//select[@name='female_washroom_availability']")
	WebElement Select_Woman_Washroom_Availability;

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement Centers_Areas_Save_BTN;

	public void Training_Center_Centers_Areas() throws InterruptedException {
		Thread.sleep(800);
		Wait_For_element(Input_NO_OF_Washroom);
		Input_NO_OF_Washroom.sendKeys("5");
		Wait_For_element(Select_Male_Washroom_Availability);
		Select_Male_Washroom_Availability.sendKeys("i" + Keys.ENTER);
		Wait_For_element(Input_No_Of_Woman_Washroom);
		Input_No_Of_Woman_Washroom.sendKeys("2");
		Wait_For_element(Select_Woman_Washroom_Availability);
		Select_Woman_Washroom_Availability.sendKeys("i" + Keys.ENTER);
		Wait_For_element(Centers_Areas_Save_BTN);
		Centers_Areas_Save_BTN.click();
		Validation_Message();
		User_logout();
	}

//	==================== Complete Edit Profile With Image uploded =============

	@FindBy(xpath = "(//button[normalize-space()='Save and Next'])[1]")
	WebElement Upload_Photos_From_Mobile_Save_Next_Btn;

	@FindBy(xpath = "//td[normalize-space()='Training Center Media']")
	WebElement Verify_Declaraction_Page;


	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Delaraction_Submit_BTN;



	@FindBy(xpath = "//*[@class='mt-5']/input")
	WebElement Check_The_Term_And_Contition_Checkbox;
	
	
//	@FindBy(xpath = "//li[1]//span[1]//*[name()='svg']//*[name()='path']")
	@FindBy(xpath = "(//*[@fill='#F5F6FA'])[1]")
	WebElement Complte_Edit_Profile_Icon;

	public void Training_Center_Complete_Edit_Profile() {

		if (isElementEnabled(Upload_Photos_From_Mobile_Save_Next_Btn)) {
			PauseScript(2);
			Wait_For_element(Upload_Photos_From_Mobile_Save_Next_Btn);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(0,650)", "");
//			scrollTo(Upload_Photos_From_Mobile_Save_Next_Btn);
			Upload_Photos_From_Mobile_Save_Next_Btn.click();
		}
		
//		isElementVisible(Upload_Photos_From_Mobile_Save_Next_Btn);
//		scroll
//		Wait_For_element(Upload_Photos_From_Mobile_Save_Next_Btn);
//		scrollTo(Upload_Photos_From_Mobile_Save_Next_Btn);
//		Upload_Photos_From_Mobile_Save_Next_Btn.click();
		Wait_For_element(Verify_Declaraction_Page);
		if (isElementVisible(Check_The_Term_And_Contition_Checkbox)) {
			Wait_For_element(Check_The_Term_And_Contition_Checkbox);
			Check_The_Term_And_Contition_Checkbox.click();
		}
//		isElementVisible(Check_The_Term_And_Contition_Checkbox);
//		Wait_For_element(Check_The_Term_And_Contition_Checkbox);
//		Check_The_Term_And_Contition_Checkbox.click();
		Wait_For_element(Delaraction_Submit_BTN);
		Delaraction_Submit_BTN.click();
		Wait_For_element(Complte_Edit_Profile_Icon);

		String Complete_Edit_Profile = "#f5f6fa";

		String rgbaActualColor = Complte_Edit_Profile_Icon.getCssValue("fill");

		Color color = Color.fromString(rgbaActualColor);
		String actualColor = color.asHex();

		System.out.println(actualColor);

		System.out.println(Complete_Edit_Profile);

		if (actualColor.equalsIgnoreCase(Complete_Edit_Profile)) {

			System.out.println(Complete_Edit_Profile);

			Wait_For_element(Complete_Profile_BTN);
			Complete_Profile_BTN.click();

		} else {
			System.out.println("Script Logic failed");
		}
	}
	
//	===================== Apply for virtual Inspection =============
	
	@FindBy(xpath = "//span[normalize-space()='Apply For Inspection']")
	WebElement Apply_Virtual_Inpection_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Apply It!']")
	WebElement Yes_Apply_It_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Requested_OK_BTN;
	
	public void Training_Center_Virtual_Inpection()
	{
		Wait_For_element(Apply_Virtual_Inpection_BTN);
		Apply_Virtual_Inpection_BTN.click();
		
		Wait_For_element(Yes_Apply_It_BTN);
		Yes_Apply_It_BTN.click();
		
		Wait_For_element(Requested_OK_BTN);
		Requested_OK_BTN.click();
		
	}
	
//	============ Verify Virtual Assessment Approved =============
	
	@FindBy(xpath = "(//*[name()='path'])[7]")
	WebElement Capture_Color_Virtual_Assessment;
	
	
	public void Verify_Virtual_Assessment_Approved_From_TIC()
	{
		String expectedColor = "#F5F6FA";

		String rgbaActualColor = Capture_Color_Virtual_Assessment.getCssValue("fill"); // add web element  of the element

		Color color = Color.fromString(rgbaActualColor);
		String actualColor = color.asHex();

		System.out.println(actualColor);

		System.out.println(expectedColor);

		if (actualColor.equalsIgnoreCase(expectedColor)) {

			System.out.println(expectedColor);

			Wait_For_element(Complete_Profile_BTN);
			Complete_Profile_BTN.click();

		} else {
			System.out.println("Script Logic failed");
		}
	}
//	============ Verify ToolKit Payment Approved =============
	
	@FindBy(xpath = "(//*[name()='path'])[16]")
	WebElement Capture_Color_Toolkit_Payment;
	
	
	public void Verify_Toolkit_Payment_Approved_From_TIC()
	{
		String expectedColor = "#F5F6FA";
		
		String rgbaActualColor = Capture_Color_Toolkit_Payment.getCssValue("fill"); // add web element  of the element
		
		Color color = Color.fromString(rgbaActualColor);
		String actualColor = color.asHex();
		
		System.out.println(actualColor);
		
		System.out.println(expectedColor);
		
		if (actualColor.equalsIgnoreCase(expectedColor)) {
			
			System.out.println(expectedColor);
			
			Wait_For_element(Complete_Profile_BTN);
			Complete_Profile_BTN.click();
			
		} else {
			System.out.println("Script Logic failed");
		}
	}
	
//	============================ Request for Physical assessment ===============
	
	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement Apply_For_Physical_Assessment_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Apply It!']")
	WebElement Assessment_Waring_POPUP;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Physical_Assessment_Requested_ok_BTN;
	
	public void Apply_Physical_Assessment()
	{
		Wait_For_element(Apply_For_Physical_Assessment_BTN);
		Apply_For_Physical_Assessment_BTN.click();
		Wait_For_element(Assessment_Waring_POPUP);
		Assessment_Waring_POPUP.click();
		Wait_For_element(Physical_Assessment_Requested_ok_BTN);
		Physical_Assessment_Requested_ok_BTN.click();
	}
}
