package Training_Center;


import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Batch_Creations extends abstractClass {

	public WebDriver driver;

	public Training_Center_Batch_Creations(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	====================== Create batch for those how transfred fro  another tic ======

	@FindBy(xpath = "//span[normalize-space()='Batch Creations']")
	WebElement Batch_Creations_link;

	@FindBy(xpath = "//button[normalize-space()='Add Batch']")
	WebElement Create_Batch_Add_BTN;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div/div/div/div[1]/div/div/div/div[1]/div[2]")
	WebElement Open_Course_Name_DropDown;

	@FindBy(xpath = "(//input[@role='combobox'])[1]")
	WebElement Select_Course_Name;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div/div/div[1]/div[2]/div/div/div/div[1]/div[2]")
	WebElement Open_Faculty_Name_DropDown;

	@FindBy(xpath = "(//input[@role='combobox'])[2]")
	WebElement Select_Faculty_Name;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div/div/div[1]/div[3]/div/div/div/div[1]/div[2]")
	WebElement Open_Scheme_DropDown;

	@FindBy(xpath = "(//input[@role='combobox'])[3]")
	WebElement Select_Scheme_Name;

	@FindBy(xpath = "//input[@name='min_strength']")
//	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/div/form/div/div/div[2]/div[1]/div/input")
	WebElement Get_Min_Size_Of_Batch;

	@FindBy(xpath = "//input[@name='max_strength']")
	WebElement Get_Max_Size_Of_Batch;

//	@FindBy(xpath = "(//input[@type='checkbox'])[2]")

	@FindBy(xpath = "//span[normalize-space()='Submit']")
	WebElement Create_Batch_Submit_BTN;

	public void Create_Batch_For_Transfred_Students() {
		Wait_For_element(Batch_Creations_link);
		Batch_Creations_link.click();
		Wait_For_element(Create_Batch_Add_BTN);
		Create_Batch_Add_BTN.click();
		Wait_For_element(Open_Course_Name_DropDown);
		Open_Course_Name_DropDown.click();
		Wait_For_element(Select_Course_Name);
		Select_Course_Name.sendKeys("Electric Vehicle Service Lead Technician" + Keys.ENTER);
		Wait_For_element(Open_Faculty_Name_DropDown);
		Open_Faculty_Name_DropDown.click();
		Wait_For_element(Select_Faculty_Name);
		Select_Faculty_Name.sendKeys("chris" + Keys.ENTER);
		Wait_For_element(Open_Scheme_DropDown);
		Open_Scheme_DropDown.click();
		Wait_For_element(Select_Scheme_Name);
		Select_Scheme_Name.sendKeys("test grand66" + Keys.ENTER);
		String Current_Batch_Min_Size = Get_Min_Size_Of_Batch.getAttribute("value");
		String Current_Batch_Max_Size = Get_Max_Size_Of_Batch.getAttribute("value");

		System.out.println("batch Min Value:- " + Get_Min_Size_Of_Batch.getAttribute("value"));
		System.out.println("batch Max Value:- " + Current_Batch_Max_Size);

		int i = Integer.parseInt(Current_Batch_Min_Size);
		int j = Integer.parseInt(Current_Batch_Max_Size);

		String Xpath1 = "(//input[@type='checkbox'])[";
		String Xpath2 = "]";
		int I = 2;
		for (i = 0; i <= j; i++) {
			String Final_Valuse = Integer.toString(I);

			String Final_Select_Student_Xpath = Xpath1 + Final_Valuse + Xpath2;
			WebElement element = driver.findElement(By.xpath(Final_Select_Student_Xpath));
			if (isElementVisible(element)) {

				element.click();
				System.out.println("Daynamic Xpath of the Student Chekbox:- " + Final_Select_Student_Xpath);
				I++;
			} else {
				break;
			}
		}
		Wait_For_element(Create_Batch_Submit_BTN);
		Create_Batch_Submit_BTN.click();
	}

//	============= Create Batch For Confirmed Students =============
	
	public void Create_Batch_For_Confirmed_Student()
	{
		Wait_For_element(Batch_Creations_link);
		Batch_Creations_link.click();
		Wait_For_element(Create_Batch_Add_BTN);
		Create_Batch_Add_BTN.click();
		Wait_For_element(Open_Course_Name_DropDown);
		Open_Course_Name_DropDown.click();
		Wait_For_element(Select_Course_Name);
		Select_Course_Name.sendKeys("Electric Vehicle Service Lead Technician" + Keys.ENTER);
		Wait_For_element(Open_Faculty_Name_DropDown);
		Open_Faculty_Name_DropDown.click();
		Wait_For_element(Select_Faculty_Name);
		Select_Faculty_Name.sendKeys("chris" + Keys.ENTER);
		Wait_For_element(Open_Scheme_DropDown);
		Open_Scheme_DropDown.click();
		Wait_For_element(Select_Scheme_Name);
//		Select_Scheme_Name.sendKeys("goverment scheme" + Keys.ENTER);
		Select_Scheme_Name.sendKeys("Test" + Keys.ENTER);
		String Current_Batch_Min_Size = Get_Min_Size_Of_Batch.getAttribute("value");
		String Current_Batch_Max_Size = Get_Max_Size_Of_Batch.getAttribute("value");

		System.out.println("batch Min Value:- " + Current_Batch_Min_Size);
		System.out.println("batch Max Value:- " + Current_Batch_Max_Size);

//		int i = Integer.parseInt(Current_Batch_Min_Size);
		int Max = Integer.parseInt(Current_Batch_Max_Size);

		String Xpath1 = "(//input[@type='checkbox'])[";
		String Xpath2 = "]";
		int I = 2;
		for (int i = 0; i <= Max; i++) {
			String Final_Valuse = Integer.toString(I);

			String Final_Select_Student_Xpath = Xpath1 + Final_Valuse + Xpath2;
			WebElement element = driver.findElement(By.xpath(Final_Select_Student_Xpath));
			if (isElementVisible(element)) {

				element.click();
				System.out.println("Daynamic Xpath of the Student Chekbox:- " + Final_Select_Student_Xpath);
				I++;
				if (I==Max) {
					break;
					
				}
			}
		}
		Wait_For_element(Create_Batch_Submit_BTN);
		Create_Batch_Submit_BTN.click();
	}
//	================== Create Batch For Non Granted Students ==============
	
	public void Create_Batch_For_Non_Granted_Students() {
		Wait_For_element(Batch_Creations_link);
		Batch_Creations_link.click();
		Wait_For_element(Create_Batch_Add_BTN);
		Create_Batch_Add_BTN.click();
		Wait_For_element(Open_Course_Name_DropDown);
		Open_Course_Name_DropDown.click();
		Wait_For_element(Select_Course_Name);
		Select_Course_Name.sendKeys("Desk Top Publishing (DTP)" + Keys.ENTER);
		Wait_For_element(Open_Faculty_Name_DropDown);
		Open_Faculty_Name_DropDown.click();
		Wait_For_element(Select_Faculty_Name);
		Select_Faculty_Name.sendKeys("chris" + Keys.ENTER);
		/*
		 * Wait_For_element(Open_Scheme_DropDown); Open_Scheme_DropDown.click();
		 * Wait_For_element(Select_Scheme_Name);
		 * Select_Scheme_Name.sendKeys("goverment scheme" + Keys.ENTER); String
		 * Current_Batch_Min_Size = Get_Min_Size_Of_Batch.getAttribute("value"); String
		 * Current_Batch_Max_Size = Get_Max_Size_Of_Batch.getAttribute("value");
		 * 
		 * System.out.println("batch Min Value:- " +
		 * Get_Min_Size_Of_Batch.getAttribute("value"));
		 * System.out.println("batch Max Value:- " + Current_Batch_Max_Size);
		 *
		*int i = Integer.parseInt(Current_Batch_Min_Size);
		*int j = Integer.parseInt(Current_Batch_Max_Size);*/

		String Xpath1 = "(//input[@type='checkbox'])[";
		String Xpath2 = "]";
		int I = 2;
		for (int i = 0; i < 40; i++) {
			String Final_Valuse = Integer.toString(I);

			String Final_Select_Student_Xpath = Xpath1 + Final_Valuse + Xpath2;
			WebElement element = driver.findElement(By.xpath(Final_Select_Student_Xpath));
			if (isElementVisible(element)) {

				element.click();
				System.out.println("Daynamic Xpath of the Student Chekbox:- " + Final_Select_Student_Xpath);
				I++;
			} else {
				break;
			}
		}
		Wait_For_element(Create_Batch_Submit_BTN);
		Create_Batch_Submit_BTN.click();
	}
	
//	=========== Fetch batch Code Of Recent created batch ===========

	@FindBy(xpath = "//*[@id=\"kt_table_employees\"]/tbody/tr[1]/td[3]")
	WebElement Get_Batch_Cdoe_OF_Created_For_Transfred_Student;

	public void Store_Vaule_Of_Created_Batch() {
		Wait_For_element(Get_Batch_Cdoe_OF_Created_For_Transfred_Student);
		String Get_Batch_Code = Get_Batch_Cdoe_OF_Created_For_Transfred_Student.getText();

		System.out.println("Captured Batch Code:- " + Get_Batch_Code);
		Save_Transfred_STD_Batch_Code(Get_Batch_Code);
	}

//	======================== Add Batch start date & End Date ==============

	@FindBy(xpath = "//a[normalize-space()='Add Date']")
	WebElement Add_Date_Icon_BTN;

	@FindBy(xpath = "//input[@placeholder='Enter Start Date']")
	WebElement Input_Start_Date;
	
	@FindBy(xpath = "//input[@placeholder='Enter End Date']")
	WebElement Input_End_Date;
	
	@FindBy(xpath = "//input[@name='email_screenshot']")
	WebElement Upload_Email_Screenshot;
	
//	@FindBy(xpath = "//button[normalize-space()='Submit']")
	@FindBy(xpath = "(//button[normalize-space()='Submit'])[1]")
	WebElement Batch_Add_Date_Submit_Button;

	@FindBy(xpath = "//body//div[@role='dialog']//div//div//div//div[2]")
	WebElement Open_Click;
	
	@FindBy(xpath = "//a[@data-tooltip-id='view-tooltip']")
	WebElement Verify_Image_Uploaded;
	
	public void Add_Batch_Start_And_End_Date() {
		Wait_For_element(Batch_Creations_link);
		Batch_Creations_link.click();
		String batchcode = Get_Transfred_STD_Batch_Code();
		System.out.println("Verify Batch code:- " + batchcode);
		PauseScript(2);
		Searh_Fun(batchcode);
		PauseScript(1);
		Wait_For_element(Add_Date_Icon_BTN);
		Add_Date_Icon_BTN.click();
		Wait_For_element(Input_Start_Date);

		LocalDate tomorrow = LocalDate.now().plusDays(1);
	
		System.out.println("Current System Date:- " + LocalDate.now());
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy"); 
		String formattedDate = tomorrow.format(formatter);
		
		System.out.println("Actual Inputed Date:- " + formattedDate );
			Input_Start_Date.sendKeys(formattedDate);
		
		PauseScript(1);
		Upload_Email_Screenshot.sendKeys(Path());
		Wait_For_element(Open_Click);
		Open_Click.click();
		Wait_For_element(Verify_Image_Uploaded);
		Batch_Add_Date_Submit_Button.click();
		Validation_Message();
	}
}
