package Training_Center;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Employees extends abstractClass{
	
	
	public WebDriver driver;
	
	public Training_Center_Employees(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	======================= Add Employee ===================
	
	@FindBy(xpath = "//span[normalize-space()='Employees']")
	WebElement Training_Employees_Link;

	@FindBy(xpath = "//button[normalize-space()='Add Employee']")
	WebElement Employee_Add_BTN;
	
	public void Training_Add_Employees()
	{
		Wait_For_element(Training_Employees_Link);
		Training_Employees_Link.click();
		Wait_For_element(Employee_Add_BTN);
		Employee_Add_BTN.click();
	}
	
	
//	======== Enter Basic Details Section ==============
	
	@FindBy(xpath = "//input[@placeholder='Enter First Name']")
	WebElement Enter_First_name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Middle Name']")
	WebElement Enter_Middle_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Last Name']")
	WebElement Enter_Last_Name;
	
	@FindBy(xpath = "//input[@placeholder='Enter Mobile No']")
	WebElement Enter_MobileNumber;
	
	@FindBy(xpath = "//input[@placeholder='Enter Email ID']")
	WebElement Enter_Email_ID;
	
	@FindBy(xpath = "//input[@placeholder='Enter Aadhar Card No']")
	WebElement Enter_Aadhar_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Pan Card No']")
	WebElement Enter_Pan_Card_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Qualification']")
	WebElement Enter_Employee_Qualification;
	
	
	public void Employees_Basic_Details_Section()
	{		
		Enter_First_name.sendKeys("Test");
		Enter_Middle_Name.sendKeys("Demo");
		Enter_Last_Name.sendKeys("Jack");
		
		try {
			int counter = getcountfor_training_Cen_EMP();
			String Faculty_Email = "starkindustries" + counter + "@yopmail.com";
			String Inc_Mobilr_Val = "7383" + counter + "0104";
			String Inc_Aadhar_Val = "32145" + counter + "59872";
			String Inc_Pan_Val = "DOING2" + counter + "4F";
			
			String Inc_EMP_Code_Val = "213" + counter + "21";
			String Inc_Enroll_Val = "21" + counter + "231";
			Enter_Email_ID.sendKeys(Faculty_Email);
			Enter_MobileNumber.sendKeys(Inc_Mobilr_Val);
			Enter_Aadhar_Number.sendKeys(Inc_Aadhar_Val);
			Enter_Pan_Card_Number.sendKeys(Inc_Pan_Val);
			Enter_Employee_Qualification.sendKeys("M.C.A.");
			
			Enter_Enrollment_Number.sendKeys(Inc_Enroll_Val);
			Enter_Employee_code.sendKeys(Inc_EMP_Code_Val);
			Thread.sleep(1000);
			counter++;
			save_countfor_training_Cen_EMP(counter);
			Save_Daynamic_Faculty_Email(Faculty_Email);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	
//	=========== Enter Work Information Section =============
	
	
	@FindBy(xpath = "//input[@placeholder='Enter Enrollment No']")
	WebElement Enter_Enrollment_Number;
	
	@FindBy(xpath = "//input[@placeholder='Enter Employee Code']")
	WebElement Enter_Employee_code;
	
	@FindBy(xpath = "(//select[@name='department_id'])[1]")
	WebElement Department_DropDown;
	 
//	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[4]/select/option[4]")
//	WebElement Select_Department_Option;
	
	@FindBy(xpath = "//select[@name='designation_id']")
	WebElement Designation_DropDown;
	
//	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[2]/div/div[5]/select/option[2]")
//	WebElement Select_Designation_Option;
	
	@FindBy(xpath = "//input[@placeholder='Enter Joining Date']")
	WebElement Enter_Date_Of_Joining;
	
	@FindBy(xpath = "//input[@placeholder='Enter Experience']")
	WebElement Enter_Experince;
	
	public void Employee_Work_Information() 
	{
		
		Department_DropDown.sendKeys("t" + Keys.ENTER);
		Designation_DropDown.sendKeys("t" + Keys.ENTER);
		Enter_Date_Of_Joining.sendKeys("19112024");
		Enter_Experince.sendKeys("2");
		
	}
	
//	===================== Enter Personal Information Section =============
	
	@FindBy(xpath = "//select[@name='gender']")
	WebElement Select_Gender_DropDown;
	
//	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[2]/select/option[2]")
//	WebElement Select_Male_Option;
	
	@FindBy(xpath = "//select[@name='marital_status']")
	WebElement Select_Marital_Status_DropDown;
	
//	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[1]/div[3]/div/div[3]/select/option[2]")
//	WebElement Select_Single_Option;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter Address']")
	WebElement Enter_Address;
	
	
	@FindBy(xpath = "//body[1]/div[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[2]/div[1]/div[1]/div[1]/div[1]/form[1]/div[3]/div[2]/div[4]/div[1]/div[1]/div[1]/div[2]")
	WebElement Select_PinCode;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Enter_pinCode;
	
	@FindBy(xpath = "//input[@placeholder='Enter Area']")
	WebElement Enter_Area;
	
	
	public void  Employee_Persoal_Information() throws InterruptedException
	{
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)", "");
		Select_Gender_DropDown.sendKeys("m" + Keys.ENTER);
//		Select_Male_Option.click();
		Select_Marital_Status_DropDown.sendKeys("s" + Keys.ENTER);
//		Select_Single_Option.click();
		Enter_Address.sendKeys("Demo Address");
		Select_PinCode.click();
		Enter_pinCode.sendKeys("285");
		Thread.sleep(800);
		Enter_pinCode.sendKeys(Keys.ENTER);
		
	}
	
//	===================== Enter employee is faculty =================
	
	@FindBy(xpath = "//input[@name='is_tot']")
	WebElement Select_Is_Faculty;
	
	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div/div/form/div[4]/div/div[2]/div/div/div[1]")
	WebElement Select_Sector_Dropdown;
	
	@FindBy(xpath = "(//input[@role='combobox'])[2]")
	WebElement Enter_Sector;
	
	@FindBy(xpath = "//input[@placeholder='Enter faculty number']")
	WebElement Enter_Faculty_Number;
	
	@FindBy(xpath = "(//input[@name='media_url'])[1]")
	WebElement Upload_Faculty_Certificate;
	
	public void Employee_Is_Faculty_Details()
	{
		Select_Is_Faculty.click();
		Select_Sector_Dropdown.click();
		Enter_Sector.sendKeys(Keys.ENTER);
		Select_Sector_Dropdown.click();
		Enter_Sector.sendKeys(Keys.ENTER);
		
		int counter = Get_Faculty_No();
		counter ++;
		String Fac_no = "facemp110" + counter;
		Enter_Faculty_Number.sendKeys(Fac_no);
		
		Save_Faculty_No(counter);
//		Enter_Faculty_Number.sendKeys("2");
		Upload_Faculty_Certificate.sendKeys(Path());
		
	}
	
//	=============================== Enter Login Information Section ================================
	
	
	@FindBy(xpath = "//select[@name='role_id']")
	WebElement Select_Role_DropDown;
	
	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Enter_Password;
	
	@FindBy(xpath = "(//button[@data-kt-employees-modal-action='submit'])[1]")
	WebElement Add_Employee_Submit_BTN;
	
	public void Employee_Login_Information() throws InterruptedException
	{
		Wait_For_element(Select_Role_DropDown);
		Select_Role_DropDown.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Enter_Password);
		Enter_Password.sendKeys("Test@123");
		Wait_For_element(Add_Employee_Submit_BTN);
		Thread.sleep(2000);
		Add_Employee_Submit_BTN.click();
		Validation_Message();
	}

//	===================== Employee Edit =====================
}
