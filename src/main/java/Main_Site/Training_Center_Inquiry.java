package Main_Site;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Inquiry extends abstractClass {

	public WebDriver driver;

	public Training_Center_Inquiry(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;

	}

	@FindBy(xpath = "//*[@id=\"type\"]")
	WebElement Open_Center_Type_DropDown;

	@FindBy(xpath = "//option[@value='TRAINING_CENTER_AND_SERVICE_CENTER']")
	WebElement Select_Center_Option;

	@FindBy(xpath = "//input[@id='organization_name']")
	WebElement Input_Organization_Name;

	@FindBy(xpath = "//input[@id='owner_name']")
	WebElement Input_Full_Name;

	@FindBy(xpath = "//input[@id='designation']")
	WebElement Input_designation;

	@FindBy(xpath = "//input[@id='whatsapp_no']")
	WebElement Input_Phone_Of_Center;

	@FindBy(xpath = "//input[@id='phone_no']")
	WebElement Input_Phone_No;

	@FindBy(xpath = "//input[@id='email']")
	WebElement Input_Email;

	@FindBy(xpath = "//textarea[@id='address']")
	WebElement Input_Address;

	@FindBy(xpath = "//span[@role='combobox']")
	WebElement Input_PinCode;

	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement PinCode_Search;

	@FindBy(xpath = "(//select[@id='reference'])[1]")
	WebElement Open_Reference_DropDown;

	@FindBy(xpath = "//option[@value='SOCIAL_MEDIA']")
	WebElement Select_Reference_Option;

	@FindBy(xpath = "//*[@id=\"tic_inquiry\"]/div[1]/div[2]/div/div[11]")
	WebElement Open_Click;

//	@FindBy(xpath = "//input[@id='valid_first_form']")
	@FindBy(xpath = "//*[@id=\"valid_first_form\"]")
	WebElement Inquiry_Submit_BTN;

	@FindBy(xpath = "//h2[contains(text(),'About NSIC HAYASA – Nirbhar Kaushal')]")
	WebElement Verify_Home_Page;

//	@FindBy(xpath = "//div[contains(text(),'This pincode is already occupied for TRAINING CENT')]")
	@FindBy(xpath = "//div[@id='toast-container']")
	WebElement Unique_Pincode_Error;

	@FindBy(xpath = "//label[@id='pin_code_id-error']")
	WebElement Pincode_list_Empty;

	@FindBy(xpath = "//body/div/div[1]")
	WebElement Loder;

	@FindBy(xpath = "//*[@class='Toastify__toast-container Toastify__toast-container--top-right']//div//button")
	WebElement validation_Remove;
	
	@FindBy(xpath = "//input[@id='login']")
	WebElement Input_Mail;

	@FindBy(xpath = "//iframe[@id='ifmail']")
	WebElement Iframe;
//	================================= Add Service center From Website ======================

//	@FindBy(xpath = "//input[@id='login']")
//	WebElement Input_Mail;
//
//	@FindBy(xpath = "//iframe[@id='ifmail']")
//	WebElement Iframe;

	@FindBy(xpath = "//a[normalize-space()='Click here']")
	WebElement Open_Attached_Link;

//	========== Add Details in hayasa website ======

	@FindBy(xpath = "//input[@id='mobile_no']")
	WebElement Input_Mobile_Number;

	@FindBy(xpath = "//input[@id='establishment_year']")
	WebElement Input_Establishment_Year;

	@FindBy(xpath = "//select[@id='nature_business_id']")
	WebElement Select_Nature_OF_Business;

	@FindBy(xpath = "//input[@id='telephone_no']")
	WebElement Input_Telephone_Number;

	@FindBy(xpath = "//input[@id='contact_person_name']")
	WebElement Input_Contact_Person_Name;

	@FindBy(xpath = "//input[@id='owner_age']")
	WebElement Input_Owner_Age;

	@FindBy(xpath = "//input[@id='owner_qualification']")
	WebElement Input_Owner_Qualification;

	@FindBy(xpath = "//input[@id='owner_experience']")
	WebElement Input_Owner_Experience;

	@FindBy(xpath = "//select[@id='owner_document']")
	WebElement Select_Owner_Document;

	@FindBy(xpath = "//input[@id='owner_attachment']")
	WebElement Upload_Owner_Attachment;

//	@FindBy(xpath = "//a[@id='addOwner']")
	@FindBy(xpath = "//*[@id=\"addOwner\"]")
	WebElement Add_Owner_BTN;

//	@FindBy(xpath = "//input[@id='valid_first_form']")
	@FindBy(xpath = "//input[@value='Save & Continue']")
	WebElement Save_And_Countinue_BTN;

	@FindBy(xpath = "//input[@id='otp_verify']")
	WebElement Input_OTP;

	@FindBy(xpath = "//input[@value='SUBMIT']")
	WebElement Submit_OTP_BTN;

	@FindBy(xpath = "//input[@name='term_condition']")
	WebElement Term_Condition_CheckBox;

//	@FindBy(xpath = "//a[normalize-space()='Pay Now']")
	@FindBy(xpath = "//*[@id='paynow']")
	WebElement Pay_Now_BTN;

//	==================== payment Methos ================

	@FindBy(xpath = "(//input[@name='card[number]'])[1]")
	WebElement Input_Card_Number;

	@FindBy(xpath = "//input[@placeholder='MM / YY']")
	WebElement Input_Expiry_Date;

	@FindBy(xpath = "//input[@placeholder='***']")
	WebElement Input_CVV;

	@FindBy(xpath = "(//input[@name='card[name]'])[1]")
	WebElement Input_CardHolder_Name;

	@FindBy(xpath = "//button[@id='pay-now']")
	WebElement Razor_pay_Now_BTN;

	@FindBy(xpath = "//button[@id='submit-action']")
	WebElement Razor_Ammount_Pay_BTN;

	@FindBy(xpath = "//button[normalize-space()='Success']")
	WebElement Payment_Success_BTN;

	@FindBy(xpath = "//*[@id='proceed-button']")
	WebElement Send_AnyWay_BTN;

//	================== Payment Success Message ========

	@FindBy(xpath = "//h2[normalize-space()='Your payment was successful']")
	WebElement Verify_Payment_Success_Message;

	@FindBy(xpath = "//img[@alt='Uploaded File']")
	WebElement Verify_iamge_Displays;

	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Message;

//	@FindBy(xpath = "//div[contains(text(),'Thank You for Your Inquiry – Welcome to HAYASA E-M')]")
//	@FindBy(xpath = "//div[contains(text(),'Thank You for Your Inquiry for Hayasa Service Cent')]")
//	WebElement Match_Inquiryu_Mail;

	@FindBy(xpath = "//h4[normalize-space()='Payment Option']")
	WebElement VErify_Paymrnt_Page;

	@FindBy(xpath = "//p[normalize-space()='You can now resend the OTP.']")
	WebElement ResendOTP_Verify;

	@FindBy(xpath = "(//p[contains(text(),'Waiting for')])[1]")
	WebElement waiting_For_Seconds;

//	@FindBy(xpath = "//a[normalize-space()='Click here']")
//	WebElement Open_Attached_Link;

//	@FindBy(xpath = "//div[contains(text(),'Thank You for Your Inquiry – Welcome to HAYASA E-M')]")
	@FindBy(xpath = "//div[normalize-space()='Thank You for Your Inquiry for Hayasa Service Center cumIncubation Center (HSIC)']")
	WebElement Match_Inquiryu_Mail;

	String Pincode_Error_Validation = "This pincode is already occupied for SERVICE CENTER, no new SERVICE CENTER opening is available in this location.";

	String Pincode_Empty_Error = "No results found";
//	String Tost_Message = "This pincode is already occupied for SERVICE CENTER, no new SERVICE CENTER opening is available in this location";
//	String Tost_Conti_Message = "constituency is not found select another pincode.";

	String Tost_Message = "This pincode is already occupied for TRAINING CENTER AND SERVICE CENTER, no new TRAINING CENTER AND SERVICE CENTER opening is available in this location.";
	String Tost_Conti_Message = "constituency is not found select another pincode.";
	public void Inquiry_details() throws InterruptedException {
		
		int pincode = Get_Last_Used_PinCode();
		int training_Center_Pin = getcountfor_training_Cen();
		
		for (int i = pincode; i <= 999999; i++) {
			training_Center_Pin++;
			driver.navigate().to("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/tic-inquiry");
			Open_Center_Type_DropDown.click();
			Thread.sleep(300);
			Select_Center_Option.click();
			Input_Organization_Name.sendKeys("Test Organization Data");
			Input_Full_Name.sendKeys("Test Demo");
			Input_designation.sendKeys("Test Designation");
			Input_Phone_Of_Center.sendKeys("9876553215");
			Input_Phone_No.sendKeys("6549573214");
			try {
				
				String incrementedValue = "traininguser" + training_Center_Pin + "@yopmail.com";
//		            Input_NQR_Code.clear();
				Input_Email.sendKeys(incrementedValue);
				Thread.sleep(1000);
				
			} catch (Exception e) {
				e.printStackTrace();
			}
//		Input_Email.sendKeys("@yopmail.com");
			Wait_For_element(Input_Address);
			Input_Address.sendKeys("Test Demo Address");
			PauseScript(2);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", Input_Address);
			PauseScript(2);
			Open_Reference_DropDown.click();
			Thread.sleep(300);
			Select_Reference_Option.click();

			Open_Click.click();
			Thread.sleep(800);

			String Pc = Integer.toString(i);
			Thread.sleep(800);
			Input_PinCode.click();
			Thread.sleep(900);
//			PinCode_Search.sendKeys("854334");
			PinCode_Search.sendKeys(Pc);
			Thread.sleep(800);
			PinCode_Search.sendKeys(Keys.ARROW_DOWN);
			PauseScript(500);
			PinCode_Search.sendKeys(Keys.ENTER);
//			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("scroll(0, 600)");
			Thread.sleep(800);
			Inquiry_Submit_BTN.click();
//			Thread.sleep(1000);
			System.out.println("pincode is: " + Pc);
//			Thread.sleep(1500);
			
//			boolean flag = ;
//			System.out.println(Pincode_list_Empty.getText());			
			if (isElementVisible(Pincode_list_Empty)) {
                System.out.println("pincode list is empty");
                continue;
            } else {
				System.out.println("inquiry submited");
			}
				
				
			if (isElementVisible(Verify_Home_Page)) {
				System.out.println(Verify_Home_Page.getText());
				save_countfor_training_Cen(training_Center_Pin);
			}else {
				System.out.println("system got failed because ");
			}
			
			
			// Open a new tab using JavascriptExecutor
			((JavascriptExecutor) driver).executeScript("window.open()");

			// Switch to the new tab
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(1));

			// Navigate to a different URL in the new tab
			driver.get("https://yopmail.com/en/");

			try {
				int training_Center = getcountfor_training_Cen();
//				training_Center--;
				String incrementedValue = "traininguser" + training_Center + Keys.ENTER;
//		            Input_NQR_Code.clear();
				Input_Mail.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
				Input_Mail.sendKeys(incrementedValue);
				Thread.sleep(1000);
				
			} catch (Exception e) {
				e.printStackTrace();
			}

//			Input_Mail.sendKeys(Keys.LEFT_CONTROL + "a");
//			Input_Mail.sendKeys("testsuer" + counter + Keys.ENTER);

			driver.switchTo().frame(Iframe);
			if (Match_Inquiryu_Mail.getText().equals(Match_Inquiryu_Mail.getText())) {

				Wait_For_element(Match_Inquiryu_Mail);
				Match_Inquiryu_Mail.click();
			}
			Open_Attached_Link.click();
			driver.switchTo().defaultContent();

			ArrayList<String> tab = new ArrayList<String>(driver.getWindowHandles());
			driver.switchTo().window(tab.get(2));

//			Wait_For_element(Unique_Pincode_Error);
//			System.out.println(Unique_Pincode_Error);
			
			if (isElementVisible(Unique_Pincode_Error)) {
				Unique_Pincode_Error.getText().contains(Pincode_Error_Validation);
				Unique_Pincode_Error.click();
				System.out.println("Continue For pincode is already used ");
//				driver.quit();
				
				driver.close();
				driver.switchTo().window(tabs.get(0));
			}else {
				System.out.println("loop Break" + " This Pincode is used:- " + Pc);
//				save_countfor_training_Cen(training_Center_Pin);
				Save_Last_Used_PinCode(i);
				Input_Mobile_Number.sendKeys("6549573214" + Keys.TAB);
				Thread.sleep(3000);
				Wait_For_element(Input_Establishment_Year);
				Input_Establishment_Year.sendKeys("2022");
				Select_Nature_OF_Business.sendKeys("pp" + Keys.ENTER);
				Input_Telephone_Number.sendKeys("9876543215");
				Input_Contact_Person_Name.sendKeys("Demo Person");
				Thread.sleep(3000);
				Input_Owner_Age.sendKeys("52");
				Input_Owner_Qualification.sendKeys("Test Qualification");
				Input_Owner_Experience.sendKeys("12");
				Select_Owner_Document.sendKeys("a" + Keys.ENTER);
//				Wait_For_element(Upload_Owner_Attachment);
				Upload_Owner_Attachment.sendKeys(Path());
				Wait_For_element(Verify_iamge_Displays);
//			    Wait_For_element(Add_Owner_BTN);
				Thread.sleep(2000);
				Add_Owner_BTN.click();
				JavascriptExecutor jse = (JavascriptExecutor) driver;
				jse.executeScript("arguments[0].scrollIntoView()", Save_And_Countinue_BTN);
				Wait_For_element(Save_And_Countinue_BTN);
//			    wait.until(ExpectedConditions.eleme(Save_And_Countinue_BTN));
				Thread.sleep(2500);
				Save_And_Countinue_BTN.click();
				Thread.sleep(4000);
				Wait_For_element(Input_OTP);
				PauseScript(2);
				Input_OTP.sendKeys("123456");
				Wait_For_element(Submit_OTP_BTN);
				Submit_OTP_BTN.click();

//				Thread.sleep(2000);
				Wait_For_element(VErify_Paymrnt_Page);
				PauseScript(1);
				jse.executeScript("arguments[0].scrollIntoView()", Term_Condition_CheckBox);
				Thread.sleep(1500);
				Wait_For_element(Term_Condition_CheckBox);
				Term_Condition_CheckBox.click();
				Thread.sleep(2000);
				Pay_Now_BTN.click();
				Wait_For_element(Input_Card_Number);
				Input_Card_Number.sendKeys("5341092889612432");
				Input_Expiry_Date.sendKeys("1230");
				Input_CVV.sendKeys("123");
				Input_CardHolder_Name.sendKeys("Test name");
				Razor_pay_Now_BTN.click();
				Wait_For_element(Razor_Ammount_Pay_BTN);
				Razor_Ammount_Pay_BTN.click();
				Wait_For_element(Payment_Success_BTN);
				Payment_Success_BTN.click();
				Thread.sleep(2000);
				Wait_For_element(Send_AnyWay_BTN);
				Send_AnyWay_BTN.click();
				Wait_For_element(Verify_Payment_Success_Message);
				System.out.println(Verify_Payment_Success_Message.getText());

//				driver.close();
				driver.switchTo().window(tabs.get(0));
//				driver.close();
				break;
			}
			

		}

	}

}
