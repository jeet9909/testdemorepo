package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Department extends abstractClass{
	
	public WebDriver driver;

	public Central_Body_Department(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	=================== TIC Central Body Add Department ==========================
	@FindBy(xpath = "//span[normalize-space()='Departments']")
	WebElement Department_Link;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[1]/div[2]/div/button")
	WebElement Add_Department_BTN;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_department_scroll\"]/div[1]/input")
	WebElement Enter_Department_Name;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_department_scroll\"]/div[2]/textarea")
	WebElement Enter_Description;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_department_form\"]/div[2]/button[2]")
	WebElement Department_Submit_BTN;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	public void Central_Body_Add_Department() throws InterruptedException
	{
		Department_Link.click();
		Add_Department_BTN.click();
		Enter_Department_Name.sendKeys("Test Department");
		Enter_Description.sendKeys("Demo Test Description for test");
		Department_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	======================= TIC Central Body Edit Department ======================
	
	@FindBy(xpath = "//*[@id='kt_app_content_container']/div/div[1]/div[1]/div/input")
	WebElement Search_box;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Department_Action_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Edit_Department_Option;
	
	
	
	
	public void Central_Body_Edit_Department() throws InterruptedException
	{
//		Thread.sleep(5000);
		Search_box.sendKeys("Test Department");
		Department_Action_BTN.click();
		Edit_Department_Option.click();
		Enter_Department_Name.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Enter_Department_Name.sendKeys("Test Automation 1 Department");
		Department_Submit_BTN.click();
		Validation_Message();
	}
	
//	================== TIC Central Body Delete Department =======================
	
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Delete_Department_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Confirmation_Of_Delete;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Deleted_Ok_BTN;
	
	@FindBy(xpath = "//*[@id=\"swal2-html-container\"]")
	WebElement Delete_POPUp_Capture;
	
	public void Central_Body_Delete_Department() throws InterruptedException
	{
//		Thread.sleep(5000);
		Searh_Fun(Keys.CONTROL + "a" + Keys.BACK_SPACE);
		Search_box.sendKeys("Test Automation 1 Department");
		Department_Action_BTN.click();
		Delete_Department_Option.click();
		Confirmation_Of_Delete.click();
		Thread.sleep(800);
		System.out.println(Delete_POPUp_Capture.getText());
		Deleted_Ok_BTN.click();
	}
}
