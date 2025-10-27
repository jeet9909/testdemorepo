package Training_Center;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Hoilday extends abstractClass {
	
	public WebDriver driver;
	
	public Training_Center_Hoilday(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		
		this.driver=driver;
	}
	
//	=================== Create an holiday daynamicly ===============
	
	@FindBy(xpath = "//span[normalize-space()='Holidays']")
	WebElement Holiday_link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Holiday']")
	WebElement Add_Holiday_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Holiday Start Date']")
	WebElement Input_Hoilday_Start_Date;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Input_Holiday_Name;
	
	@FindBy(xpath = "//button[@data-kt-holidays-modal-action='submit']")
	WebElement Holiday_Submit_BTN;
	
	public void Create_Daynamic_Holiday() {
		
		Wait_For_element(Holiday_link);
		Holiday_link.click();
		Wait_For_element(Add_Holiday_BTN);
		Add_Holiday_BTN.click();
		Wait_For_element(Input_Hoilday_Start_Date);
		
		LocalDate tomorrow = LocalDate.now().plusDays(2);
		
		System.out.println("Current System Date:- " + LocalDate.now());
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy"); 
		String Final_Holiday_Date = tomorrow.format(formatter); 
		
		System.out.println("Actual Inputed Date:- " + Final_Holiday_Date );
		Input_Hoilday_Start_Date.sendKeys(Final_Holiday_Date);

		Wait_For_element(Input_Holiday_Name);
		int n = 12;
		String Daynamic_Holiday_Name = "Test " + RequiredString(n) + " Automation";
		Input_Holiday_Name.sendKeys(Daynamic_Holiday_Name);
		Save_Holiday_Name(Daynamic_Holiday_Name);
		Wait_For_element(Holiday_Submit_BTN);
		Holiday_Submit_BTN.click();
		Validation_Message();
	}

//	============ Delete Holiday ==============
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Holiday_Search_Box;
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Latest_Holiday_Delete_Icon;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_It_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Validation_Ok_BTN;
	
	public void Delete_last_Created_Holiday() {
		Wait_For_element(Holiday_link);
		Holiday_link.click();
		String Latest_Holiday = Get_Holiday_Name();
		Wait_For_element(Holiday_Search_Box);
		Holiday_Search_Box.sendKeys(Latest_Holiday);
		Wait_For_element(Latest_Holiday_Delete_Icon);
		Latest_Holiday_Delete_Icon.click();
		Wait_For_element(Yes_Delete_It_BTN);
		Yes_Delete_It_BTN.click();
		Wait_For_element(Validation_Ok_BTN);
		Validation_Ok_BTN.click();
		
	}
}
