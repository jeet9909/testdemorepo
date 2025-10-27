package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Quota_Grand_Master extends abstractClass{

	public WebDriver driver;
	
	public Central_Body_Quota_Grand_Master(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	======================== Add Grands ===============
	
	@FindBy(xpath = "//span[contains(text(),'Quota')]")
	WebElement TIC_Quota_Link;
	
	@FindBy(xpath = "//span[normalize-space()='Grands']")
	WebElement TIC_Quota_Grand_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Grand']")
	WebElement Add_Grand_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Grand_Name;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	WebElement Input_Grand_Description;
	
	@FindBy(xpath = "//button[@data-kt-grands-modal-action='submit']")
	WebElement Add_Grand_Submit_BTN;
	
	public void TIC_Add_Grand() throws InterruptedException
	{
		Wait_For_element(TIC_Quota_Link);
		TIC_Quota_Link.click();
		Thread.sleep(1000);
		TIC_Quota_Link.click();
		Wait_For_element(TIC_Quota_Grand_link);
		TIC_Quota_Grand_link.click();
		Wait_For_element(Add_Grand_BTN);
		Add_Grand_BTN.click();
		Wait_For_element(Add_Grand_BTN);
		try {
			int counter = getcountfor_TIC_Grand();
			counter++;
			String Inc_Description = "Test Grand" + counter;
			Input_Grand_Name.sendKeys(Inc_Description);
			Thread.sleep(1000);
			save_countfor_TIC_Grand(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Input_Grand_Description);
		Input_Grand_Description.sendKeys("Test Automation Data");
		Wait_For_element(Add_Grand_Submit_BTN);
		Add_Grand_Submit_BTN.click();
		Validation_Message();
	}
	
//	=================== Edit Quota Grand ===========================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_Dropdown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//textarea[@placeholder='Description']")
	WebElement Edit_Description;
	
	@FindBy(xpath = "//button[@data-kt-grands-modal-action='submit']")
	WebElement Edit_Grand_Submit_BTN;
	
	public void TIC_Edit_Grand() throws InterruptedException
	{
		Wait_For_element(Open_Action_Dropdown);
		try {
			int counter = getcountfor_TIC_Grand();
//			counter--;
			String Inc_Description = "Test Grand" + counter;
			Searh_Fun(Inc_Description);
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Open_Action_Dropdown.click();
		Wait_For_element(Select_Edit_option);
		Select_Edit_option.click();
		Wait_For_element(Edit_Description);
		Edit_Description.sendKeys(Keys.ENTER + "a" + Keys.BACK_SPACE + "Test Data Through Automation.");
		Wait_For_element(Edit_Grand_Submit_BTN);
		Edit_Grand_Submit_BTN.click();
		Validation_Message();
	}
	
	
}
