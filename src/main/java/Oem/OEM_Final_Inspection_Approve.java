package Oem;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Final_Inspection_Approve extends abstractClass {

	public WebDriver driver;

	public OEM_Final_Inspection_Approve(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	============== Approve Final Inspection ================

	@FindBy(xpath = "//span[contains(text(),'Center Inspection')]")
	WebElement Center_Inspection_link;
	
	@FindBy(xpath = "//span[normalize-space()='Final Inpections']")
	WebElement Final_Inspection_Link;
	
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='final_select']")
	WebElement Select_Yes_For_Final_Inspection;
	
	@FindBy(xpath = "//textarea[@placeholder='Add your remarks here']")
	WebElement Input_Final_Assessment_Remark;
	
	@FindBy(xpath = "//button[normalize-space()='Approve']")
	WebElement Final_Assessment_Approve_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Are you sure']")
	WebElement Final_Assessment_Waring_Pop_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Final_Inspection_Approved_Ok_BTN;

	public void Daynamic_Final_Assessment_Approve() {

		Wait_For_element(Center_Inspection_link);
		Center_Inspection_link.click();
		PauseScript(1);
//		Center_Inspection_link.click();
		Wait_For_element(Final_Inspection_Link);
		Final_Inspection_Link.click();
		Searh_Fun(Get_TIC_Center_Code());
		Wait_For_element(Select_Start_Option);
		Select_Start_Option.click();
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,1000)", "");
		PauseScript(1);
		Wait_For_element(Select_Yes_For_Final_Inspection);
		Select_Yes_For_Final_Inspection.click();
		Wait_For_element(Input_Final_Assessment_Remark);
		Input_Final_Assessment_Remark.sendKeys("Test Final Inspection Through Automation");
		Wait_For_element(Final_Assessment_Approve_BTN);
		Final_Assessment_Approve_BTN.click();
		Wait_For_element(Final_Assessment_Waring_Pop_BTN);
		Final_Assessment_Waring_Pop_BTN.click();
		Wait_For_element(Final_Inspection_Approved_Ok_BTN);
		Final_Inspection_Approved_Ok_BTN.click();
	}

}
