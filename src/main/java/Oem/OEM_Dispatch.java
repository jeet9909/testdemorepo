package Oem;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Dispatch extends abstractClass{
	
	public WebDriver driver;
	
	public OEM_Dispatch(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

//	============= Payment dispatched =============
	
	@FindBy(xpath = "//span[normalize-space()='Dispatch']")
	WebElement Dispatch_link;
	
	@FindBy(xpath = "//a[@data-tooltip-id='dispatch-tooltip']")
	WebElement Action_Dispatch_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Dispatch Date']")
	WebElement Input_Dispatch_Date;
	
	@FindBy(xpath = "//select[@data-kt-select2='true']")
	WebElement Input_Item_Code;
	
	@FindBy(xpath = "//input[@placeholder='Enter Quantity']")
	WebElement Input_Item_Quantity;
	
	@FindBy(xpath = "//button[normalize-space()='Add']")
	WebElement Items_Details_Add_BTN;
	
	
	@FindBy(xpath = "//input[@placeholder='Enter Transporter Name']")
	WebElement Input_Transpoter_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Reference / LR No']")
	WebElement Input_Reference_Lr_Number;
	
	@FindBy(xpath = "//input[@name='media_url']")
	WebElement Upload_Dispatch_PDF;
	
	@FindBy(xpath = "//a[normalize-space()='View']")
	WebElement Verify_PDF_Uploaded;
	
	@FindBy(xpath = "//button[@data-kt-zones-modal-action='submit']")
	WebElement Dispatched_Submit_BTN;
	
	public void Payment_Pending_To_Dispatched()
	{
		Wait_For_element(Dispatch_link);
		Dispatch_link.click();
		String Center_Code = Get_TIC_Center_Code();
		PauseScript(1);
		Searh_Fun(Center_Code);
		Wait_For_element(Action_Dispatch_BTN);
		Action_Dispatch_BTN.click();
		
		Wait_For_element(Input_Dispatch_Date);
		Input_Dispatch_Date.sendKeys(DatePicker());
		
		Wait_For_element(Input_Item_Code);
		Input_Item_Code.sendKeys("i" + Keys.ENTER);
		Wait_For_element(Input_Item_Quantity);
		Input_Item_Quantity.sendKeys("15");
		Wait_For_element(Items_Details_Add_BTN);
		Items_Details_Add_BTN.click();
		
		Wait_For_element(Input_Transpoter_Name);
		Input_Transpoter_Name.sendKeys("TEst Data Transpoter");
		Wait_For_element(Input_Reference_Lr_Number);
		Input_Reference_Lr_Number.sendKeys("tes sers dflr 23");
		PauseScript(2);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,550)", "");
//		Wait_For_element(Upload_Dispatch_PDF);
//		isElementVisible(Upload_Dispatch_PDF);
		Upload_Dispatch_PDF.sendKeys(Path_PDF());
		Wait_For_element(Verify_PDF_Uploaded);
		PauseScript(3);
		Wait_For_element(Dispatched_Submit_BTN);
		Dispatched_Submit_BTN.click();
		Validation_Message();
	}
}
