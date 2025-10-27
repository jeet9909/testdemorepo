package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Virtual_Assessment_Scheduled_And_Approve extends abstractClass {

	public WebDriver driver;
	
	public OEM_Virtual_Assessment_Scheduled_And_Approve(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	========================== Virtual Assessment Schedule ==============
	
	@FindBy(xpath = "//span[contains(text(),'Center Inspection')]")
	WebElement Center_Inspection_link;
	
	@FindBy(xpath = "//span[normalize-space()='Schedule Virtual Inspections']")
	WebElement Virtual_inspection_Schedule_link;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Schedule It!']")
	WebElement Schedule_Warning_Popup_Yes_BTN;
	
	@FindBy(xpath = "//select[@name='assessment_emp_id']")
	WebElement Select_Assign_Assessor;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Date']")
	WebElement Enter_Valid_Till_Date_For_Inspection;
	
	@FindBy(xpath = "//input[@placeholder='Enter Valid Till Time']")
	WebElement Enter_Valid_Till_Time_For_Inspection;
	
	@FindBy(xpath = "//input[@placeholder='Enter Remark']")
	WebElement Enter_Remark_For_Virtual_inspection;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Virtual_Inspection_Schedule_Submit_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Scheduled_Warning_Ok_BTN;
	
	public void Daynamic_Virtual_Assessment_Schedule()
	{
		Wait_For_element(Center_Inspection_link);
		Center_Inspection_link.click();
		PauseScript(1);
		Center_Inspection_link.click();
		Wait_For_element(Virtual_inspection_Schedule_link);
		Virtual_inspection_Schedule_link.click();
		
		String Center_Code = Get_TIC_Center_Code();
		Searh_Fun(Center_Code);
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Schedule_Option);
		Select_Schedule_Option.click();
		Wait_For_element(Schedule_Warning_Popup_Yes_BTN);
		Schedule_Warning_Popup_Yes_BTN.click();
		Wait_For_element(Select_Assign_Assessor);
		Select_Assign_Assessor.sendKeys("t" + Keys.ENTER);
		Wait_For_element(Enter_Valid_Till_Date_For_Inspection);
		Enter_Valid_Till_Date_For_Inspection.sendKeys(DatePicker());
		Wait_For_element(Enter_Valid_Till_Time_For_Inspection);
		Enter_Valid_Till_Time_For_Inspection.sendKeys("10101");
		Wait_For_element(Enter_Remark_For_Virtual_inspection);
		Enter_Remark_For_Virtual_inspection.sendKeys("Test Url Virtual Inspection In Automation");
		Wait_For_element(Virtual_Inspection_Schedule_Submit_BTN);
		Virtual_Inspection_Schedule_Submit_BTN.click();
		Wait_For_element(Scheduled_Warning_Ok_BTN);
		Scheduled_Warning_Ok_BTN.click();			
	}
	
//	============================== Virtual Assessment Approved ===================
	
	@FindBy(xpath = "//span[normalize-space()='Virtual Inspections']")
	WebElement Virtual_Inspection_Link;
	
	@FindBy(xpath = "//textarea[@name='service_center_open_area_remark']")
	WebElement Open_Area_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='service_center_open_area']")
	WebElement Open_Area_Approved;
	
	@FindBy(xpath = "//textarea[@name='service_center_close_area_remark']")
	WebElement Closed_Area_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='service_center_close_area']")
	WebElement Closed_Area_Approved;
	
	@FindBy(xpath = "//textarea[@name='service_center_total_area_remark']")
	WebElement Total_Area_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='service_center_total_area']")
	WebElement Total_Area_Approved;
	
	@FindBy(xpath = "//textarea[@name='area_classification_remark']")
	WebElement Area_Center_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='area_classification']")
	WebElement Area_Center_Approved;
	
	@FindBy(xpath = "//textarea[@name='internet_availability_remark']")
	WebElement Power_Backup_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='internet_availability']")
	WebElement Powaer_Backup_Approved;
	
	@FindBy(xpath = "//textarea[@name='power_bank_remark']")
	WebElement Availability_of_Internet_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='power_bank']")
	WebElement Availability_of_Internet_Approved;
	
	@FindBy(xpath = "//textarea[@name='tot_available_remark']")
	WebElement Tot_Available_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='tot_available']")
	WebElement Tot_Available_Approved;
	
//	================ Facilities for Ensuring Medical & Safety:====================
	@FindBy(xpath = "//textarea[@name='SAFE_DRINKING_WATER_remark']")
	WebElement Safe_Drinking_Water_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='SAFE_DRINKING_WATER']")
	WebElement Safe_Drinking_Water_Approved;
	
	@FindBy(xpath = "//textarea[@name='AREA_EQUIPPED_remark']")
	WebElement Area_Equipped_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='AREA_EQUIPPED']")
	WebElement Area_Equipped_Approved;
	
	@FindBy(xpath = "//textarea[@name='FIRE_FIGHTING_remark']")
	WebElement Fire_Fighting_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='FIRE_FIGHTING']")
	WebElement Fire_Fighting_Approved;
	
	@FindBy(xpath = "//textarea[@name='AREA_DISPLAY_remark']")
	WebElement Area_Display_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='AREA_DISPLAY']")
	WebElement Area_Display_Approved;
	
	@FindBy(xpath = "//textarea[@name='FIRST_AID_KIT_remark']")
	WebElement First_Aid_Kit_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='FIRST_AID_KIT']")
	WebElement First_Aid_Kit_Approved;
	
//	==================== Residential Facilities ===================
	@FindBy(xpath = "//textarea[@name='MAN_remark']")
	WebElement Residential_Man_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='MAN']")
	WebElement Residential_Man_Approved;
	
	@FindBy(xpath = "//textarea[@name='WOMEN_remark']")
	WebElement Residential_WoMan_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='WOMEN']")
	WebElement Residential_WoMan_Approved;
	
//	======================= Job Role & Infrastructure:===============
	@FindBy(xpath = "//textarea[@name='Classrooms0_remark']")
	WebElement Training_Center_Classrooms_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='Classrooms0']")
	WebElement Training_Center_Classrooms_Approved;
	
	@FindBy(xpath = "//textarea[@name='Labs0_remark']")
	WebElement Training_Center_Labs_Assessment;
	@FindBy(xpath = "//label[normalize-space()='Yes']//input[@name='Labs0']")
	WebElement Training_Center_Labs_Approved;

//	====================  Training Center Media	===============
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737462650626424_202501211800.jpg_remark']")
	WebElement Training_Center_Media_Photo1_Assesment;
	@FindBy(xpath = "(//input)[52]")
	WebElement Training_Center_Media_Photo1_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737462659834276_202501211800.jpg_remark']")
	WebElement Training_Center_Media_Photo2_Assesment;
	@FindBy(xpath = "(//input)[54]")
	WebElement Training_Center_Media_Photo2_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_labs/processed_video_1737462667447_202501211801.mp4_remark']")
	WebElement Training_Center_Media_Video_Assesment;
	@FindBy(xpath = "(//input)[56]")
	WebElement Training_Center_Media_Video_Approved;
	
//	======================= Classroom Details===========
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/captured_1737634356161815_202501231742.jpg_remark']")
	WebElement Classroom_Details_Photo1_Assesment;
	@FindBy(xpath = "(//input)[58]")
	WebElement Classroom_Details_Photo1_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/captured_1737634363000772_202501231742.jpg_remark']")
	WebElement Classroom_Details_Photo2_Assesment;
	@FindBy(xpath = "(//input)[60]")
	WebElement Classroom_Details_Photo2_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_classrooms/processed_video_1737634369050_202501231742.mp4_remark']")
	WebElement Classroom_Details_Video_Assesment;
	@FindBy(xpath = "(//input)[62]")
	WebElement Classroom_Details_Video_Approved;
	
//	==================== lab Details =======
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737634388566609_202501231743.jpg_remark']")
	WebElement Lab_Details_Photos1_Assesment;
	@FindBy(xpath = "(//input)[64]")
	WebElement Lab_Details_Photos1_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_labs/captured_1737634394116539_202501231743.jpg_remark']")
	WebElement Lab_Details_Photos2_Assesment;
	@FindBy(xpath = "(//input)[66]")
	WebElement Lab_Details_Photos2_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_labs/processed_video_1737634400273_202501231743.mp4_remark']")
	WebElement Lab_Details_Video_Assesment;
	@FindBy(xpath = "(//input)[68]")
	WebElement Lab_Details_Video_Approved;
	
//	=============== Male Washroom	 ===========	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634423689640_202501231743.jpg_remark']")
	WebElement Male_WashRoom_Photo1_Assesment;
	@FindBy(xpath = "(//input)[70]")
	WebElement Male_WashRoom_Photo1_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634423689640_202501231743.jpg_remark']")
	WebElement Male_WashRoom_Photo2_Assesment;
	@FindBy(xpath = "(//input)[72]")
	WebElement Male_WashRoom_Photo2_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_area/processed_video_1737634438467_202501231744.mp4_remark']")
	WebElement Male_WashRoom_Video_Assesment;
	@FindBy(xpath = "(//input)[74]")
	WebElement Male_WashRoom_Video_Approved;
	
//	============ Female Washroom ================
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634481641065_202501231744.jpg_remark']")
	WebElement FeMale_WashRoom_Photo1_Assesment;
	@FindBy(xpath = "(//input)[76]")
	WebElement FeMale_WashRoom_Photo1_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_area/captured_1737634476042144_202501231744.jpg_remark']")
	WebElement FeMale_WashRoom_Photo2_Assesment;
//	@FindBy(xpath = "(//input)[78]")
	@FindBy(xpath = "//*[@id=\"kt_ecommerce_sales_table\"]/tbody/tr[5]/td[3]/div/div/div[2]/textarea")
	WebElement FeMale_WashRoom_Photo2_Approved;
	
	@FindBy(xpath = "//textarea[@name='https://lmddata.s3.us-east-2.amazonaws.com/center_area/processed_video_1737634460944_202501231744.mp4_remark']")
	WebElement FeMale_WashRoom_Video_Assesment;
	@FindBy(xpath = "(//input)[80]")
	WebElement FeMale_WashRoom_Video_Approved;
	
	@FindBy(xpath = "//button[normalize-space()='Approve']")
	WebElement Virtual_Assessment_Approved_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Approve It!']")
	WebElement Virtual_Assessment_Yes_Approve_It_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Assessment Report']")
	WebElement Upload_Assessment_Report;
	
	@FindBy(xpath = "//a[normalize-space()='View']")
	WebElement Verify_Assessment_Report_Uploaded;
	
	@FindBy(xpath = "//button[normalize-space()='Submit']")
	WebElement Virtual_Assessment_Approved_Submit_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Virtual_Assessment_Approved_Seccess_Ok_BTN;
	
	public void Daynamic_Virtual_Inspection_Approval() {
		
		Wait_For_element(Center_Inspection_link);
		Center_Inspection_link.click();
		PauseScript(1);
//		Center_Inspection_link.click();
		Wait_For_element(Virtual_Inspection_Link);
		Virtual_Inspection_Link.click();
		String Center_Code = Get_TIC_Center_Code();
		PauseScript(1);
		Searh_Fun(Center_Code);
//		Wait_For_element(Action_DropDown);
//		Action_DropDown.click();
		Wait_For_element(Select_Start_Option);
		Select_Start_Option.click();
		
		Wait_For_element(Open_Area_Assessment);
		Open_Area_Assessment.sendKeys("Test Data Automation");
//		Open_Area_Assessment.sendKeys(Keys.LEFT_CONTROL + "a" + "c");
		Wait_For_element(Open_Area_Approved);
		Open_Area_Approved.click();
		
		Wait_For_element(Closed_Area_Assessment);
		Closed_Area_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Closed_Area_Approved);
		Closed_Area_Approved.click();
		
		Wait_For_element(Total_Area_Assessment);
		Total_Area_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Total_Area_Approved);
		Total_Area_Approved.click();
		
		Wait_For_element(Area_Center_Assessment);
		Area_Center_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Area_Center_Approved);
		Area_Center_Approved.click();
		
		Wait_For_element(Power_Backup_Assessment);
		Power_Backup_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Powaer_Backup_Approved);
		Powaer_Backup_Approved.click();
		
		Wait_For_element(Availability_of_Internet_Assessment);
		Availability_of_Internet_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Availability_of_Internet_Approved);
		Availability_of_Internet_Approved.click();
		
		Wait_For_element(Tot_Available_Assessment);
		Tot_Available_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Tot_Available_Approved);
		Tot_Available_Approved.click();
		
//		================= Facilities for Ensuring Medical & Safety: ============
		Wait_For_element(Safe_Drinking_Water_Assessment);
		Safe_Drinking_Water_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Safe_Drinking_Water_Approved);
		Safe_Drinking_Water_Approved.click();
		
		Wait_For_element(Area_Equipped_Assessment);
		Area_Equipped_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Area_Equipped_Approved);
		Area_Equipped_Approved.click();
		
		Wait_For_element(Fire_Fighting_Assessment);
		Fire_Fighting_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Fire_Fighting_Approved);
		Fire_Fighting_Approved.click();
		
		Wait_For_element(Area_Display_Assessment);
		Area_Display_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Area_Display_Approved);
		Area_Display_Approved.click();
		
		Wait_For_element(First_Aid_Kit_Assessment);
		First_Aid_Kit_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(First_Aid_Kit_Approved);
		First_Aid_Kit_Approved.click();
//		add facility of man and women ===================================================================
		
		/*
		 * Wait_For_element(Residential_Man_Assessment);
		 * Residential_Man_Assessment.sendKeys("Test Data Automation");
		 * Wait_For_element(Residential_Man_Approved); Residential_Man_Approved.click();
		 * 
		 * Wait_For_element(Residential_WoMan_Assessment);
		 * Residential_WoMan_Assessment.sendKeys("Test Data Automation");
		 * Wait_For_element(Residential_WoMan_Approved);
		 * Residential_WoMan_Approved.click();
		 */
		
//		======================= Job Role & Infrastructure:===============
		Wait_For_element(Training_Center_Classrooms_Assessment);
		Training_Center_Classrooms_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Training_Center_Classrooms_Approved);
		Training_Center_Classrooms_Approved.click();
		
		Wait_For_element(Training_Center_Labs_Assessment);
		Training_Center_Labs_Assessment.sendKeys("Test Data Automation");
		Wait_For_element(Training_Center_Labs_Approved);
		Training_Center_Labs_Approved.click();
		
//		============== Training Center Media ======================
		Wait_For_element(Training_Center_Media_Photo1_Assesment);
		Training_Center_Media_Photo1_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Training_Center_Media_Photo1_Approved);
		Training_Center_Media_Photo1_Approved.click();
		
		Wait_For_element(Training_Center_Media_Photo2_Assesment);
		Training_Center_Media_Photo2_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Training_Center_Media_Photo2_Approved);
		Training_Center_Media_Photo2_Approved.click();
		
		Wait_For_element(Training_Center_Media_Video_Assesment);
		Training_Center_Media_Video_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Training_Center_Media_Video_Approved);
		Training_Center_Media_Video_Approved.click();
		
//		======================= Classroom Details===========
		Wait_For_element(Classroom_Details_Photo1_Assesment);
		Classroom_Details_Photo1_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Classroom_Details_Photo1_Approved);
		Classroom_Details_Photo1_Approved.click();
		
		Wait_For_element(Classroom_Details_Photo2_Assesment);
		Classroom_Details_Photo2_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Classroom_Details_Photo2_Approved);
		Classroom_Details_Photo2_Approved.click();
		
		Wait_For_element(Classroom_Details_Video_Assesment);
		Classroom_Details_Video_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Classroom_Details_Video_Approved);
		Classroom_Details_Video_Approved.click();
		
//		============= Lab Details =========
		Wait_For_element(Lab_Details_Photos1_Assesment);
		Lab_Details_Photos1_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Lab_Details_Photos1_Approved);
		Lab_Details_Photos1_Approved.click();
		
		Wait_For_element(Lab_Details_Photos2_Assesment);
		Lab_Details_Photos2_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Lab_Details_Photos2_Approved);
		Lab_Details_Photos2_Approved.click();
		
		Wait_For_element(Lab_Details_Video_Assesment);
		Lab_Details_Video_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Lab_Details_Video_Approved);
		Lab_Details_Video_Approved.click();
		
//		================== male Washroom ==============
		Wait_For_element(Male_WashRoom_Photo1_Assesment);
		Male_WashRoom_Photo1_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Male_WashRoom_Photo1_Approved);
		Male_WashRoom_Photo1_Approved.click();
		
		Wait_For_element(Male_WashRoom_Photo2_Assesment);
		Male_WashRoom_Photo2_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Male_WashRoom_Photo2_Approved);
		Male_WashRoom_Photo2_Approved.click();
		
		Wait_For_element(Male_WashRoom_Video_Assesment);
		Male_WashRoom_Video_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(Male_WashRoom_Video_Approved);
		Male_WashRoom_Video_Approved.click();
		
//		========= Female Washroom =======
		Wait_For_element(FeMale_WashRoom_Photo1_Assesment);
		FeMale_WashRoom_Photo1_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(FeMale_WashRoom_Photo1_Approved);
		FeMale_WashRoom_Photo1_Approved.click();
		
		Wait_For_element(FeMale_WashRoom_Photo2_Assesment);
		FeMale_WashRoom_Photo2_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(FeMale_WashRoom_Photo2_Approved);
		FeMale_WashRoom_Photo2_Approved.click();
		
		Wait_For_element(FeMale_WashRoom_Video_Assesment);
		FeMale_WashRoom_Video_Assesment.sendKeys("Test Data Automation");
		Wait_For_element(FeMale_WashRoom_Video_Approved);
		FeMale_WashRoom_Video_Approved.click();
		
		Wait_For_element(Virtual_Assessment_Approved_BTN);
		Virtual_Assessment_Approved_BTN.click();
		
		Wait_For_element(Virtual_Assessment_Yes_Approve_It_BTN);
		Virtual_Assessment_Yes_Approve_It_BTN.click();
		
		Wait_For_element(Upload_Assessment_Report);
		Upload_Assessment_Report.sendKeys(Path());
		
		Wait_For_element(Verify_Assessment_Report_Uploaded);
		Virtual_Assessment_Approved_Submit_BTN.click();
		
		Wait_For_element(Virtual_Assessment_Approved_Seccess_Ok_BTN);
		Virtual_Assessment_Approved_Seccess_Ok_BTN.click();
		
	}
	
}
