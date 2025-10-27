package TIC_Center_Body;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Student_Inquiry extends abstractClass {

	public WebDriver driver;

	public Central_Body_Student_Inquiry(WebDriver driver) {

		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	================= Assign Center Of Student That Inquery with out Tic Code =============

	@FindBy(xpath = "//span[normalize-space()='Student Inquiries']")
	WebElement Student_Inquiry_Link;

	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;

	@FindBy(xpath = "//a[normalize-space()='Change Status']")
	WebElement Select_Change_Status_Option;

	@FindBy(xpath = "//select[@name='status']")
	WebElement Select_Change_Status;

	@FindBy(xpath = "//input[@placeholder='Enter Date and Time']")
	WebElement Select_Today_Date;

	@FindBy(xpath = "(//button[@type='submit'])[2]")
	WebElement Status_Submit_BTN;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Status_Successfully_Ok_BTN;

	@FindBy(xpath = "//div[normalize-space()='Follow Up']")
	WebElement Verify_Status_Successfully_Changed_To_Follow_UP;

	@FindBy(xpath = "//h5[normalize-space()='TIC-250203010268']")
	WebElement Confirm_Training_Center_For_Student;

	@FindBy(xpath = "//button[normalize-space()='Assign']")
	WebElement Select_Center_To_Asign;

	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Asign_Center_Submit_BTN;

	@FindBy(xpath = "//div[normalize-space()='Assign Center']")
	WebElement Verify_Status_Changed_To_Assign_Center_Successfully;

	public void Assign_Center_Of_Student_Inq() {
		Wait_For_element(Student_Inquiry_Link);
		Student_Inquiry_Link.click();
		PauseScript(1);
		int counter = Get_Student_Inq_Student_Name();
		String Final_Value = "testautomationstudent" + counter + "@yopmail.com";
		Searh_Fun(Final_Value);
		PauseScript(1);
		Wait_For_element(Change_Status_Option);
		Change_Status_Option.click();
//		PauseScript(1);
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", Select_Change_Status_Option);
//		PauseScript(1);
//		Wait_For_element(Select_Change_Status_Option);
//		Select_Change_Status_Option.click();
//	
//		if (Verify_Status_Successfully_Changed_To_Follow_UP.getText().contains(Status_1)) {
//			System.out.println(Verify_Status_Successfully_Changed_To_Follow_UP.getText());

//			Wait_For_element(Action_DropDown);
//			Action_DropDown.click();
//			Wait_For_element(Select_Change_Status_Option);
//			Select_Change_Status_Option.click();
//		Status Change to Assign Center = TIC-250203010268
			Wait_For_element(Select_Change_Status);
			Select_Change_Status.sendKeys("a" + Keys.ENTER);

			String TIC_Code = "TIC-250203010268";
			if (Confirm_Training_Center_For_Student.getText().contains(TIC_Code)) {

				Wait_For_element(Select_Center_To_Asign);
				Select_Center_To_Asign.click();
				Wait_For_element(Asign_Center_Submit_BTN);
				Asign_Center_Submit_BTN.click();
				Wait_For_element(Status_Successfully_Ok_BTN);
				Status_Successfully_Ok_BTN.click();
				String Status = "Assign Center";
				if (Verify_Status_Changed_To_Assign_Center_Successfully.getText().contains(Status)) {
					System.out.println(Verify_Status_Changed_To_Assign_Center_Successfully.getText());
				}
//			}
		}
	}
	
//	============= Assign cener for non granted courses ===================
	
	@FindBy(xpath = "(//input[@role='combobox'])[2]")
	WebElement Select_State_Option;
	
	@FindBy(xpath = "(//input[@placeholder='Search Center'])[1]")
	WebElement Input_Training_Center_Code;
	
	@FindBy(xpath = "(//button[normalize-space()='Search'])[1]")
	WebElement Select_Service_Center_Search_BTN;
	
	public void Assign_Center_Of_Non_Granted_Course_Student_Inq() {
		Wait_For_element(Student_Inquiry_Link);
		Student_Inquiry_Link.click();
		PauseScript(1);
		int counter = Get_Student_Inq_Student_Name();
		String Final_Value = "testautomationstudent" + counter + "@yopmail.com";
		Searh_Fun(Final_Value);
		PauseScript(1);
		Wait_For_element(Change_Status_Option);
		Change_Status_Option.click();
		Wait_For_element(Select_Change_Status);
		Select_Change_Status.sendKeys("a" + Keys.ENTER);
		
		Wait_For_element(Select_State_Option);
		Select_State_Option.sendKeys("punjab" + Keys.ENTER);
		Wait_For_element(Input_Training_Center_Code);
		Input_Training_Center_Code.sendKeys("TIC-250203010268");
		Wait_For_element(Select_Service_Center_Search_BTN);
		Select_Service_Center_Search_BTN.click();
		
		String TIC_Code = "TIC-250203010268";
		if (Confirm_Training_Center_For_Student.getText().contains(TIC_Code)) {
			
			Wait_For_element(Select_Center_To_Asign);
			Select_Center_To_Asign.click();
			Wait_For_element(Asign_Center_Submit_BTN);
			Asign_Center_Submit_BTN.click();
			Wait_For_element(Status_Successfully_Ok_BTN);
			Status_Successfully_Ok_BTN.click();
			String Status = "Assign Center";
			if (Verify_Status_Changed_To_Assign_Center_Successfully.getText().contains(Status)) {
				System.out.println(Verify_Status_Changed_To_Assign_Center_Successfully.getText());
			}
		}
	}

}
