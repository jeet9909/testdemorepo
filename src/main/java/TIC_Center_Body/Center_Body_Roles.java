package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Center_Body_Roles extends abstractClass{
	
	public WebDriver driver;

	public Center_Body_Roles(WebDriver driver )
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	
//	============================================== Centerl Body Login ===================================
	
	@FindBy(xpath = "//*[@id=\"kt_login_signin_form\"]/div[2]/input")
	WebElement Email_Field_CB;
	
	@FindBy(xpath = "//*[@id=\"kt_login_signin_form\"]/div[3]/input")
	WebElement Password_Field_CB;
	
	@FindBy(xpath = "//*[@id=\"kt_sign_in_submit\"]")
	WebElement Submit_BTN_CB;

	
	public void Login()
	{
		Wait_For_element(Email_Field_CB);
		Email_Field_CB.sendKeys("jitendrayadavnetsolitsolutions@gmail.com");
//		Email_Field_CB.sendKeys("centralbodyadmin@hayassa.com\n");
		Wait_For_element(Password_Field_CB);
		Password_Field_CB.sendKeys("Oem@123!");
//		Password_Field_CB.sendKeys("centraladmin@123\n");
		Wait_For_element(Submit_BTN_CB);
		Submit_BTN_CB.click();
	}
	
//	=============================== Add Role Central Body =================================
	
	@FindBy(xpath = "//*[@id=\"#kt_app_sidebar_menu\"]/div[3]/a")
	WebElement Role_Link;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[1]/div[2]/div/button")
	WebElement Add_Role_Btn;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_roles_form\"]/div/div[1]/input")
	WebElement Enter_Role_Name;
	
	@FindBy(xpath = "//*[@id=\"select-all\"]")
	WebElement Select_ALL_Permissions;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_roles_form\"]/div/div[3]/button[2]")
	WebElement Submit_BTN;
	
	public void ADD_Role() throws InterruptedException {
		
		Role_Link.click();
		Add_Role_Btn.click();
		Enter_Role_Name.sendKeys("Demo Role 1");
		Select_ALL_Permissions.click();
		Thread.sleep(1000);
		Submit_BTN.click();
		Validation_Message();
	}
	
	
//	================================== Edit Role ============================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Edit_Role_Option;
	
	@FindBy(xpath = "//*[@id=\"module-central_body_departments\"]")
	WebElement Edit_ROLE_Permission;
	
	
	public void Edit_Role() throws InterruptedException {
		Searh_Fun("Demo Role 1");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Edit_Role_Option);
		Edit_Role_Option.click();
		Thread.sleep(1200);
		Wait_For_element(Enter_Role_Name);
		Enter_Role_Name.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
		Enter_Role_Name.sendKeys("Demo 1 Role");
		Wait_For_element(Edit_ROLE_Permission);
		Edit_ROLE_Permission.click();
		Wait_For_element(Submit_BTN);
		Submit_BTN.click();
		Validation_Message();
	}
	
	
	
//	========================== Delete Role ======================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Delete_ROLE_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement  YES_Delete_IT_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement OK_BTN;
	
	@FindBy(xpath = "//*[@class=\"Toastify\"]")
	WebElement Validation_Message;
	
	public void Delete_ROle() throws InterruptedException
	{
		Searh_Fun("Demo 1 Role");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Delete_ROLE_Option);
		Delete_ROLE_Option.click();
//		Thread.sleep(1000);
		Wait_For_element(YES_Delete_IT_BTN);
		YES_Delete_IT_BTN.click();
//		Thread.sleep(1000);
		Wait_For_element(OK_BTN);
		OK_BTN.click();
	}
	
	
//	========================== TCI Central BOdy Logout ========================
	
	@FindBy(xpath = "//*[@id=\"kt_app_header_wrapper\"]/div[2]/div[2]/div[1]/img")
	WebElement Logout_Icon;
	
	@FindBy(xpath = "//*[@id=\"kt_app_header_wrapper\"]/div[2]/div[2]/div[2]/div[4]/a") 
	WebElement SignOut_BTN;
	
	public void TCI_Central_Body_Logout() throws InterruptedException
	{
		Thread.sleep(6000);
		Logout_Icon.click();
		SignOut_BTN.click();
	}
	
	
}
