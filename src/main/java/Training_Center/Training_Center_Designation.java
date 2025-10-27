package Training_Center;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Designation extends abstractClass{
	
	public WebDriver driver;
	
	public Training_Center_Designation(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================= Add Designation =================
	
	@FindBy(xpath = "//span[normalize-space()='Designations']")
	WebElement Tarining_Center_Designation_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Designation']")
	WebElement Designation_Add_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Designation_Name;
	
	@FindBy(xpath = "//select[@name='department_id']")
	WebElement Select_DepartMent_Option;
	
	@FindBy(xpath = "//button[@data-kt-designations-modal-action='submit']")
	WebElement Designation_Submit_BTN;
	
	public void Training_Add_Designation() throws InterruptedException
	{
		Wait_For_element(Tarining_Center_Designation_Link);
		Tarining_Center_Designation_Link.click();
		Wait_For_element(Designation_Add_BTN);
		Designation_Add_BTN.click();
		Wait_For_element(Input_Designation_Name);
		try {
			int counter = getcountfor_training_Cen_EMP();
			counter++;
			String incrementedValue = "Test Designation" + counter;
			Input_Designation_Name.sendKeys(incrementedValue);
			Thread.sleep(1000);
//			save_countfor_training_Cen_EMP(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Select_DepartMent_Option);
		Select_DepartMent_Option.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Designation_Submit_BTN);
		Designation_Submit_BTN.click();
		Validation_Message();
	}
}
