package Main_Site;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Main_Site_Student_Inquiry extends abstractClass {

	
	public WebDriver driver;
	
	public Main_Site_Student_Inquiry(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================ Search Course For Student Inquires ===========
	
	@FindBy(xpath = "//a[@href='trainee']")
//	@FindBy(xpath = "/html/body/section[4]/div/div[2]/div[3]/div/div[2]/a")
	WebElement Trainee_Btn_To_Student_page;
	
	@FindBy(xpath = "//body[1]/section[4]/div[1]/div[1]/h2[1]")
	WebElement Scrollelement;
	
	@FindBy(xpath = "//input[@placeholder='Search for courses']")
	WebElement Search_Granted_Coruse;
	
	@FindBy(xpath = "//button[@type='button']")
	WebElement Course_Search_BTN;
	
	@FindBy(xpath = "//a[normalize-space()='Select']")
	WebElement Course_Select_Btn;
	
//	@FindBy(xpath = "//label[normalize-space()='Sector']")
	@FindBy(xpath = "//*[@id=\"course-select-details\"]/div[1]/div[1]/div/label")
	WebElement Scrollto_Select_BTN;
	
	
	@FindBy(xpath = "(//a[contains(text(),'Select')])[1]")
//	@FindBy(xpath = "(//select[@name='sector'])[1]")
	WebElement Select_Sector;
	
//	@FindBy(xpath = "//option[@value='b89e8590-e76f-488a-a77e-de4cb6d4416a']")
//	WebElement Select_
	
	public void Search_Inquiry()
	{
//		Wait_For_element(Trainee_Btn_To_Student_page);
		
//		Wait_For_element(Scrollelement);
		PauseScript(2);
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", Scrollelement);
//		isElementVisible(Trainee_Btn_To_Student_page);
		PauseScript(2);
//		Trainee_Btn_To_Student_page.click();
//		Wait_For_element(Select_Sector);
//		Select_Sector.sendKeys("textile");
//		PauseScript(5);
		
//		Select_Sector.sendKeys(Keys.ENTER);
//		Trainee_Btn_To_Student_page.click();
		Wait_For_element(Search_Granted_Coruse);
		Search_Granted_Coruse.sendKeys("Electric Vehicle Assembly Operator");
//		Search_Granted_Coruse.sendKeys("Handloom Entrepreneur");
		Wait_For_element(Course_Search_BTN);
		Course_Search_BTN.click();
		Wait_For_element(Course_Select_Btn);
//		JavascriptExecutor js = (JavascriptExecutor) driver;
		Wait_For_element(Scrollto_Select_BTN);
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollto_Select_BTN);
		isElementVisible(Course_Select_Btn);
		PauseScript(2);
		Course_Select_Btn.click();		
	}
	
	
//	================ Send Inquiry with out Tic Code ===========
	
	
	@FindBy(xpath = "//input[@name='name']")
	WebElement Input_Candidate_Name;
	
	@FindBy(xpath = "//input[@name='date_of_birth']")
	WebElement Input_Date_Of_Birth;
	
	@FindBy(xpath = "//select[@name='gender']")
	WebElement Select_Gender_Of_Student;
	
	@FindBy(xpath = "//textarea[@name='address']")
	WebElement Input_Address_OF_Student;
	
	@FindBy(xpath = "(//span[@role='combobox'])[1]")
	WebElement Open_State_DropDown;
	
	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement Input_State_Name;
	
	@FindBy(xpath = "(//span[@role='combobox'])[2]")
	WebElement Open_District_DropDown;
	
	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement Input_District_Name;
	
	@FindBy(xpath = "(//span[@role='combobox'])[3]")
	WebElement Open_City_DropDown;
	
	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement Input_City_Name;
	
	@FindBy(xpath = "(//span[@role='combobox'])[4]")
	WebElement Open_Pincode_DropDown;
	
	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement Input_PinCode;
	
	@FindBy(xpath = "//input[@name='name_of_care']")
	WebElement Input_Fathers_Name;
	
	@FindBy(xpath = "//input[@name='mother_name']")
	WebElement Input_Mothers_Name;
	
	@FindBy(xpath = "(//span[@title='Select Category'])[1]")
	WebElement Open_Cast_Category_DropDown;
	
	@FindBy(xpath = "//input[@aria-label='Search']")
	WebElement Select_Cast_Category;
	
	@FindBy(xpath = "//input[@name='mobile_no']")
	WebElement Input_Personal_Mobile_Number;
	
	@FindBy(xpath = "//input[@name='care_of_mobile_no']")
	WebElement Input_Parents_Mobile_Number;
	
	@FindBy(xpath = "//input[@name='email_id']")
	WebElement Input_Valid_Mail_ID;
	
	@FindBy(xpath = "//input[@value='Save & Next']")
	WebElement Student_Personal_Information_Save_And_Next_BTN;
	
	@FindBy(xpath = "//input[@name='otp_verify']")
	WebElement Input_Master_OTP;
	
	@FindBy(xpath = "//input[@value='Verify']")
	WebElement OTP_Verify_BTN;
	
	@FindBy(xpath = "//input[@name='tic_code']")
	WebElement Input_TIC_Code;
	
	public void Inquiry_Without_TIC_Code()
	{
		Wait_For_element(Input_Candidate_Name);
		int Std_Count = Get_Student_Inq_Student_Name();
		Std_Count++;
//		String incrementedValue = "Test Student Automation" + Std_Count;
		Wait_For_element(Input_Candidate_Name);
		int n = 5;
		String Std_Name = RequiredString(n) +Std_Count + " Christopher";
		Input_Candidate_Name.sendKeys(Std_Name);
//		Input_Candidate_Name.sendKeys("Test Student Automation");
		Wait_For_element(Input_Date_Of_Birth);
		Input_Date_Of_Birth.sendKeys("12052000");
		Wait_For_element(Select_Gender_Of_Student);
		Select_Gender_Of_Student.sendKeys("M" + Keys.ENTER);
		Wait_For_element(Input_Address_OF_Student);
		Input_Address_OF_Student.sendKeys("Test Automation Address");
		Wait_For_element(Open_State_DropDown);
		Open_State_DropDown.click();
		Wait_For_element(Input_State_Name);
		Input_State_Name.sendKeys("punjab" + Keys.ENTER);
		Wait_For_element(Open_District_DropDown);
		Open_District_DropDown.click();
		Wait_For_element(Input_District_Name);
		Input_District_Name.sendKeys("lud" + Keys.ENTER);
		Wait_For_element(Open_City_DropDown);
		Open_City_DropDown.click();
		Wait_For_element(Input_City_Name);
		Input_City_Name.sendKeys("lud" + Keys.ENTER);
		Wait_For_element(Open_Pincode_DropDown);
		Open_Pincode_DropDown.click();
		Wait_For_element(Input_PinCode);
		Input_PinCode.sendKeys("02" + Keys.ENTER); 
		Wait_For_element(Input_Fathers_Name);
		Input_Fathers_Name.sendKeys("Test Father Name");
		Wait_For_element(Input_Mothers_Name);
		Input_Mothers_Name.sendKeys("Test Mother Name");
		Wait_For_element(Open_Cast_Category_DropDown);
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Input_Mothers_Name);
		PauseScript(1);
		Open_Cast_Category_DropDown.click();
		Wait_For_element(Select_Cast_Category);
		Select_Cast_Category.sendKeys("gen" + Keys.ENTER);
		Wait_For_element(Input_Personal_Mobile_Number);
		int Mobile_No_Count = Get_Std_Inq_Mobile_No();
		Mobile_No_Count++;
		String Incremented_Value_Of_Mobile_Number = "9876524" + Mobile_No_Count;
		Save_Std_Inq_Mobile_No(Mobile_No_Count);
		Input_Personal_Mobile_Number.sendKeys(Incremented_Value_Of_Mobile_Number);
		Wait_For_element(Input_Parents_Mobile_Number);
		Input_Parents_Mobile_Number.sendKeys("9783256546");
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", Open_Cast_Category_DropDown);
//		isElementVisible(Open_Cast_Category_DropDown);
		PauseScript(1);
//		Wait_For_element(Open_Cast_Category_DropDown);
		Wait_For_element(Input_Valid_Mail_ID);

		int counter = Get_Student_Inq_Student_Name();
		counter++;
		String incrementedValue = "testautomationstudent" + counter + "@yopmail.com";
		Input_Valid_Mail_ID.sendKeys(incrementedValue);
		PauseScript(1);
		Save_Student_Inq_Student_Name(counter);
		Wait_For_element(Input_TIC_Code);
//		Input_TIC_Code.sendKeys("TIC-250741000200");
		Input_TIC_Code.sendKeys("TIC-250748010399");
		Wait_For_element(Student_Personal_Information_Save_And_Next_BTN);
		Student_Personal_Information_Save_And_Next_BTN.click();
		Wait_For_element(Input_Master_OTP);
		Input_Master_OTP.sendKeys("112233");
		PauseScript(2);
		Wait_For_element(OTP_Verify_BTN);
		OTP_Verify_BTN.click();
		
	}
	
//	==================== Students Course inquires with tic code for transfred student bathes =========
	
	public void Search_Inquiry_For_Student_Transfer()
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollelement);
		PauseScript(2);
		Trainee_Btn_To_Student_page.click();
		Wait_For_element(Select_Sector);
		Select_Sector.sendKeys("a");
		PauseScript(1);
		Select_Sector.sendKeys(Keys.ENTER);
		Wait_For_element(Search_Granted_Coruse);
		Search_Granted_Coruse.sendKeys("Electric Vehicle Service Lead Technician");
//		Search_Granted_Coruse.sendKeys("Conduct Electric Vehicle Charging & Battery Swapping activities at Retail Outlet (Fuel Station)");
		Wait_For_element(Course_Search_BTN);
		Course_Search_BTN.click();
		Wait_For_element(Course_Select_Btn);
		Wait_For_element(Scrollto_Select_BTN);
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollto_Select_BTN);
		isElementVisible(Course_Select_Btn);
		PauseScript(2);
		Course_Select_Btn.click();		
	}
	public void Search_Inquiry_For_Batch_Creation()
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollelement);
		PauseScript(2);
		Trainee_Btn_To_Student_page.click();
		Wait_For_element(Select_Sector);
		Select_Sector.sendKeys("a");
		PauseScript(1);
		Select_Sector.sendKeys(Keys.ENTER);
		Wait_For_element(Search_Granted_Coruse);
//		Search_Granted_Coruse.sendKeys("Electric Vehicle Service Lead Technician");
		Search_Granted_Coruse.sendKeys("Fundamentals of Electric Vehicle Battery Pack Design");
//		Search_Granted_Coruse.sendKeys("New Race course tec");
		Wait_For_element(Course_Search_BTN);
		Course_Search_BTN.click();
		Wait_For_element(Course_Select_Btn);
		Wait_For_element(Scrollto_Select_BTN);
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollto_Select_BTN);
		isElementVisible(Course_Select_Btn);
		PauseScript(2);
		Course_Select_Btn.click();		
	}
	
	@FindBy(xpath = "(//a[normalize-space()='Select'])[2]")
	WebElement Non_Granted_Course_Select_BTN;
	
	public void Search_Inquiry_For_Non_Granted_Courses_Batch_Creation()
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollelement);
		PauseScript(2);
		Trainee_Btn_To_Student_page.click();
		Wait_For_element(Select_Sector);
		Select_Sector.sendKeys("c");
		PauseScript(1);
		Select_Sector.sendKeys(Keys.ENTER);
		Wait_For_element(Search_Granted_Coruse);
		Search_Granted_Coruse.sendKeys("Desk Top Publishing (DTP)");
//		Search_Granted_Coruse.sendKeys("Conduct Electric Vehicle Charging & Battery Swapping activities at Retail Outlet (Fuel Station)");
		Wait_For_element(Course_Search_BTN);
		Course_Search_BTN.click();
		Wait_For_element(Non_Granted_Course_Select_BTN);
		Wait_For_element(Scrollto_Select_BTN);
		js.executeScript("arguments[0].scrollIntoView(true);", Scrollto_Select_BTN);
		isElementVisible(Non_Granted_Course_Select_BTN);
		PauseScript(2);
		Non_Granted_Course_Select_BTN.click();		
	}
	
	
	public void Inquiry_With_TIC_Code()
	{
		Wait_For_element(Input_Candidate_Name);
		int Std_Count = Get_Student_Inq_Student_Name();
		Std_Count++;
//		String incrementedValue = "Test Student Automation" + Std_Count;
		Wait_For_element(Input_Candidate_Name);
		int n = 5;
		String Std_Name = RequiredString(n) +Std_Count + " Christopher";
		Input_Candidate_Name.sendKeys(Std_Name);
//		Input_Candidate_Name.sendKeys("Test Student Automation");
		Wait_For_element(Input_Date_Of_Birth);
		Input_Date_Of_Birth.sendKeys("12052000");
		Wait_For_element(Select_Gender_Of_Student);
		Select_Gender_Of_Student.sendKeys("M" + Keys.ENTER);
		Wait_For_element(Input_Address_OF_Student);
		Input_Address_OF_Student.sendKeys("Test Automation Address");
		Wait_For_element(Open_State_DropDown);
		Open_State_DropDown.click();
		Wait_For_element(Input_State_Name);
		Input_State_Name.sendKeys("punjab" + Keys.ENTER);
		Wait_For_element(Open_District_DropDown);
		Open_District_DropDown.click();
		Wait_For_element(Input_District_Name);
		Input_District_Name.sendKeys("lud" + Keys.ENTER);
		Wait_For_element(Open_City_DropDown);
		Open_City_DropDown.click();
		Wait_For_element(Input_City_Name);
		Input_City_Name.sendKeys("lud" + Keys.ENTER);
		Wait_For_element(Open_Pincode_DropDown);
		Open_Pincode_DropDown.click();
		Wait_For_element(Input_PinCode);
		Input_PinCode.sendKeys("02" + Keys.ENTER); 
		Wait_For_element(Input_Fathers_Name);
		Input_Fathers_Name.sendKeys("Test Father Name");
		Wait_For_element(Input_Mothers_Name);
		Input_Mothers_Name.sendKeys("Test Mother Name");
		Wait_For_element(Open_Cast_Category_DropDown);
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Input_Mothers_Name);
		PauseScript(1);
		Open_Cast_Category_DropDown.click();
		Wait_For_element(Select_Cast_Category);
		Select_Cast_Category.sendKeys("gen" + Keys.ENTER);
		Wait_For_element(Input_Personal_Mobile_Number);
		int Mobile_No_Count = Get_Std_Inq_Mobile_No();
		Mobile_No_Count++;
		String Incremented_Value_Of_Mobile_Number = "9876524" + Mobile_No_Count;
		Save_Std_Inq_Mobile_No(Mobile_No_Count);
		Input_Personal_Mobile_Number.sendKeys(Incremented_Value_Of_Mobile_Number);
		Wait_For_element(Input_Parents_Mobile_Number);
		Input_Parents_Mobile_Number.sendKeys("9783256546");
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", Open_Cast_Category_DropDown);
//		isElementVisible(Open_Cast_Category_DropDown);
		PauseScript(1);
//		Wait_For_element(Open_Cast_Category_DropDown);
		Wait_For_element(Input_Valid_Mail_ID);

		int counter = Get_Student_Inq_Student_Name();
		counter++;
		String incrementedValue = "testautomationstudent" + counter + "@yopmail.com";
		Input_Valid_Mail_ID.sendKeys(incrementedValue);
		PauseScript(1);
		Save_Student_Inq_Student_Name(counter);
//		Wait_For_element(Input_TIC_Code);
		Input_TIC_Code.sendKeys("TIC-250203010268");
		Wait_For_element(Student_Personal_Information_Save_And_Next_BTN);
		Student_Personal_Information_Save_And_Next_BTN.click();
		Wait_For_element(Input_Master_OTP);
		Input_Master_OTP.sendKeys("112233");
		PauseScript(2);
		Wait_For_element(OTP_Verify_BTN);
		OTP_Verify_BTN.click();
		
		
	}
	public void Inquiry_With_TIC_Code_For_Student_Transfer()
	{
		Wait_For_element(Input_Candidate_Name);
		int Std_Count = Get_Student_Inq_Student_Name();
		Std_Count++;
//		String incrementedValue = "Test Student Automation" + Std_Count;
		Wait_For_element(Input_Candidate_Name);
		int n = 5;
		String Std_Name = RequiredString(n) +Std_Count + " Christopher";
		Input_Candidate_Name.sendKeys(Std_Name);
//		Input_Candidate_Name.sendKeys("Test Student Automation");
		Wait_For_element(Input_Date_Of_Birth);
		Input_Date_Of_Birth.sendKeys("12052000");
		Wait_For_element(Select_Gender_Of_Student);
		Select_Gender_Of_Student.sendKeys("M" + Keys.ENTER);
		Wait_For_element(Input_Address_OF_Student);
		Input_Address_OF_Student.sendKeys("Test Automation Address");
		Wait_For_element(Open_State_DropDown);
		Open_State_DropDown.click();
		Wait_For_element(Input_State_Name);
		Input_State_Name.sendKeys("punjab" + Keys.ENTER);
		Wait_For_element(Open_District_DropDown);
		Open_District_DropDown.click();
		Wait_For_element(Input_District_Name);
		Input_District_Name.sendKeys("lud" + Keys.ENTER);
		Wait_For_element(Open_City_DropDown);
		Open_City_DropDown.click();
		Wait_For_element(Input_City_Name);
		Input_City_Name.sendKeys("lud" + Keys.ENTER);
		Wait_For_element(Open_Pincode_DropDown);
		Open_Pincode_DropDown.click();
		Wait_For_element(Input_PinCode);
		Input_PinCode.sendKeys("02" + Keys.ENTER); 
		Wait_For_element(Input_Fathers_Name);
		Input_Fathers_Name.sendKeys("Test Father Name");
		Wait_For_element(Input_Mothers_Name);
		Input_Mothers_Name.sendKeys("Test Mother Name");
		Wait_For_element(Open_Cast_Category_DropDown);
		PauseScript(1);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", Input_Mothers_Name);
		PauseScript(1);
		Open_Cast_Category_DropDown.click();
		Wait_For_element(Select_Cast_Category);
		Select_Cast_Category.sendKeys("gen" + Keys.ENTER);
		Wait_For_element(Input_Personal_Mobile_Number);
		int Mobile_No_Count = Get_Std_Inq_Mobile_No();
		Mobile_No_Count++;
		String Incremented_Value_Of_Mobile_Number = "9876524" + Mobile_No_Count;
		Save_Std_Inq_Mobile_No(Mobile_No_Count);
		Input_Personal_Mobile_Number.sendKeys(Incremented_Value_Of_Mobile_Number);
		Wait_For_element(Input_Parents_Mobile_Number);
		Input_Parents_Mobile_Number.sendKeys("9783256546");
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].scrollIntoView(true);", Open_Cast_Category_DropDown);
//		isElementVisible(Open_Cast_Category_DropDown);
		PauseScript(1);
//		Wait_For_element(Open_Cast_Category_DropDown);
		Wait_For_element(Input_Valid_Mail_ID);
		
		int counter = Get_Student_Inq_Student_Name();
		counter++;
		String incrementedValue = "testautomationstudent" + counter + "@yopmail.com";
		Input_Valid_Mail_ID.sendKeys(incrementedValue);
		PauseScript(1);
		Save_Student_Inq_Student_Name(counter);
//		Wait_For_element(Input_TIC_Code);
		Input_TIC_Code.sendKeys("TIC-250252010269");
		Wait_For_element(Student_Personal_Information_Save_And_Next_BTN);
		Student_Personal_Information_Save_And_Next_BTN.click();
		Wait_For_element(Input_Master_OTP);
		Input_Master_OTP.sendKeys("112233");
		PauseScript(2);
		Wait_For_element(OTP_Verify_BTN);
		OTP_Verify_BTN.click();
		
		
	}
	
}
