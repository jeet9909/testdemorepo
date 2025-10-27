package Training_Center;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Departments extends abstractClass{
	
	public WebDriver driver;
	
	public Training_Center_Departments (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	==================== Add Departments ===========
	
	@FindBy(xpath = "//span[normalize-space()='Departments']")
	WebElement Training_Center_Department_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Department']")
	WebElement Department_Add_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Department_Name;
	
	@FindBy(xpath = "//button[@data-kt-departments-modal-action='submit']")
	WebElement Department_Submit_BTN;
	private String incrementedValue;
	public void Training_Add_Department() throws InterruptedException
	{
		Wait_For_element(Training_Center_Department_Link);
		Training_Center_Department_Link.click();
		Wait_For_element(Department_Add_BTN);
		Department_Add_BTN.click();
		Wait_For_element(Input_Department_Name);
		try {
			int counter = getcountfor_training_Cen_EMP();
			counter++;
			incrementedValue = "Test Department" + counter;
			Input_Department_Name.sendKeys(incrementedValue);
			Thread.sleep(1000);
//			save_countfor_training_Cen_EMP(counter);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		Wait_For_element(Department_Submit_BTN);
		Department_Submit_BTN.click();
		Validation_Message();
	}
	
//	============================ Delete Department ================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Open_Action_Dropdown;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_It_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Deleted_Ok_BTN;
	
	public void Training_Center_Delete_Department()
	{
		Searh_Fun(incrementedValue);
		Wait_For_element(Open_Action_Dropdown);
		Open_Action_Dropdown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Yes_Delete_It_BTN);
		Yes_Delete_It_BTN.click();
		Wait_For_element(Deleted_Ok_BTN);
		Deleted_Ok_BTN.click();
	}

}
