package Training_Center;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Login extends abstractClass{
	
	public WebDriver driver;
	
	public Training_Center_Login(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	Login Training Center
	
	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Input_User_Email;
	
	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Input_User_Password;
	
	@FindBy(xpath = "//input[@placeholder='Enter Center Code']")
	WebElement Input_Training_Center_Code;
	
	@FindBy(xpath = "//button[@id='kt_sign_in_submit']")
	WebElement Training_Center_Login_Submit_BTN;
	
	public void Training_Login()
	{
		Wait_For_element(Input_User_Email);
		Input_User_Email.sendKeys("christo3453pherjeery@yopmail.com");
		Wait_For_element(Input_User_Password);
		Input_User_Password.sendKeys("qvkue8zwWZ");
		Wait_For_element(Input_Training_Center_Code);
		Input_Training_Center_Code.sendKeys("TIC-250218010259");
		Wait_For_element(Training_Center_Login_Submit_BTN);
		Training_Center_Login_Submit_BTN.click();
		
	}

}
