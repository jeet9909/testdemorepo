package Training_Center;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Cetner_Roles extends abstractClass{
	
	public WebDriver driver;
	public Training_Cetner_Roles(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	====================== Add Role =====================
	
	@FindBy(xpath = "//span[normalize-space()='Roles']")
	WebElement TIC_Roles_List;
	
	@FindBy(xpath = "//button[normalize-space()='Add Role']")
	WebElement Add_Role_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Role_Name;
	
	@FindBy(xpath = "//input[@id='module-training_center_departments']")
	WebElement Give_Permissions;
	
	@FindBy(xpath = "//button[@data-kt-state-modal-action='submit']")
	WebElement Add_Role_Submit_BTN;
	private String incrementedValue;
	public void Training_Center_Add_Role() throws InterruptedException
	{
		Wait_For_element(TIC_Roles_List);
		TIC_Roles_List.click();
		Wait_For_element(Add_Role_BTN);
		Add_Role_BTN.click();
		Wait_For_element(Input_Role_Name);
		try {
			int counter = getcountfor_training_Cen_EMP();
			counter++;
			incrementedValue = "Test Role" + counter;
			Input_Role_Name.sendKeys(incrementedValue);
			Thread.sleep(1000);
//			save_countfor_training_Cen_EMP(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Give_Permissions);
		Give_Permissions.click();
		Wait_For_element(Add_Role_Submit_BTN);
		Add_Role_Submit_BTN.click();
		Validation_Message();
	}
	
//	============================== Delete Role =================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_It_BTN;	
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Deleted_OK_BTN;
	
	public void Training_Center_Delete_Role()
	{
		Searh_Fun(incrementedValue);
		Wait_For_element(Open_Action_DropDown);
		Open_Action_DropDown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Yes_Delete_It_BTN);
		Yes_Delete_It_BTN.click();
		Wait_For_element(Deleted_OK_BTN);
		Deleted_OK_BTN.click();
	}
}
