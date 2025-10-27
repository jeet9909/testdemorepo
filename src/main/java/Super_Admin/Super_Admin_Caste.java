package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Caste extends abstractClass{

	
	private WebDriver driver;

	public Super_Admin_Caste(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================================== Add Caste ===============================
	
	@FindBy(xpath = "//span[normalize-space()='Castes']")
	WebElement Caste_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Caste']")
	WebElement Add_Caste_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_caste_scroll\"]/div[1]/input")
	WebElement Caste_Name_Field;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_caste_scroll\"]/div[2]/textarea")
	WebElement Add_Description;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_caste_form\"]/div[2]/button[2]")
	WebElement Submit_Button;
	
	@FindBy(xpath = "//*[@id=\"root\"]/div[6]")
	WebElement Validation_Message;
	
	public void Add_Caste() throws InterruptedException
	{
		Wait_For_element(Caste_Link);
		Caste_Link.click();
		Wait_For_element(Add_Caste_BTN);
		Add_Caste_BTN.click();
		Wait_For_element(Caste_Name_Field);
		Caste_Name_Field.sendKeys("Demo Caste");
		Wait_For_element(Add_Description);
		Add_Description.sendKeys("Test Demo Description");
		Wait_For_element(Submit_Button);
		Submit_Button.click();
		Validation_Message();
	}
	
//	=============================== Edit Caste ===================
	
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Edit_Option;
	
	
	
	public void Edit_Caste() throws InterruptedException
	{
		Searh_Fun("Demo Caste");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Edit_Option);
		Edit_Option.click();
		Wait_For_element(Caste_Name_Field);
		Caste_Name_Field.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Caste_Name_Field.sendKeys("Test Caste Edit");
		Wait_For_element(Submit_Button);
		Submit_Button.click();
		Validation_Message();
	}
	
	
	
//	================================ Delete Caste =============================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Delete_Confirm_Btn;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_OK_BTN;
	
	
	public void Delete_Caste() throws InterruptedException
	{
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Caste Edit");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Delete_Option);
		Delete_Option.click();
		Wait_For_element(Delete_Confirm_Btn);
		Delete_Confirm_Btn.click();
		Wait_For_element(Delete_OK_BTN);
		Delete_OK_BTN.click();
	}
	
}
