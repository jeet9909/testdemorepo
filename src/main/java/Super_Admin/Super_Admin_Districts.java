package Super_Admin;

import java.sql.ClientInfoStatus;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Districts extends abstractClass{

	
	private WebDriver driver;

	public Super_Admin_Districts(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
//	======================================== Super Admin Add District ========================
	
	@FindBy(xpath = "//span[normalize-space()='Districts']")
	WebElement Districts_Links;
	
	@FindBy(xpath = "//button[normalize-space()='Add District']")
	WebElement ADD_Destrict_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Enter_District_Name;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_State_Option;
	
	@FindBy(xpath = "//button[@data-kt-districts-modal-action='submit']")
	WebElement District_Submit_BTN;
	
	
	public void Super_Admin_ADD_District() throws InterruptedException
	{
		Wait_For_element(Districts_Links);
		Districts_Links.click();
		Wait_For_element(ADD_Destrict_BTN);
		ADD_Destrict_BTN.click();
		Wait_For_element(Enter_District_Name);
		Enter_District_Name.sendKeys("Automation District");
		Wait_For_element(Select_State_Option);
		Select_State_Option.sendKeys("gu" + Keys.ENTER);
		Thread.sleep(2000);
		Wait_For_element(District_Submit_BTN);
		District_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	======================================= Super Admin Edit District =======================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Box;
	
	@FindBy(xpath = "//*[@id=\"6\"]/div[1]")
	WebElement Validation_message_Close;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_VAlidation_Message;
	
	public void Super_Admin_Edit_District() throws InterruptedException
	{
		Search_Box.sendKeys("Automation District");
		Thread.sleep(2000);
		Wait_For_element(Action_BTN);
		Action_BTN.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Enter_District_Name);
		Enter_District_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Wait_For_element(Enter_District_Name);
		Enter_District_Name.sendKeys("Edit Automation District 1");
		Wait_For_element(District_Submit_BTN);
		District_Submit_BTN.click();
		Validation_Message();
	}
	
//	====================================== Super Admin Delete District ======================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_delete_Btn;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Delete_Ok_BTN;
	
	
	public void Super_Admin_Delete_District() throws InterruptedException
	{
		Search_Box.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Search_Box.sendKeys("Edit Automation District 1");
		Wait_For_element(Action_BTN);
		Action_BTN.click();
		Wait_For_element(Select_delete_Btn);
		Select_delete_Btn.click();
		Wait_For_element(Yes_Delete_BTN);
		Yes_Delete_BTN.click();
		Wait_For_element(Delete_Ok_BTN);
		Delete_Ok_BTN.click();
//		Validation_Message();
	}
}
