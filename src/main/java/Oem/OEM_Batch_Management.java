
package Oem;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Batch_Management extends abstractClass{
	
	private WebDriver driver;

	public OEM_Batch_Management(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

//	==================================== Add Batch =======================
	
	@FindBy(xpath = "//span[normalize-space()='Batch Management']")
	WebElement Batch_Managment_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Batch']")
	WebElement Add_Batch_BTN;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_Name_Training_Option;
	
	@FindBy(xpath = "//input[@name='training_venue_name']")
	WebElement Input_Training_Venue_Name;
	
	@FindBy(xpath = "//textarea[@name='training_venue_address']")
	WebElement Input_Address;
	
	@FindBy(xpath = "//input[@name='training_venue_contact_name']")
	WebElement Input_Contact_Person;
	
	@FindBy(xpath = "//input[@name='training_venue_contact_no']")
	WebElement Input_Contact_Number;
	
	@FindBy(xpath = "//input[@name='accommodation_venue_name']")
	WebElement Input_Accommodation_Venue_name;
	
	@FindBy(xpath = "//textarea[@name='accommodation_venue_address']")
	WebElement Input_Venue_Address;
	
	@FindBy(xpath = "//input[@name='accommodation_venue_contact_name']")
	WebElement Input_Venue_Comntact_Person;
	
	@FindBy(xpath = "//input[@name='accommodation_venue_contact_no']")
	WebElement Input_Venue_Contact_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Start Date']")
	WebElement Input_Date;
	
	@FindBy(xpath = "//input[@placeholder='Enter Maximum Number']")
	WebElement Input_Maximum_Number_OF_Participants;
	
	@FindBy(xpath = "//input[@placeholder='Enter Minimum Number']")
	WebElement Input_manimum_Number_OF_Participants;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter Additional Notes']")
	WebElement Input_Additional_Notes;
	
	@FindBy(xpath = "//input[@placeholder='Enter Registration close Days ']")
	WebElement Input_Registration_Close_Date;
	
	@FindBy(xpath = "//input[@placeholder='Enter Cancellation Policy Days ']")
	WebElement Input_Cancellation_Policy;
	
	@FindBy(xpath = "//input[@placeholder='Enter Reschedule Policy']")
	WebElement Input_Reschedule_Policy;
	
	@FindBy(xpath = "//input[@name='template_url']")
	WebElement Upload_Tarining_Template;
	
	@FindBy(xpath = "//button[@data-kt-batch-modal-action='submit']")
	WebElement Submit_Batch_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='View']")
	WebElement Verify_Image_Uploaded;
	
	public void Add_Batch() throws InterruptedException
	{
		Wait_For_element(Batch_Managment_Link);
		Batch_Managment_Link.click();
		Wait_For_element(Add_Batch_BTN);
		Add_Batch_BTN.click();
		Wait_For_element(Select_Name_Training_Option);
		Select_Name_Training_Option.sendKeys("new" + Keys.ARROW_DOWN + Keys.ENTER);
		Wait_For_element(Input_Training_Venue_Name);
		Input_Training_Venue_Name.sendKeys("Test Training Venue Name");
		Wait_For_element(Input_Address);
		Input_Address.sendKeys("Test Data Address");
		Wait_For_element(Input_Contact_Person);
		Input_Contact_Person.sendKeys("Demo Person");
		Wait_For_element(Input_Contact_Number);
		Input_Contact_Number.sendKeys("8976543215");
		Wait_For_element(Input_Accommodation_Venue_name);
		Input_Accommodation_Venue_name.sendKeys("Test Venue Name");
		Wait_For_element(Input_Venue_Address);
		Input_Venue_Address.sendKeys("Test Venue Address");
		Wait_For_element(Input_Venue_Comntact_Person);
		Input_Venue_Comntact_Person.sendKeys("Demo Venue Person");
		Wait_For_element(Input_Venue_Contact_Number);
		Input_Venue_Contact_Number.sendKeys("6549873125");
		Wait_For_element(Input_Date);
		Input_Date.sendKeys(DateMonth() + "2026");
		Wait_For_element(Input_Maximum_Number_OF_Participants);
		Input_Maximum_Number_OF_Participants.sendKeys("257");
		Wait_For_element(Input_manimum_Number_OF_Participants);
		Input_manimum_Number_OF_Participants.sendKeys("150");
		Wait_For_element(Input_Additional_Notes);
		Input_Additional_Notes.sendKeys("Test Additional Data");
		Wait_For_element(Input_Registration_Close_Date);
		Input_Registration_Close_Date.sendKeys("20");
		Wait_For_element(Input_Cancellation_Policy);
		Input_Cancellation_Policy.sendKeys("10");
		Wait_For_element(Input_Reschedule_Policy);
		Input_Reschedule_Policy.sendKeys("10");
		Wait_For_element(Upload_Tarining_Template);
		Upload_Tarining_Template.sendKeys("D:\\manual\\testing_Images\\TestImage.jpg");
		Wait_For_element(Verify_Image_Uploaded);
		Submit_Batch_BTN.click();
		Validation_Message();
	}

	
//	======================================== Edit Batch ==============================
	
	@FindBy(xpath = "//*[@id=\"kt_table_batches\"]/tbody/tr[1]/td[10]/label")
	WebElement Change_Status_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_table_batches\"]/tbody/tr[1]/td[11]/a")
	WebElement Batch_Action_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_table_batches\"]/tbody/tr[1]/td[11]/div/div[1]/a")
	WebElement Batch_Select_Edit_Option;
	
	
	
	public void Edit_Batch() throws InterruptedException
	{
		Wait_For_element(Batch_Action_BTN);
		Batch_Action_BTN.click();
		Wait_For_element(Batch_Select_Edit_Option);
		Batch_Select_Edit_Option.click();
		Wait_For_element(Input_Training_Venue_Name);
		Input_Training_Venue_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Training_Venue_Name.sendKeys("Test Automation Data");
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Submit_Batch_BTN);
		Wait_For_element(Submit_Batch_BTN);
		Submit_Batch_BTN.click();
		Validation_Message();
		Wait_For_element(Change_Status_BTN);
		Change_Status_BTN.click();
		Validation_Message();
	}
}
