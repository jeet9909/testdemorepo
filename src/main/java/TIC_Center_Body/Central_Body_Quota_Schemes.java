package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Quota_Schemes extends abstractClass{

	
	public WebDriver driver;
	
	public Central_Body_Quota_Schemes(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	=========================== Add Schemes =================
	
	@FindBy(xpath = "//div[@data-kt-menu='true']/div[@data-kt-menu-trigger='click']/span/span[3]")
	WebElement TIC_Quota_Link;
	
	@FindBy(xpath = "//span[normalize-space()='Schemes']")
	WebElement TIC_Quota_Scheme_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Scheme']")
	WebElement Add_Scheme_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Scheme_Name;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_Grand_By_Option;
	
	@FindBy(xpath = "//button[@data-kt-schemes-modal-action='submit']")
	WebElement Add_Scheme_Submit_BTN;
	
	public void TIC_Add_Schemes() throws InterruptedException
	{
		Wait_For_element(TIC_Quota_Link);
		TIC_Quota_Link.click();
		Thread.sleep(900);
		TIC_Quota_Link.click();
		Wait_For_element(TIC_Quota_Scheme_Link);
		TIC_Quota_Scheme_Link.click();
		Wait_For_element(Add_Scheme_BTN);
		Add_Scheme_BTN.click();
		Wait_For_element(Input_Scheme_Name);
		try {
			int counter = getcountfor_TIC_Grand();
//			counter++;
			String Inc_Description = "Test Grand" + counter;
			Input_Scheme_Name.sendKeys(Inc_Description);
			Thread.sleep(1000);
//			save_countfor_TIC_Grand(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Select_Grand_By_Option);
		Select_Grand_By_Option.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Add_Scheme_Submit_BTN);
		Add_Scheme_Submit_BTN.click();
		Validation_Message();
	}
	
//	==================== Edit Schemes ==============
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	public void TIC_Edit_Schemes() throws InterruptedException
	{
		try {
			int counter = getcountfor_TIC_Grand();
//			counter--;
			String Inc_Description = "Test Grand" + counter;
			Searh_Fun(Inc_Description);
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Open_Action_DropDown);
		Open_Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Input_Scheme_Name);
		Input_Scheme_Name.sendKeys(" Automation");
		Wait_For_element(Add_Scheme_Submit_BTN);
		Add_Scheme_Submit_BTN.click();
		Validation_Message();
	}
}
