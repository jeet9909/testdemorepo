package Main_Site;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class MainSite_Book_Your_EV_Vehicle extends abstractClass{
	

	public WebDriver driver;
	
	public MainSite_Book_Your_EV_Vehicle(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	@FindBy(xpath = "(//iframe[@title='reCAPTCHA'])[1]")
	WebElement Ifram_Of_Book_Ev_Vehicle;	
	
	@FindBy(xpath = "//h3[normalize-space()='Book your EV Vehicle']")
	WebElement Scroll_To_View_Form;
	
	@FindBy(xpath = "//*[@id=\"recaptcha-anchor\"]")
	WebElement Captacha_Checkbox;
	
	@FindBy(xpath = "(//select[@name='vehicle_model_id'])[1]")
	WebElement Vehicle_Model_Dropdown;
	
	public void Verify_the_reCAPTCHA_token_the_user_is_not_bot()
	{
		PauseScript(2);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Scroll_To_View_Form);
		PauseScript(2);
		driver.switchTo().frame(Ifram_Of_Book_Ev_Vehicle);
		Wait_For_element(Captacha_Checkbox);
		Captacha_Checkbox.click();
		driver.switchTo().defaultContent();
		
		PauseScript(2);
		
		Wait_For_element(Input_Name);
		Input_Name.sendKeys("Christopher Jeery");
		PauseScript(1);
		Wait_For_element(Input_Contact_Number);
		Input_Contact_Number.sendKeys("9786543215");
		
		PauseScript(1);
		Wait_For_element(Vehicle_Model_Dropdown);
		Vehicle_Model_Dropdown.sendKeys("d" + Keys.ENTER);
		
		Wait_For_element(Input_Email_Field);
		Input_Email_Field.sendKeys("christopherjeery@gmail.com");
		Wait_For_element(Input_Address);
		Input_Address.sendKeys("Test demo Address");
		PauseScript(2);
		Wait_For_element(Book_EV_Vehicle_Submit_BTN);
		Book_EV_Vehicle_Submit_BTN.click();
	}
	
//	=================== Fill Book EV Vehicle form ===========
	
	@FindBy(xpath = "(//input[@placeholder='Enter your name'])[1]")
	WebElement Input_Name;
	
//	@FindBy(xpath = "(//input[@placeholder='Enter your contact number'])[1])")
	@FindBy(xpath = "(//input[@placeholder='Enter your contact number'])[1]")
	WebElement Input_Contact_Number;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Your Email Address'])[1]")
	WebElement Input_Email_Field;
	
	@FindBy(xpath = "(//textarea[@placeholder='Enter Your Address'])[1]")
	WebElement Input_Address;
	
	@FindBy(xpath = "(//input[@value='Book Now'])[1]")
	WebElement Book_EV_Vehicle_Submit_BTN;
	
	public void Fill_EV_Vehicle_Booking_Form()
	{
		
	}
//	=============== Contact Us PAge =============
	
	@FindBy(xpath = "//body/div/section/div/div[3]/div[1]")
	WebElement Scroll_elkement;
	
	@FindBy(xpath = "//input[@placeholder='First Name']")
	WebElement Input_First_Name;
	
	@FindBy(xpath = "//input[@placeholder='Last Name']")
	WebElement Input_Last_Name;
	
	@FindBy(xpath = "//input[@placeholder='Email Address']")
	WebElement Input_Email_Id;
	
	@FindBy(xpath = "//input[@placeholder='Contact No']")
	WebElement Input_Contact_No;
	
	@FindBy(xpath = "//textarea[@placeholder='Message Write Here']")
	WebElement Input_ContactUs_Message;
	
	@FindBy(xpath = "//*[@id=\"recaptcha-anchor\"]/div[1]")
	WebElement Captcha_Solver_ContactUS;
	
	@FindBy(xpath = "//input[@value='Submit']")
	WebElement Contact_Us_Submit_Button;
	
	public void Verify_The_Recaptcha_ContactUs_page()
	{
		PauseScript(2);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Scroll_elkement);
		PauseScript(2);
		driver.switchTo().frame(Ifram_Of_Book_Ev_Vehicle);
		Wait_For_element(Captcha_Solver_ContactUS);
		Captcha_Solver_ContactUS.click();
		driver.switchTo().defaultContent();
		
		Wait_For_element(Input_First_Name);
		Input_First_Name.sendKeys("Test Automation");
		Wait_For_element(Input_Last_Name);
		Input_Last_Name.sendKeys("Centact Us");
		Wait_For_element(Input_Email_Id);
		Input_Email_Id.sendKeys("testcontact11us@yopmail.com");
		Wait_For_element(Input_Contact_No);
		Input_Contact_No.sendKeys("9786543215");
		Wait_For_element(Input_ContactUs_Message);
		Input_ContactUs_Message.sendKeys("Lorem Ipsum, Lorem Ipsum, Lorem Ipsum, Lorem Ipsum, Lorem Ipsum");
		

		
		Wait_For_element(Contact_Us_Submit_Button);
		Contact_Us_Submit_Button.click();
	}
	
	
//	============== Join Us PAge =============
	
//	@FindBy(xpath = "//a[normalize-space()='Join Us']")
//	WebElement 
}
