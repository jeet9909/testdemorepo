package Training_Center;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Payment_Details extends abstractClass{
	
	public WebDriver driver;
	
	public Training_Center_Payment_Details(WebDriver driver) 
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	=========================== Add Payment Details ===============
	
	@FindBy(xpath = "//span[normalize-space()='Payment Detail']")
	WebElement Training_Payment_Details_Link;

	@FindBy(xpath = "//button[normalize-space()='Add Payment']")
	WebElement Add_Payment_Details_BTN;
	
	@FindBy(xpath = "//select[@name='head_name']")
	WebElement Input_Name;
	
	@FindBy(xpath = "//select[@name='transaction_mode']")
	WebElement Select_Transaction_Mode;
	
	@FindBy(xpath = "//input[@name='transaction_number']")
	WebElement Input_Transaction_Number;
	
	@FindBy(xpath = "//textarea[@name='description']")
	WebElement Input_Description;
	
	@FindBy(xpath = "(//input[@placeholder='Choose Thumbnail'])[1]")
	WebElement Upload_Payment_Proof;
	
	@FindBy(xpath = "//button[normalize-space()='View']")
	WebElement Visible_OF_View_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Payment_Details_Submit_BTN;
	
	public void Training_Add_Payment_Details()
	{
//		Wait_For_element(Training_Payment_Details_Link);
//		Training_Payment_Details_Link.click();
//		Wait_For_element(Add_Payment_Details_BTN);
//		Add_Payment_Details_BTN.click();
		Wait_For_element(Input_Name);
		Input_Name.sendKeys("v" + Keys.ENTER);
		Wait_For_element(Select_Transaction_Mode);
		Select_Transaction_Mode.sendKeys("N" + Keys.ENTER);
		Wait_For_element(Input_Transaction_Number);
//		try {
			int counter = getcountfor_training_Cen_Tookit_pay();
			counter++;
			String incrementedValue = "654698765" + counter + "test";
			String Inc_Description = "Test Demo Automation Description" + counter;
			Input_Transaction_Number.sendKeys(incrementedValue);
			Wait_For_element(Input_Description);
			Input_Description.sendKeys(Inc_Description);
			save_countfor_training_Cen_Tookit_pay(counter);
			PauseScript(1);
//			save_countfor_training_Cen_EMP(counter);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		Wait_For_element(Upload_Payment_Proof);
		PauseScript(2);
		Upload_Payment_Proof.sendKeys(Path());
//		Wait_For_element(Visible_OF_View_BTN);
		PauseScript(2);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,650)", "");
		PauseScript(3);
		isElementEnabled(Payment_Details_Submit_BTN);
		Payment_Details_Submit_BTN.click();
		Validation_Message();
		
	}
}
