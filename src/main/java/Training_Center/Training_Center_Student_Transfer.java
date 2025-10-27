package Training_Center;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Student_Transfer extends abstractClass {

	public WebDriver driver;

	public Training_Center_Student_Transfer(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	========================  Accept Student Transfer ==========

	@FindBy(xpath = "//span[normalize-space()='Student Transfer']")
	WebElement Student_Transfer_Link;

	@FindBy(xpath = "//button[normalize-space()='Pending']")
	WebElement Std_Tranf_Pending_BTN;

	@FindBy(xpath = "(//div[contains(text(),'Transfer Pending')])[1]")
	WebElement STd_Tranf_Pending_Status;

	@FindBy(xpath = "(//img)[6]")
	WebElement Std_Tranf_Change_Status_BTN;

	@FindBy(xpath = "//select[@name='status']")
	WebElement Select_Status_To_Accepected;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Student_Transfer_Change_Status_Submit_BTN;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Status_Successfully_OK_Button;

	public void Accept_Student_Transfer() {
		Wait_For_element(Student_Transfer_Link);
		Student_Transfer_Link.click();
		Wait_For_element(Std_Tranf_Pending_BTN);
		Std_Tranf_Pending_BTN.click();
		for (int i = 0; i < 30; i++) {
			if (isElementVisible(STd_Tranf_Pending_Status)) {
				Wait_For_element(STd_Tranf_Pending_Status);
				Wait_For_element(Std_Tranf_Change_Status_BTN);
				Std_Tranf_Change_Status_BTN.click();
				Wait_For_element(Select_Status_To_Accepected);
				Select_Status_To_Accepected.sendKeys("a" + Keys.ENTER);
				Wait_For_element(Student_Transfer_Change_Status_Submit_BTN);
				Student_Transfer_Change_Status_Submit_BTN.click();
				Wait_For_element(Status_Successfully_OK_Button);
				Status_Successfully_OK_Button.click();
			} else {
				User_logout();
				break;
			}
		}
		
	}

}
