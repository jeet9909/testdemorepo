package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Oem_Designation extends abstractClass{

	
	private WebDriver driver;


	public Oem_Designation(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
	
//	============================== Add Designation ===========================
	
	@FindBy(xpath = "//span[normalize-space()='Designations']")
	WebElement Designation_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Designation']")
	WebElement Add_Designation_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Deg_name;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	WebElement Input_Deg_Description;
	
	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Open_Department_DropDown;
	
	@FindBy(xpath = "//option[@value='68254883-9fae-4ad1-bd2b-95b40ed2016e']")
	WebElement Select_Department_Option;
	
	@FindBy(xpath = "//button[@data-kt-designations-modal-action='submit']")
	WebElement Desgnitaion_Submit_BTN;
	
	
	public void Add_Designation() throws InterruptedException
	{
		Wait_For_element(Designation_Link);
		Designation_Link.click();
		Wait_For_element(Add_Designation_BTN);
		Add_Designation_BTN.click();
		Wait_For_element(Input_Deg_name);
		Input_Deg_name.sendKeys("Test Designation");
		Wait_For_element(Input_Deg_Description);
		Input_Deg_Description.sendKeys("Test Demo Description");
		Wait_For_element(Open_Department_DropDown);
		Open_Department_DropDown.sendKeys("it" + Keys.ENTER);
		Wait_For_element(Desgnitaion_Submit_BTN);
		Desgnitaion_Submit_BTN.click();
		Validation_Message();
	}
	
//	=================================== Edit Designation ====================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	
	
	public void Edit_Designation() throws InterruptedException
	{
		Searh_Fun("Test Designation");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Input_Deg_name);
		Input_Deg_name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Deg_name.sendKeys("Test Automation Designation");
		Wait_For_element(Desgnitaion_Submit_BTN);
		Desgnitaion_Submit_BTN.click();
		Validation_Message();
	}

//	========================== Delete Designation ===============
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirm_delete_Btn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Delete_Ok_BTN;
	
	@FindBy(xpath = "//div[normalize-space()='Your file has been deleted.']")
	WebElement Capture_Delete_Validation_Message;
	
	public void Delete_Designation() throws InterruptedException
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Automation Designation");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Confirm_delete_Btn);
		Confirm_delete_Btn.click();
		Wait_For_element(Capture_Delete_Validation_Message);
		System.out.println(Capture_Delete_Validation_Message.getText());
		Confirm_Delete_Ok_BTN.click();
	}
}
