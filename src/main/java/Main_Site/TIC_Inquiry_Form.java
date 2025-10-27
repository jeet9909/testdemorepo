package Main_Site;

import java.util.ArrayList;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class TIC_Inquiry_Form extends abstractClass {

	public WebDriver driver;

	public TIC_Inquiry_Form(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;

	}

	@FindBy(xpath = "//*[@id=\"type\"]")
	WebElement Open_Center_Type_DropDown;

	@FindBy(xpath = "//option[@value='SERVICE_CENTER']")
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

	@FindBy(xpath = "//select[@id='reference']")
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
//	@FindBy(xpath = "//div[@class='toast-message']")
	@FindBy(xpath = "/html/body/div[6]/div/div[2]")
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

	@FindBy(xpath = "//a[normalize-space()='Click here']")
	WebElement Open_Attached_Link;

//	@FindBy(xpath = "//div[contains(text(),'Thank You for Your Inquiry – Welcome to HAYASA E-M')]")
	@FindBy(xpath = "//div[normalize-space()='Thank You for Your Inquiry for Hayasa Service Center cumIncubation Center (HSIC)']")
	WebElement Match_Inquiryu_Mail;

	String Pincode_Error_Validation = "This pincode is already occupied for SERVICE CENTER, no new SERVICE CENTER opening is available in this location.";

	String Pincode_Empty_Error = "No results found";
	String Tost_Message = "This pincode is already occupied for SERVICE CENTER, no new SERVICE CENTER opening is available in this location";
	String Tost_Conti_Message = "constituency is not found select another pincode.";

	public void Inquiry_details() throws InterruptedException {

		int pincode = Get_Last_Used_PinCode();

		for (int i = pincode; i <= 999999; i++) {
			driver.navigate().to("http://192.168.0.231/lmd-website-nilesh/tic-inquiry");
			Open_Center_Type_DropDown.click();
			Thread.sleep(300);
			Select_Center_Option.click();
			Input_Organization_Name.sendKeys("Test Organization Data");
			Input_Full_Name.sendKeys("Test Demo");
			Input_designation.sendKeys("Test Designation");
			Input_Phone_Of_Center.sendKeys("9876553215");
			Input_Phone_No.sendKeys("6549573214");
			try {
				int counter = GetCounterFOR_ServiceCenter();
				String incrementedValue = "testsuer" + counter + "@yopmail.com";
//	            Input_NQR_Code.clear();
				Input_Email.sendKeys(incrementedValue);
				Thread.sleep(1000);
				counter++;
				SaveCounterFOR_ServiceCenter(counter);
			} catch (Exception e) {
				e.printStackTrace();
			}
//		Input_Email.sendKeys("@yopmail.com");
			Input_Address.sendKeys("Test Demo Address");
			Open_Reference_DropDown.click();
			Thread.sleep(300);
			Select_Reference_Option.click();

			Open_Click.click();
			Thread.sleep(800);

			String Pc = Integer.toString(i);
			Thread.sleep(800);
			Input_PinCode.click();
			Thread.sleep(900);
			PinCode_Search.sendKeys(Pc);
			Thread.sleep(800);
			PinCode_Search.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
			JavascriptExecutor js = (JavascriptExecutor) driver;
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
            }
			
//			else {
//				System.out.println("inquiry submited");
//			}
				
				

			Wait_For_element(Verify_Home_Page);
			System.out.println(Verify_Home_Page.getText());

			// Open a new tab using JavascriptExecutor
			((JavascriptExecutor) driver).executeScript("window.open()");

			// Switch to the new tab
			ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
			driver.switchTo().window(tabs.get(1));

			// Navigate to a different URL in the new tab
			driver.get("https://yopmail.com/en/");

			try {
				int counter = GetCounterFOR_ServiceCenter();
				counter--;
				String incrementedValue = "testsuer" + counter + Keys.ENTER;
//		            Input_NQR_Code.clear();
				Input_Mail.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
				Input_Mail.sendKeys(incrementedValue);
//				Thread.sleep(1000);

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
				driver.switchTo().window(tabs.get(0));
			}else {
				System.out.println("loop Break" + " This Pincode is used:- " + Pc);
				Save_Last_Used_PinCode(i);
				driver.close();
				driver.switchTo().window(tabs.get(0));
				break;
			}
			
	

//			 if (Unique_Pincode_Error.getText().contains(Tost_Message) || Unique_Pincode_Error.getText().contains(Tost_Conti_Message) && Pincode_list_Empty.isDisplayed()) {
////				System.out.println(Unique_Pincode_Error.getText());
//				Unique_Pincode_Error.click();
//				System.out.println("Continue For pincode is already used ");
//			}

		}
//		Input_PinCode.click();
//		Thread.sleep(900);
//		PinCode_Search.sendKeys("365");
//		Thread.sleep(800);
//		PinCode_Search.sendKeys(Keys.ARROW_DOWN, Keys.ENTER);
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("scroll(0, 600)");
//		Thread.sleep(800);
//		Inquiry_Submit_BTN.click();
//		Thread.sleep(1000);
	}

}


