package TIC_Center_Body;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Mamage_Batches extends abstractClass{

	public WebDriver driver;
	
	public Central_Body_Mamage_Batches(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	============== Accept batch ===================
	
	@FindBy(xpath = "//span[normalize-space()='Manage Batches']")
	WebElement Manage_Batch_Link;
	
	@FindBy(xpath = "//a[normalize-space()='Change Status']")
	WebElement Change_Status_SVG_BTN;;
	
	@FindBy(xpath = "//span[normalize-space()='Change Status']")
	WebElement Change_Status_BTN;
	
	@FindBy(xpath = "//select[@name='status']")
	WebElement Select_Approved_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Batch Code']")
	WebElement Input_Batch_Code_UUID;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Manage_Batch_Submit_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Submit_Successfully_Ok_BTN;
	
	public void Accept_Student_Batch()
	{
		Wait_For_element(Manage_Batch_Link);
		Manage_Batch_Link.click();
		String batchcode = Get_Transfred_STD_Batch_Code();
//		String batchcode = Integer.toString(Batch_code);
		Searh_Fun(batchcode);
		Wait_For_element(Change_Status_SVG_BTN);
		PauseScript(1);
		Change_Status_SVG_BTN.click();
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,900)", "");
		Wait_For_element(Change_Status_BTN);
		Change_Status_BTN.click();
		Wait_For_element(Select_Approved_Option);
		Select_Approved_Option.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Input_Batch_Code_UUID);
		Input_Batch_Code_UUID.sendKeys("cnf batch approved");
		Wait_For_element(Manage_Batch_Submit_BTN);
		Manage_Batch_Submit_BTN.click();
		Wait_For_element(Submit_Successfully_Ok_BTN);
		Submit_Successfully_Ok_BTN.click();
	}
}
