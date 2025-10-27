package Oem;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Change_Password extends abstractClass {

	private WebDriver driver;

	public OEM_Change_Password(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	=================== OEM Login ====================================

	@FindBy(xpath = "//input[@placeholder=\"Enter Email\"]")
	WebElement Enter_Email;

	@FindBy(xpath = "//input[@placeholder=\"Enter Password\"]")
	WebElement Enter_Password;

	@FindBy(xpath = "//button[@id=\"kt_sign_in_submit\"]")
	WebElement Submit_BTN;

	@FindBy(xpath = "//h1[normalize-space()=\"Dashboard\"]")
	WebElement Verify_Dashboad;

	public void Login(String Email, String Pass) throws InterruptedException {
		Thread.sleep(1000);
		Wait_For_element(Enter_Email);
		Enter_Email.sendKeys(Email);
		Wait_For_element(Enter_Password);
		Enter_Password.sendKeys(Pass);
		Wait_For_element(Submit_BTN);
		Submit_BTN.click();
		Thread.sleep(1000);
		System.out.println("Verify that page redirects to " + Verify_Dashboad.getText());
		Thread.sleep(1000);
	}

//	============= experiment case ========

	public void Oem_Login_From_Mwethods() {
		String Oem_Url = "http://192.168.11.55/khushbu/nirbhar_qa/oem";
		String Oem_Email = "oem@gmail.com";
		String Oem_Pass = "Oem@123!";
		driver.get(Oem_Url);
//	System.out.println(Verify_Center_Login_page.getText());
		Enter_Email.sendKeys(Oem_Email);
		Enter_Password.sendKeys(Oem_Pass);
//	Input_Center_Password.sendKeys("Test@123");
//	Input_Center_Code.sendKeys(Final_Training_Center_CenterCode);
		Submit_BTN.click();
	}
}
