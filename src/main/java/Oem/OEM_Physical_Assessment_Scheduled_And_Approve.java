package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Physical_Assessment_Scheduled_And_Approve extends abstractClass{
	
	public WebDriver driver;
	
	public OEM_Physical_Assessment_Scheduled_And_Approve(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}

//	===================== Scheduled Physical Assessment =============
	
	@FindBy(xpath = "//span[contains(text(),'Center Inspection')]")
	WebElement Center_Inspection_Link;
	
	@FindBy(xpath = "//span[normalize-space()='Schedule Physical Inspections']")
	WebElement Schedule_Physical_Assessment;
	
	@FindBy(xpath = "//a[@data-tooltip-id='schedule-tooltip']")
	WebElement Physical_Assessment_Schedule_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Schedule It!']")
	WebElement Yes_Schedult_It_BTN;
	
	@FindBy(xpath = "//select[@name='assessment_emp_id']")
	WebElement Select_Assessor_To_Assign;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Date']")
	WebElement Input_Valid_Till_Date;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Time']")
	WebElement Input_Valid_Till_Time;
	
	@FindBy(xpath = "//input[@placeholder='Enter Remark']")
	WebElement Input_Physical_Assessment_Remark;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Physical_Assessment_Submit_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Physical_Assessment_Scheduled_Ok_BTN;
	
	public void Physical_Assessment_Schedule()
	{
		Wait_For_element(Center_Inspection_Link);
		Center_Inspection_Link.click();
		Center_Inspection_Link.click();
		
		Wait_For_element(Schedule_Physical_Assessment);
		Schedule_Physical_Assessment.click();
		String Center_Code = Get_TIC_Center_Code();
		Searh_Fun(Center_Code);
		Wait_For_element(Physical_Assessment_Schedule_BTN);
		Physical_Assessment_Schedule_BTN.click();
		Wait_For_element(Yes_Schedult_It_BTN);
		Yes_Schedult_It_BTN.click();
		Wait_For_element(Select_Assessor_To_Assign);
		Select_Assessor_To_Assign.sendKeys("k" + Keys.ENTER);
		Wait_For_element(Input_Valid_Till_Date);
		Input_Valid_Till_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Valid_Till_Time);
		Input_Valid_Till_Time.sendKeys("10101");
		Wait_For_element(Input_Physical_Assessment_Remark);
		Input_Physical_Assessment_Remark.sendKeys("Assessment Scheduled By Automation");
		Wait_For_element(Physical_Assessment_Submit_BTN);
		Physical_Assessment_Submit_BTN.click();
		Wait_For_element(Physical_Assessment_Scheduled_Ok_BTN);
		Physical_Assessment_Scheduled_Ok_BTN.click();
	}
}
