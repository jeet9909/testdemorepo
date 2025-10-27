package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Reasons extends abstractClass{
	
	public WebDriver driver;
	
	public Central_Body_Reasons(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

//	================================ Add Reasons ========================
	
	@FindBy(xpath = "//span[normalize-space()='Reasons']")
	WebElement Reason_Master_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Reason']")
	WebElement Add_Reason_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Title']")
	WebElement Input_Reason_Name;
	
	@FindBy(xpath = "//select[@name='type']")
	WebElement Select_Reason_Type;
	
	@FindBy(xpath = "//button[@data-kt-reasons-modal-action='submit']")
	WebElement Add_Reason_Submit_BTN;
	
	public void TIC_Add_Reason() throws InterruptedException
	{
		Wait_For_element(Reason_Master_Link);
		Reason_Master_Link.click();
		Wait_For_element(Add_Reason_BTN);
		Add_Reason_BTN.click();
		Wait_For_element(Input_Reason_Name);
		try {
			int counter = getcountfor_training_Cen_EMP();
			counter++;
			String Inc_Description = "Test Reason" + counter;
			Input_Reason_Name.sendKeys(Inc_Description);
			Thread.sleep(1000);
//			save_countfor_training_Cen_EMP(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Select_Reason_Type);
		Select_Reason_Type.sendKeys("c" + Keys.ENTER);
		Wait_For_element(Add_Reason_Submit_BTN);
		Add_Reason_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	================================ Edit Reason =============
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_Dropdown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	
	@FindBy(xpath = "//button[@data-kt-reasons-modal-action='submit']")
	WebElement Update_REason_Submit_BTN;
	
	public void TIC_Edit_Reaason() throws InterruptedException
	{
		try {
			int counter = getcountfor_training_Cen_EMP();
			counter++;
			String Inc_Description = "Test Reason" + counter;
			Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
			Searh_Fun(Inc_Description);
			Thread.sleep(1000);
		}catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Open_Action_Dropdown);
		Open_Action_Dropdown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Update_REason_Submit_BTN);
		Update_REason_Submit_BTN.click();
		Validation_Message();
	}
	
//	======================== Delete Reason =================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_IT_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Deleted_OK_BTN;
	 
	public void TIC_Delete_Reason() throws InterruptedException
	{
		try {
			int counter = getcountfor_training_Cen_EMP();
			counter++;
			String Inc_Description = "Test Reason" + counter;
			Searh_Fun(Keys.LEFT_CONTROL + "a" +Keys.BACK_SPACE);
			Searh_Fun(Inc_Description);
			Thread.sleep(1000);
		}catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Open_Action_Dropdown);
		Open_Action_Dropdown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Yes_Delete_IT_BTN);
		Yes_Delete_IT_BTN.click();
		Wait_For_element(Deleted_OK_BTN);
		Deleted_OK_BTN.click();
	}
}
