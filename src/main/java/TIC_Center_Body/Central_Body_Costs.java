package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Costs extends abstractClass{
	
	public WebDriver driver;
	
	public Central_Body_Costs(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	========================= Add Cost =============================
	
//	@FindBy(xpath = "//span[contains(text(),'Quota')]")
	@FindBy(xpath = "//div[@data-kt-menu-trigger='click']/span[1]")
	WebElement TIC_Quota_Link;
	
	@FindBy(xpath = "//span[normalize-space()='Costs']")
	WebElement TIC_Costs_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Cost']")
	WebElement Add_Cost_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Enter Name']")
	WebElement Input_Cost_Name;
	
	@FindBy(xpath = "//select[@name='component_type_id']")
	WebElement Select_Componets_Type;
	
	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement Add_Cost_Submit_BTN;
	
	public void TIC_Add_Cost() throws InterruptedException
	{
		Wait_For_element(TIC_Quota_Link);
		TIC_Quota_Link.click();
		Thread.sleep(900);
		TIC_Quota_Link.click();
		Wait_For_element(TIC_Costs_Link);
		TIC_Costs_Link.click();
		Wait_For_element(Add_Cost_BTN);
		Add_Cost_BTN.click();
		Wait_For_element(Input_Cost_Name);
		Input_Cost_Name.sendKeys("Test Data Cost");
		Wait_For_element(Select_Componets_Type);
		Select_Componets_Type.sendKeys("w" + Keys.ENTER);
		Wait_For_element(Add_Cost_Submit_BTN);
		Add_Cost_Submit_BTN.click();
		Validation_Message();
	}
	
//	=============================== Edit Cost =================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_Dropdown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	public void TIC_Edit_Cost() throws InterruptedException
	{
		Wait_For_element(Open_Action_Dropdown);
		Searh_Fun("Test Data Cost");
		Open_Action_Dropdown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Input_Cost_Name);
		Input_Cost_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Input_Cost_Name.sendKeys("Test Cost Automation");
		Wait_For_element(Add_Cost_Submit_BTN);
		Add_Cost_Submit_BTN.click();
		Validation_Message();
	}

//	============================ Delete Costs ===================
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_It_BTN;
	
	@FindBy(xpath = "//div[normalize-space()='Your Cost has been deleted.']")
	WebElement Capture_Validation_Messg;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Deleted_OK_BTN;
	
	public void TIC_Delete_Cost()
	{
		
		Searh_Fun(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("Test Cost Automation");
		Wait_For_element(Open_Action_Dropdown);
		Open_Action_Dropdown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Yes_Delete_It_BTN);
		Yes_Delete_It_BTN.click();
		Wait_For_element(Capture_Validation_Messg);
		System.out.println(Capture_Validation_Messg.getText());
		Wait_For_element(Deleted_OK_BTN);
		Deleted_OK_BTN.click();
	}
}
