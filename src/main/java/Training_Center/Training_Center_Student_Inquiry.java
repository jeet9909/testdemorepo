package Training_Center;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Student_Inquiry extends abstractClass {

	public WebDriver driver;

	public Training_Center_Student_Inquiry(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	===================== Confirm Student ============

	@FindBy(xpath = "//span[normalize-space()='Student Inquiries']")
	WebElement Student_Inquiries_Link;
	
//	@FindBy(xpath = "(//button[normalize-space()='New Inquiry (437)'])[1]")
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/button[2]")
	WebElement New_Student_Inquery_BTN;

	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;

	@FindBy(xpath = "//a[normalize-space()='Change Status']")
	WebElement Select_Change_Status_Option;

	@FindBy(xpath = "//select[@name='status']")
	WebElement Select_Status_Option;

	@FindBy(xpath = "//body//div[@role='dialog']//div//div//div//div//div[3]")
	WebElement Open_Click_For_Script_Bridge;

	@FindBy(xpath = "//input[@placeholder='Enter Date and Time']")
	WebElement Select_Follow_Date;

	@FindBy(xpath = "//textarea[@placeholder='Enter Remark']")
	WebElement Input_Remark;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Change_Status_Submit_BTN;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Status_Changed_Successfully_Ok_BTN;

	@FindBy(xpath = "//div[normalize-space()='Tic Follow Up']")
	WebElement Verify_Status_Changed_TO_Folloup;

	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_Scheme;

	@FindBy(xpath = "//button[@type='button']")
	WebElement SECC_Information_Save_And_Next_BTN;

	@FindBy(xpath = "//input[@value='Yes']")
	WebElement Select_Yes_Address_Same_As_Present;

	@FindBy(xpath = "//button[@type='button']")
	WebElement Address_Information_Save_And_Next_BTN;

	@FindBy(xpath = "//input[@value='btr']")
	WebElement Select_Radio_BTN;

	@FindBy(xpath = "//button[@type='button']")
	WebElement Personal_Information_Save_And_Next_BTN;

	@FindBy(xpath = "//input[@name='uuid']")
	WebElement Input_UUID;

	@FindBy(xpath = "//input[@placeholder='Choose Thumbnail']")
	WebElement Upload_Thumbnail;

	@FindBy(xpath = "//a[normalize-space()='View']")
	WebElement Verify_Image_Uploaded;

	@FindBy(xpath = "//span[normalize-space()='Submit']")
	WebElement Student_Confirm_Submit_BTN;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Status_Confirm_Successfully_Ok_BTN;

	@FindBy(xpath = "//div[normalize-space()='Tic Confirm']")
	WebElement Verify_Status_Changed_To_Confirm;

	@FindBy(xpath = "(//a[@data-tooltip-id='change-tooltip'][normalize-space()='Change Status'])[1]")
	WebElement Student_Change_Status_Option;

	
	public void Confirm_Student_Inquiry() {
		
		PauseScript(1);
		Wait_For_element(Student_Inquiries_Link);
		Student_Inquiries_Link.click();
		for(int i = 1; i<=435; i++) {
			
		PauseScript(1);
		Wait_For_element(New_Student_Inquery_BTN);
		New_Student_Inquery_BTN.click();
		
		 PauseScript(1);
//			JavascriptExecutor js = (JavascriptExecutor) driver;
//			js.executeScript("arguments[0].scrollIntoView(true);", Student_Change_Status_Option);
		 JavascriptExecutor js = (JavascriptExecutor) driver;
		 js.executeScript("window.scrollBy(250,0)", "");
			PauseScript(1);
			Student_Change_Status_Option.click();
			PauseScript(1);
			Wait_For_element(Select_Status_Option);
			Select_Status_Option.sendKeys("con");
			PauseScript(2);

			Wait_For_element(Open_Click_For_Script_Bridge);
			Open_Click_For_Script_Bridge.click();
			PauseScript(2);
			Wait_For_element(Change_Status_Submit_BTN);
			isElementEnabled(Change_Status_Submit_BTN);
			Change_Status_Submit_BTN.click();
			PauseScript(2);
			Wait_For_element(Select_Scheme); 
//			Select_Scheme.sendKeys("goverment scheme" + Keys.ENTER);
			Select_Scheme.sendKeys("test" + Keys.ENTER);
			Wait_For_element(SECC_Information_Save_And_Next_BTN);
			SECC_Information_Save_And_Next_BTN.click();
			Wait_For_element(Select_Yes_Address_Same_As_Present);
			Select_Yes_Address_Same_As_Present.click();
			Wait_For_element(Address_Information_Save_And_Next_BTN);
			Address_Information_Save_And_Next_BTN.click();
			if (isElementVisible(Select_Radio_BTN)) {
				Wait_For_element(Select_Radio_BTN);
				Select_Radio_BTN.click();

			}

			Wait_For_element(Personal_Information_Save_And_Next_BTN);
			Personal_Information_Save_And_Next_BTN.click();
			Validation_Message();
			Wait_For_element(Input_UUID);
			int STD_UUID = Get_Student_Confirm_UUID();
			int n = 5;
			String Incremented_Value = RequiredString(n) + STD_UUID + "GovScheme";
			Input_UUID.sendKeys(Incremented_Value);
			Save_Student_Confirm_UUID(STD_UUID);
			Wait_For_element(Upload_Thumbnail);
			Upload_Thumbnail.sendKeys(Path());
			Wait_For_element(Verify_Image_Uploaded);
			Wait_For_element(Student_Confirm_Submit_BTN);
			Student_Confirm_Submit_BTN.click();
			Wait_For_element(Status_Confirm_Successfully_Ok_BTN);
			Status_Confirm_Successfully_Ok_BTN.click();
		}
//		int i = 1;
//		while (true) {
//		    try {
//		    	
//				
////				==================
//				
//		        WebElement element = driver.findElement(By.xpath("(//a[@data-tooltip-id='change-tooltip'][normalize-space()='Change Status'])[" + i + "]"));
//		        // Perform your action, e.g.:
//		       
////		        element.click();
//		        // ...other steps as needed
//		        i++;
//		    } catch (NoSuchElementException e) {
//		        break;
//		    }
//		}
		
//		String TIC_Status_Changed = "Tic Confirm";
//		if (Verify_Status_Changed_To_Confirm.getText().contains(TIC_Status_Changed)) {
//
//			System.out.println(Verify_Status_Changed_To_Confirm.getText());
//			
//		}

	}
	public void Confirm_Non_Granted_Course_Student_Inquiry() {
		PauseScript(1);
		Wait_For_element(Student_Inquiries_Link);
		Student_Inquiries_Link.click();
		PauseScript(1);
		int counter = Get_Student_Inq_Student_Name();
		String Final_Value = "testautomationstudent" + counter + "@yopmail.com";
		Searh_Fun(Final_Value);
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Student_Change_Status_Option);
		PauseScript(1);
		Student_Change_Status_Option.click();
		PauseScript(1);
		Wait_For_element(Select_Status_Option);
		Select_Status_Option.sendKeys("con");
		PauseScript(2);
		
		Wait_For_element(Open_Click_For_Script_Bridge);
		Open_Click_For_Script_Bridge.click();
		PauseScript(2);
		Wait_For_element(Change_Status_Submit_BTN);
		isElementEnabled(Change_Status_Submit_BTN);
		Change_Status_Submit_BTN.click();
		PauseScript(2);
//		Wait_For_element(Select_Scheme);
//		Select_Scheme.sendKeys("goverment scheme" + Keys.ENTER);
		Wait_For_element(SECC_Information_Save_And_Next_BTN);
		SECC_Information_Save_And_Next_BTN.click();
		Wait_For_element(Select_Yes_Address_Same_As_Present);
		Select_Yes_Address_Same_As_Present.click();
		Wait_For_element(Address_Information_Save_And_Next_BTN);
		Address_Information_Save_And_Next_BTN.click();
		Wait_For_element(Input_UUID);
		int STD_UUID = Get_Student_Confirm_UUID();
		int n = 5;
		String Incremented_Value = RequiredString(n) + STD_UUID + "NonGranted";
		Input_UUID.sendKeys(Incremented_Value);
		Save_Student_Confirm_UUID(STD_UUID);
		Wait_For_element(Upload_Thumbnail);
		Upload_Thumbnail.sendKeys(Path());
		Wait_For_element(Verify_Image_Uploaded);
		Wait_For_element(Student_Confirm_Submit_BTN);
		Student_Confirm_Submit_BTN.click();
		Wait_For_element(Status_Confirm_Successfully_Ok_BTN);
		Status_Confirm_Successfully_Ok_BTN.click();
		String TIC_Status_Changed = "Tic Confirm";
		if (Verify_Status_Changed_To_Confirm.getText().contains(TIC_Status_Changed)) {
			
			System.out.println(Verify_Status_Changed_To_Confirm.getText());
		}
		
	}
}
