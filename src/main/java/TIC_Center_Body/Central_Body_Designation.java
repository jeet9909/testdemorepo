package TIC_Center_Body;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Designation extends abstractClass{
	
	public WebDriver driver;

	public Central_Body_Designation(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

	
//	========================== Add Designation ===================================
	
	
	@FindBy(xpath = "//*[@id=\"#kt_app_sidebar_menu\"]/div[5]/a/span[2]")
	WebElement Designation_Link;
	
	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement ADD_Designation_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement  Enter_Designation_Name;
	
//	@FindBy(xpath = "//select[@class='form-select form-select-solid mb-3 mb-lg-0 is-invalid']\\")
	@FindBy(xpath = "//select[@class='form-select form-select-solid mb-3 mb-lg-0']")
	WebElement Department_Dropdown;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_designation_form\"]/div[2]/select/option[5]")
	WebElement Select_Department;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	
	public void ADD_Designation()
	{
		Designation_Link.click();
		ADD_Designation_BTN.click();
		Enter_Designation_Name.sendKeys("Demo2 Designation");
		Department_Dropdown.click();
		Select_Department.click();
		Submit_BTN.click();
		System.out.println(Capture_Validation_Message.getText());
		Alert_BOX.click();
	}
	
	
//	================================ Edit Designation ================================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//button[@data-kt-designations-modal-action='submit']")
	WebElement Submit_BTN;
	
	
	
	public void Edit_Designation()
	{
		 Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Enter_Designation_Name);
		Enter_Designation_Name.sendKeys(" Test2");
		Wait_For_element(Submit_BTN);
		Submit_BTN.click();
		System.out.println(Capture_Validation_Message.getText());
		Wait_For_element(Alert_BOX);
		Alert_BOX.click();
	}
	
	
//	================================ Delete Designation ==============================
	
	
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_Ok_BTN;
	
	@FindBy(xpath = "//div[@role='alert']")
	WebElement Alert_BOX;
	
	public void Delete_Designation() throws InterruptedException
	{
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Delete_option);
		Select_Delete_option.click();
		Wait_For_element(Yes_Delete_BTN);
		Yes_Delete_BTN.click();
		Wait_For_element(Delete_Ok_BTN);
		Delete_Ok_BTN.click();
	}
	
	
//	============================ 
}
