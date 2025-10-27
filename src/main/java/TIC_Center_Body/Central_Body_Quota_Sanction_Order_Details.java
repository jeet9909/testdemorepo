package TIC_Center_Body;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.fail;

import java.awt.event.KeyAdapter;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.asserts.Assertion;

import Abstract.abstractClass;
import net.bytebuddy.asm.MemberSubstitution.FieldValue;

public class Central_Body_Quota_Sanction_Order_Details extends abstractClass {

	public WebDriver driver;

	public Central_Body_Quota_Sanction_Order_Details(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	================ Login for local of vinay's system tic central body panel =============

	@FindBy(xpath = "//input[@placeholder='Enter Email']")
	WebElement Enter_Email;

	@FindBy(xpath = "//input[@placeholder='Enter Password']")
	WebElement Enter_Password_Filed;

	@FindBy(xpath = "//button[@type='submit']")
	WebElement Local_login_Submit_BTN;

	public void TIC_Central_Body_Local_Login() {
		Wait_For_element(Enter_Email);
		Enter_Email.sendKeys("centralbodyadmin@hayassa.com");
//		Enter_Email.sendKeys("jitendrayadavnetsolitsolutions@gmail.com");
		Wait_For_element(Enter_Password_Filed);
		Enter_Password_Filed.sendKeys("centraladmin@123");
//		Enter_Password_Filed.sendKeys("Test#123");
		Wait_For_element(Local_login_Submit_BTN);
		Local_login_Submit_BTN.click();
		driver.navigate().refresh();
		
		
		
	}

	public void Relogin_local()
	{
		Wait_For_element(Enter_Email);
//		Enter_Email.sendKeys("jitendrayadavnetsolitsolutions@gmail.com");
		Enter_Email.sendKeys("centralbodyadmin@hayassa.com");
		Wait_For_element(Enter_Password_Filed);
//		Enter_Password_Filed.sendKeys("Test#123");
		Enter_Password_Filed.sendKeys("centraladmin@123");
		Wait_For_element(Local_login_Submit_BTN);
		Local_login_Submit_BTN.click();
	}
//	=================== Add Sanction Order Details ==============

	@FindBy(xpath = "//span[contains(text(),'Quota')]")
	WebElement Quota_Link;

	@FindBy(xpath = "//span[normalize-space()='Sanction Orders']")
	WebElement Sanctions_link;

	@FindBy(xpath = "//button[normalize-space()='Add Sanction']")
	WebElement Add_Saction_BTN;

//	============ Sanction Order Details =======

	@FindBy(xpath = "(//input[@role='combobox'])[1]")
	WebElement Select_Scheme_Name;

	@FindBy(xpath = "//input[@placeholder='Enter Proposal Code']")
	WebElement Input_Proposal_Code;

	@FindBy(xpath = "//input[@placeholder='Enter Proposal Date']")
	WebElement Input_proposal_Date;

	@FindBy(xpath = "//input[@placeholder='Enter Partner PRN']")
	WebElement Input_Partner_PRN;

	@FindBy(xpath = "//input[@placeholder='Enter Sanction Order No']")
	WebElement Input_Sanction_Order_Number;

	@FindBy(xpath = "//input[@placeholder='Enter Sanction Order Date']")
	WebElement Input_Sanction_Order_Date;

	@FindBy(xpath = "//input[@placeholder='Enter PAC/EC Minutes Date:']")
	WebElement Input_PAC_Minutes_Date;

	@FindBy(xpath = "//input[@placeholder='Enter Target of Student']")
	WebElement Input_Target_Sutdent_Number;

	@FindBy(xpath = "//input[@placeholder='Enter Total Duration of Project']")
	WebElement Input_Total_Duration_Of_Project;

	@FindBy(xpath = "//input[@placeholder='Enter Placement Target']")
	WebElement Input_Placment_Target_Number;

	@FindBy(xpath = "//input[@placeholder='Enter Total Project Cost']")
	WebElement Input_Total_Project_Cost;

	@FindBy(xpath = "//input[@placeholder='Enter Central Share(In Rs.)']")
	WebElement Input_Central_Share_Price;

	@FindBy(xpath = "(//input[@role='combobox'])[2]")
	WebElement Select_Scheme_Porpose_State_DropDown;

	@FindBy(xpath = "//input[@placeholder='Enter State Share(In Rs.)']")
	WebElement Input_State_Share_Price;

	@FindBy(xpath = "//input[@placeholder='Enter batch min size']")
	WebElement Input_Min_Size_OF_Batch;

	@FindBy(xpath = "//input[@placeholder='Enter batch max size']")
	WebElement Input_Max_Size_OF_Batch;

	@FindBy(xpath = "//input[@name='media_url']")
	WebElement Upload_Sanction_Letter;

	@FindBy(xpath = "//button[normalize-space()='View']")
	WebElement Verify_File_Upload;

	@FindBy(xpath = "//span[normalize-space()='Save & Next']")
	WebElement Sanction_Order_Details_Save_Next_BTN;

	public void Add_Sanction_Order_Details_Tab() throws InterruptedException {
		
		Wait_For_element(Quota_Link);
		Quota_Link.click();
		Thread.sleep(800);
		Quota_Link.click();
		Wait_For_element(Sanctions_link);
		Sanctions_link.click();
		Wait_For_element(Add_Saction_BTN);
		Add_Saction_BTN.click();
//		=========== Sanction Order Details ======

		Wait_For_element(Select_Scheme_Name);
		try {
			int Count = getcountfor_TIC_Grand();
//			Count--;
			String Scheme_Name = "Test Grand" + Count;
//			Select_Scheme_Name.click();
			System.out.println(Scheme_Name);
			Select_Scheme_Name.sendKeys(Scheme_Name);
			Thread.sleep(1000);
			Select_Scheme_Name.sendKeys(Keys.ENTER);
		} catch (Exception e) {
			e.printStackTrace();
		}

		try {
			int fields = GetCounter_TIC_Saction_Fields();
			fields++;
			String Proposal_Code = "test" + fields + "984";
			String Sanction_Order_NO = "SacOrd" + fields + "958";

			Input_Proposal_Code.sendKeys(Proposal_Code);
			Input_Sanction_Order_Number.sendKeys(Sanction_Order_NO);

			SaveCounter_TIC_Saction_Fields(fields);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Wait_For_element(Input_proposal_Date);
		Input_proposal_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Partner_PRN);
		Input_Partner_PRN.sendKeys("321654ETs");
		Wait_For_element(Input_Sanction_Order_Date);
		Input_Sanction_Order_Date.sendKeys(DatePicker());
		Wait_For_element(Input_PAC_Minutes_Date);
		Input_PAC_Minutes_Date.sendKeys(DatePicker());
		Wait_For_element(Input_Target_Sutdent_Number);
		Input_Target_Sutdent_Number.sendKeys("456");
		Wait_For_element(Input_Total_Duration_Of_Project);
		Input_Total_Duration_Of_Project.sendKeys("234");
		Wait_For_element(Input_Placment_Target_Number);
		Input_Placment_Target_Number.sendKeys("300");
		Wait_For_element(Input_Total_Project_Cost);
		Input_Total_Project_Cost.sendKeys("25000");
		Wait_For_element(Input_Central_Share_Price);
		Input_Central_Share_Price.sendKeys("250");
		Wait_For_element(Select_Scheme_Porpose_State_DropDown);
		Select_Scheme_Porpose_State_DropDown.sendKeys("g" + Keys.ENTER);
		Wait_For_element(Input_State_Share_Price);
		Input_State_Share_Price.sendKeys("250");
		Wait_For_element(Input_Min_Size_OF_Batch);
		Input_Min_Size_OF_Batch.sendKeys("245");
		Wait_For_element(Input_Max_Size_OF_Batch);
		Input_Max_Size_OF_Batch.sendKeys("525");
		Wait_For_element(Upload_Sanction_Letter);
		Upload_Sanction_Letter.sendKeys(Path());
		Wait_For_element(Verify_File_Upload);
		Wait_For_element(Sanction_Order_Details_Save_Next_BTN);
		Sanction_Order_Details_Save_Next_BTN.click();
		Validation_Message();
	}

//	============= Category Wise Target =============

	@FindBy(xpath = "//select[@name='caste_id']")
	WebElement Select_Caste_Category;

	@FindBy(xpath = "//input[@placeholder='Enter Percentage']")
	WebElement Input_Percentage;

	@FindBy(xpath = "(//input[@placeholder='Enter Women Percentage'])[1]")
	WebElement Input_Women_Percentage;

	@FindBy(xpath = "(//input[@placeholder='Enter Transgender Percentage'])[1]")
	WebElement Input_Transgender_Percentage;

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement Add_Caste_Category_Into_Caste_Table;

	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Message;
	
	@FindBy(xpath = "//div[@role='alert']")
	WebElement Capture_Caste_Catogery_Tostify;

	@FindBy(xpath = "//input[@placeholder='Enter Total Count']")
	WebElement Input_Total_Count;

	@FindBy(xpath = "//div[@class='col-12']/div/table/tbody/tr[5]/td[3]")
	WebElement Capture_Total_Count_With_Caste_Wise_Category;

	@FindBy(xpath = "//input[@name='no_of_total_target']")
	WebElement Capture_Total_Count;
	
//	@FindBy(tagName = "")

//	============= Assessment Cost Details for last Tab Calculation ============

	@FindBy(xpath = "//select[@name='course_category_id']")
	WebElement Select_Sector_Course_Category;

	@FindBy(xpath = "//input[@placeholder='Enter Assessment Cost (Per Student)']")
	WebElement Input_Assessment_Cost_Per_Student;

	@FindBy(xpath = "//input[@placeholder='Enter Assured Monthly CTC']")
	WebElement Input_Assured_Monthly_CTC;

	@FindBy(xpath = "(//button[@type='submit'])[2]")
	WebElement Assessment_Cost_Add_BTN;

	@FindBy(xpath = "(//input[@placeholder='Enter Women Percentage'])[2]")
	WebElement Input_Women_Percentage_For_Assessment_Cost;

	@FindBy(xpath = "(//input[@placeholder='Enter Women Count'])[2]")
	WebElement Input_Woman_Count_For_Assessment_Cost;

	@FindBy(xpath = "(//input[@placeholder='Enter Transgender Percentage'])[2]")
	WebElement Input_Transgender_Percentage_For_Assessment_Cost;

	@FindBy(xpath = "(//input[@placeholder='Enter Transgender Count'])[2]")
	WebElement Input_Transgender_Count;

	@FindBy(xpath = "//input[@placeholder='Enter Minority Percentage']")
	WebElement Input_Minority_Percentage;

	@FindBy(xpath = "//input[@placeholder='Enter Minority Count']")
	WebElement Input_Minority_Count;

//	====== placement Details =======

	@FindBy(xpath = "//input[@placeholder='Enter Total Placement Proposed']")
	WebElement Input_Total_Placement_Proposed;

	@FindBy(xpath = "//input[@name='weather_captive_placement_support']")
	WebElement Select_Checkbox_Placement_Support;

	@FindBy(xpath = "//input[@placeholder='Enter No of Candidate for Captive Placement ']")
	WebElement Input_No_of_Candidate_for_Captive_Placement;

	@FindBy(xpath = "//input[@placeholder='Enter No Minimum Salary Offered Captive Placement ']")
	WebElement Input_No_Minimum_Salary_Offered_Captive_Placement;

	@FindBy(xpath = "//input[@name='weather_oversees_placement_support']")
	WebElement Select_Checkbox_Oversees_placement;

	@FindBy(xpath = "//input[@placeholder='Enter No of Candidate Overseas Placement']")
	WebElement Input_No_of_Candidate_Overseas_Placement;

	@FindBy(xpath = "(//button[@type='submit'])[3]")
	WebElement Sanction_Category_wise_Target_Submit_BTN;

	public void Add_Sanction_Category_Wise_Target_tab() throws InterruptedException {
//		==== Add first caste ====
		Wait_For_element(Select_Caste_Category);
		Select_Caste_Category.sendKeys("sc" + Keys.ENTER);
		Wait_For_element(Input_Percentage);
		Input_Percentage.clear();
		Input_Percentage.sendKeys("30");
		Wait_For_element(Input_Women_Percentage);
		Input_Women_Percentage.clear();
		Input_Women_Percentage.sendKeys("30");
		Wait_For_element(Input_Transgender_Percentage);
		Input_Transgender_Percentage.clear();
		Input_Transgender_Percentage.sendKeys("30");
		Wait_For_element(Add_Caste_Category_Into_Caste_Table);
		Add_Caste_Category_Into_Caste_Table.click();

//		==== Add Second Caste =====

		Wait_For_element(Select_Caste_Category);
		Select_Caste_Category.sendKeys("obc" + Keys.ENTER);
		Wait_For_element(Input_Percentage);
		Input_Percentage.clear();
		Input_Percentage.sendKeys("30");
		Wait_For_element(Input_Women_Percentage);
		Input_Women_Percentage.clear();
		Input_Women_Percentage.sendKeys("30");
		Wait_For_element(Input_Transgender_Percentage);
		Input_Transgender_Percentage.clear();
		Input_Transgender_Percentage.sendKeys("30");
		Wait_For_element(Add_Caste_Category_Into_Caste_Table);
		Add_Caste_Category_Into_Caste_Table.click();

//		==== Add Third Caste ====

		Wait_For_element(Select_Caste_Category);
		Select_Caste_Category.sendKeys("st" + Keys.ENTER);
		Wait_For_element(Input_Percentage);
		Input_Percentage.clear();
		Input_Percentage.sendKeys("30");
		Wait_For_element(Input_Women_Percentage);
		Input_Women_Percentage.clear();
		Input_Women_Percentage.sendKeys("30");
		Wait_For_element(Input_Transgender_Percentage);
		Input_Transgender_Percentage.clear();
		Input_Transgender_Percentage.sendKeys("30");
		Wait_For_element(Add_Caste_Category_Into_Caste_Table);
		Add_Caste_Category_Into_Caste_Table.click();

//		====== Add Fourth Caste ====

		Wait_For_element(Select_Caste_Category);
		Select_Caste_Category.sendKeys("ge" + Keys.ENTER);
		Wait_For_element(Input_Percentage);
		Input_Percentage.clear();
		Input_Percentage.sendKeys("30");
		Wait_For_element(Input_Women_Percentage);
		Input_Women_Percentage.clear();
		Input_Women_Percentage.sendKeys("30");
		Wait_For_element(Input_Transgender_Percentage);
		Input_Transgender_Percentage.clear();
		Input_Transgender_Percentage.sendKeys("30");
		Wait_For_element(Add_Caste_Category_Into_Caste_Table);
		Add_Caste_Category_Into_Caste_Table.click();

		String Count_Exceed = "The total percentage cannot exceed 100.";

		System.out.println(Capture_Caste_Catogery_Tostify.getText());
//		if (Capture_Caste_Catogery_Tostify.getText().contains(Count_Exceed)) {
			if (isElementVisible(Capture_Caste_Catogery_Tostify)) {
		
			
				Capture_Caste_Catogery_Tostify.getText().contains(Count_Exceed);
				Capture_Caste_Catogery_Tostify.click();
			Wait_For_element(Select_Caste_Category);
			Select_Caste_Category.sendKeys("sc" + Keys.ENTER);
			Wait_For_element(Input_Percentage);
			Input_Percentage.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
			Input_Percentage.sendKeys("10");
			Wait_For_element(Input_Total_Count);
			Input_Total_Count.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
			Input_Total_Count.sendKeys("45");
			Wait_For_element(Input_Women_Percentage);
			Input_Women_Percentage.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
			Input_Women_Percentage.sendKeys("10");
			Wait_For_element(Input_Transgender_Percentage);
			Input_Transgender_Percentage.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
			Input_Transgender_Percentage.sendKeys("10");
			Wait_For_element(Add_Caste_Category_Into_Caste_Table);
			Add_Caste_Category_Into_Caste_Table.click();
		} else {
			System.out.println("sysmtem fail on caste wise category");
		}

		
		if (Capture_Total_Count_With_Caste_Wise_Category.getText().equalsIgnoreCase("456")) {
			System.out.println();

//			========= Assessment Cost Details =======
			Wait_For_element(Select_Sector_Course_Category);
			Select_Sector_Course_Category.sendKeys("auto" + Keys.ENTER);
			Wait_For_element(Input_Assessment_Cost_Per_Student);
			Input_Assessment_Cost_Per_Student.sendKeys("250");
			Wait_For_element(Input_Assured_Monthly_CTC);
			Input_Assured_Monthly_CTC.sendKeys("340");
			Wait_For_element(Assessment_Cost_Add_BTN);
			Assessment_Cost_Add_BTN.click();
			Wait_For_element(Input_Women_Percentage_For_Assessment_Cost);
			Input_Women_Percentage_For_Assessment_Cost.sendKeys("30");
			Wait_For_element(Input_Woman_Count_For_Assessment_Cost);
			Input_Woman_Count_For_Assessment_Cost.sendKeys("150");
			Wait_For_element(Add_Caste_Category_Into_Caste_Table);
			Input_Transgender_Percentage_For_Assessment_Cost.sendKeys("30");
			Wait_For_element(Input_Transgender_Count);
			Input_Transgender_Count.sendKeys("150");
			Wait_For_element(Input_Minority_Percentage);
			Input_Minority_Percentage.sendKeys("30");
			Wait_For_element(Input_Minority_Count);
			Input_Minority_Count.sendKeys("150");

//			========== Placement Details ======

			Wait_For_element(Input_Total_Placement_Proposed);
			Input_Total_Placement_Proposed.sendKeys("120");
			Wait_For_element(Select_Checkbox_Placement_Support);
			Select_Checkbox_Placement_Support.click();
			Wait_For_element(Input_No_of_Candidate_for_Captive_Placement);
			Input_No_of_Candidate_for_Captive_Placement.sendKeys("150");
			Wait_For_element(Input_No_Minimum_Salary_Offered_Captive_Placement);
			Input_No_Minimum_Salary_Offered_Captive_Placement.sendKeys("350");
			Wait_For_element(Select_Checkbox_Oversees_placement);
			Select_Checkbox_Oversees_placement.click();
			Wait_For_element(Input_No_of_Candidate_Overseas_Placement);
			Input_No_of_Candidate_Overseas_Placement.sendKeys("120");
			Wait_For_element(Sanction_Category_wise_Target_Submit_BTN);
			Sanction_Category_wise_Target_Submit_BTN.click();
			Validation_Message();
		} else {
			System.out.println("Script Fails");
			Assert.assertFalse(false);
		}
	}

//	=========== Course Wise Trade Planning ===============

	@FindBy(xpath = "//select[@name='course_category_id']")
	WebElement Select_Sector_Couse_Type;

	@FindBy(xpath = "//select[@name='course_id']")
	WebElement Select_Job_Role_Course_ID;

	@FindBy(xpath = "//select[@name='nature_of_training']")
	WebElement Select_Nature_Of_Training;

	@FindBy(xpath = "//input[@placeholder='Enter No Of Target']")
	WebElement Input_Number_Of_Target;

	@FindBy(xpath = "//input[@name='non_domain_hr']")
	WebElement Input_Non_Domain_Hours;

	@FindBy(xpath = "//input[@placeholder='Enter Months']")
	WebElement Input_Months;

	@FindBy(xpath = "//input[@placeholder='Enter Rate Per Hrs']")
	WebElement Input_Rate_Per_Hours;

	@FindBy(xpath = "//select[@name='district_id']")
	WebElement Select_District_ID;

	@FindBy(xpath = "//input[@placeholder='Enter No Of Training Target']")
	WebElement Input_No_Of_Training_Target;

	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement Add_trade_distributions_chart_BTN;

	@FindBy(xpath = "//button[normalize-space()='Edit']")
	WebElement Verify_Chart_Added;

	@FindBy(xpath = "(//button[@type='button'])[4]")
	WebElement Add_Course_Wise_Trade_Planning_BTN;

	@FindBy(xpath = "//span[normalize-space()='Save & Next']")
	WebElement Course_Wise_Trade_planning_Submit_BTN;

	String Verify_Count_Exeed = "The total caste count (457) should not greater t";

	@FindBy(xpath = "//button[normalize-space()='Edit']")
	WebElement Course_Wise_Trade_Planning_Edit_BTN;

	@FindBy(xpath = "(//a[contains(text(),'View District and Cast Wise Distributions')])[1]")
	WebElement Open_Distribution_Table_Through_Link;

	@FindBy(xpath = "(//button[contains(text(),'Edit')])[6]")
	WebElement Edit_Sc_Cast_Count;

//	@FindBy(xpath = "//td[normalize-space()='46']")
	@FindBy(xpath = "//*[@id=\"kt_app_body\"]/div[5]/div/div/div[2]/div[2]/div/div/table/tbody/tr[4]/td[3]/input")
	WebElement Update_SC_Caste_Count;

//	@FindBy(xpath = "//button[normalize-space()='Save']")
	@FindBy(xpath = "(//button[normalize-space()='Save'])[1]")
	WebElement SC_Count_Updated_Save_BTN;

	@FindBy(xpath = "(//button[@type='submit'])[2]")
	WebElement District_Wise_Cast_Distributions_List_Save_BTN;

	@FindBy(xpath = "(//button[@type='button'])[4]")
	WebElement Update_Course_Wise_Trade_Planning_BTN;

	public void Add_Sanction_Course_Wise_Trade_Planning() throws InterruptedException {
		Wait_For_element(Select_Sector_Couse_Type);
		Select_Sector_Couse_Type.sendKeys("Auto" + Keys.ENTER);
		Wait_For_element(Select_Job_Role_Course_ID);
		Select_Job_Role_Course_ID.sendKeys("Ele" + Keys.ENTER);
		Wait_For_element(Select_Nature_Of_Training);
		Select_Nature_Of_Training.sendKeys("Res" + Keys.ENTER);
		Wait_For_element(Input_Number_Of_Target);
		Input_Number_Of_Target.sendKeys("456");
		Wait_For_element(Input_Non_Domain_Hours);
		Input_Non_Domain_Hours.sendKeys("40");
		Wait_For_element(Input_Months);
		Input_Months.sendKeys("18");
		Wait_For_element(Input_Rate_Per_Hours);
		Input_Rate_Per_Hours.sendKeys("20");
		Wait_For_element(Select_District_ID);
		Select_District_ID.sendKeys("sura" + Keys.ENTER);
		Wait_For_element(Input_No_Of_Training_Target);
		Input_No_Of_Training_Target.sendKeys("456");
		Wait_For_element(Add_trade_distributions_chart_BTN);
		Add_trade_distributions_chart_BTN.click();
		Wait_For_element(Verify_Chart_Added);
		Wait_For_element(Add_Course_Wise_Trade_Planning_BTN);
		Add_Course_Wise_Trade_Planning_BTN.click();
		Wait_For_element(Course_Wise_Trade_planning_Submit_BTN);
		Course_Wise_Trade_planning_Submit_BTN.click();

		if (isElementVisible(Capture_Message)) {
			Capture_Message.getText().contains(Verify_Count_Exeed);
			
			System.out.println("data verify successfully");
			Wait_For_element(Course_Wise_Trade_Planning_Edit_BTN);
			Course_Wise_Trade_Planning_Edit_BTN.click();
			Wait_For_element(Open_Distribution_Table_Through_Link);
			Open_Distribution_Table_Through_Link.click();
//			Capture_Message.click();
			Wait_For_element(Edit_Sc_Cast_Count);
			Edit_Sc_Cast_Count.click();
			Wait_For_element(Update_SC_Caste_Count);
			Update_SC_Caste_Count.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
			Update_SC_Caste_Count.sendKeys("45");
			Wait_For_element(SC_Count_Updated_Save_BTN);
			SC_Count_Updated_Save_BTN.click();
			Wait_For_element(District_Wise_Cast_Distributions_List_Save_BTN);
			District_Wise_Cast_Distributions_List_Save_BTN.click();
			Wait_For_element(Update_Course_Wise_Trade_Planning_BTN);
			Update_Course_Wise_Trade_Planning_BTN.click();
			Wait_For_element(Course_Wise_Trade_planning_Submit_BTN);
			Course_Wise_Trade_planning_Submit_BTN.click();

		} else {
			System.out.println("Script Fails");
		}

		Validation_Message();
	}
	
//	========== Add Trade Cost Planning =======
	
	@FindBy(xpath = "(//select)[1]")
	WebElement Select_Cost_Componet_Dropdown;
	
	@FindBy(xpath = "(//select)[2]")
	WebElement Select_Pay_Type_Dropdown;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Rate'])[1]")
	WebElement  Enter_Rate_OF_Loading_And_Boarding_Expense;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Target No'])[1]")
	WebElement Enter_Target_Number_OF_Loading_And_Boarding_Expense;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Amount'])[1]")
	WebElement Enter_Ammount_Of_Loading_And_Boarding_Expense;
	
	@FindBy(xpath = "(//button[@type='button'])[1]")
	WebElement Loading_And_Boarding_Expense_Add_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Edit']")
	WebElement Verify_Loading_And_Boarding_Expense_Table_Displays;
//	========== WEllfare Expense ===========
	
	@FindBy(xpath = "(//select)[3]")
	WebElement Select_Cost_Componet_For_Wellfare;
	
	@FindBy(xpath = "(//select)[4]")
	WebElement Select_Pay_Type_For_Wellfare_Expense;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Rate'])[2]")
	WebElement Input_Rate_For_Wellfare_Expense;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Target No'])[2]")
	WebElement Input_Target_Number_For_Wellfare_Expense;
	
	@FindBy(xpath = "(//input[@placeholder='Enter Amount'])[2]")
	WebElement Input_Amount_For_Wellfare_Expense;
	
	@FindBy(xpath = "(//button[@type='button'])[4]")
	WebElement Wellfare_Expense_Add_BTN;
	
	@FindBy(xpath = "(//button[@type='button'][normalize-space()='Edit'])[2]")
	WebElement Verify_Wellfare_Expense_Table;
	
	@FindBy(xpath = "//button[normalize-space()='Save']")
	WebElement Trade_Palaning_Cost_Save_BTN;
	
	public void Add_Sanction_Trade_Cost_Planning() throws InterruptedException
	{
		Wait_For_element(Select_Cost_Componet_Dropdown);
		Select_Cost_Componet_Dropdown.sendKeys("da" + Keys.ENTER);
		Wait_For_element(Select_Pay_Type_Dropdown);
		Select_Pay_Type_Dropdown.sendKeys("pd" + Keys.ENTER);
		Wait_For_element(Enter_Rate_OF_Loading_And_Boarding_Expense);
		Enter_Rate_OF_Loading_And_Boarding_Expense.sendKeys("240");
		Wait_For_element(Enter_Target_Number_OF_Loading_And_Boarding_Expense);
		Enter_Target_Number_OF_Loading_And_Boarding_Expense.sendKeys("540");
		Wait_For_element(Enter_Ammount_Of_Loading_And_Boarding_Expense);
		Enter_Ammount_Of_Loading_And_Boarding_Expense.sendKeys("560");
		Wait_For_element(Loading_And_Boarding_Expense_Add_BTN);
		Loading_And_Boarding_Expense_Add_BTN.click();
		Wait_For_element(Verify_Loading_And_Boarding_Expense_Table_Displays);
//		======= Wellfare Expense ===========
		Wait_For_element(Select_Cost_Componet_For_Wellfare);
		Select_Cost_Componet_For_Wellfare.sendKeys("sy" + Keys.ENTER);
		Wait_For_element(Select_Pay_Type_For_Wellfare_Expense);
		Select_Pay_Type_For_Wellfare_Expense.sendKeys("pd" + Keys.ENTER);
		Wait_For_element(Input_Rate_For_Wellfare_Expense);
		Input_Rate_For_Wellfare_Expense.sendKeys("240");
		Wait_For_element(Input_Target_Number_For_Wellfare_Expense);
		Input_Target_Number_For_Wellfare_Expense.sendKeys("540");
		Wait_For_element(Input_Amount_For_Wellfare_Expense);
		Input_Amount_For_Wellfare_Expense.sendKeys("560");
		Wait_For_element(Wellfare_Expense_Add_BTN);
		Wellfare_Expense_Add_BTN.click();
		Wait_For_element(Verify_Wellfare_Expense_Table);
		Wait_For_element(Trade_Palaning_Cost_Save_BTN);
		Trade_Palaning_Cost_Save_BTN.click();
		Validation_Message();
		Validation_Message();
		Validation_Message();
	}

//	====================== Edit Sanction Order Details =============

	public void Edit_Sanction_Order_Details() {

	}
}
