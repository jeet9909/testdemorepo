package Android_Apps;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Faculty_App_Login_Credationls extends abstractClass{
	
	
	public WebDriver driver;
	public String Final_Training_Center_CenterCode;
	public String Final_Training_Center_UserName;
	public String Final_Training_Center_Password;
	
	public Faculty_App_Login_Credationls(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	=================== Capture Login Creds OF Faculty from email ==========
	
	@FindBy(xpath = "//input[@placeholder='Enter your inbox here']")
	WebElement Input_Yopmail_Field;
	
	@FindBy(xpath = "//iframe[@id='ifinbox']")
	WebElement Iframe_Mail_Index;
	
	@FindBy(xpath = "//div[normalize-space()='Your Faculty Credentials For Training Center']")
	WebElement Verify_Email_Subject;
	
	@FindBy(xpath = "//iframe[@id='ifmail']")
	WebElement Iframe_MailBox;
	
	@FindBy(xpath = "//*[@id=\"mail\"]/div/div/div[2]/ul/li[1]/span")
	WebElement Capture_Center_Code;
	
	@FindBy(xpath = "//*[@id=\"mail\"]/div/div/div[2]/ul/li[2]/span")
	WebElement Capture_UserName;
	
	@FindBy(xpath = "//*[@id=\"mail\"]/div/div/div[2]/ul/li[3]/span")
	WebElement Capture_Password;
	
	public void Capture_Factuly_App_Login_Creds() {
		String Faculty_Email = Get_Daynamic_Faculty_Email();
		
		Wait_For_element(Input_Yopmail_Field);
		Input_Yopmail_Field.clear();
		Input_Yopmail_Field.sendKeys(Faculty_Email + Keys.ENTER);
		
		driver.switchTo().frame(Iframe_Mail_Index);
		Wait_For_element(Verify_Email_Subject);
		Verify_Email_Subject.click();
		driver.switchTo().defaultContent();
		
		driver.switchTo().frame(Iframe_MailBox);

		String Center_UserName = Capture_UserName.getText();
		System.out.println(Center_UserName);
		Save_Faculty_UserName(Center_UserName);
		String Center_Password = Capture_Password.getText();
		System.out.println(Center_Password);
		Save_Faculty_Password(Center_Password);
		String Center_CenterCode = Capture_Center_Code.getText();
		System.out.println(Center_CenterCode);
		Save_Faculty_Center_Code(Center_CenterCode);
		driver.switchTo().defaultContent();
		


		
	}

}
