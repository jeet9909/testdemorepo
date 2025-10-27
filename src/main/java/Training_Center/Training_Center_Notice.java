package Training_Center;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Training_Center_Notice extends abstractClass{
	
	public WebDriver driver;
	
	public Training_Center_Notice(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	===================== Create Notice For Faculty ================
	
	@FindBy(xpath = "//span[normalize-space()='Notices']")
	WebElement Notices_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Notice']")
	WebElement Add_Notice_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Enter Title']")
	WebElement Input_Title_Of_Notice;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement Select_All_Batchs;
	
	@FindBy(xpath = "//input[@name='send_to_faculty']")
	WebElement Select_Faculty_CheckBox;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter description']")
	WebElement Input_Notice_Description;
	
	@FindBy(xpath = "//input[@name='media_url']")
	WebElement Upload_Image_Of_Notice;
	
	@FindBy(xpath = "//input[@name='publish_status']")
	WebElement Check_Publish_This_Notice_CheckBox;
	
	@FindBy(xpath = "//span[normalize-space()='Submit']")
	WebElement Notice_Publish_And_Submit_BTN;
	
	public void Create_Notice_For_Faculty() {
		Wait_For_element(Notices_Link);
		Notices_Link.click();
		Wait_For_element(Add_Notice_BTN);
		Add_Notice_BTN.click();
		int n = 10;
		String Notice_Title = "Random " +RequiredString(n)+ " Notice";
		Wait_For_element(Input_Title_Of_Notice);
		Input_Title_Of_Notice.sendKeys(Notice_Title);
		Save_Faculty_Notice_Title(Notice_Title);
		Wait_For_element(Select_All_Batchs);
		Select_All_Batchs.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Select_Faculty_CheckBox);
		Select_Faculty_CheckBox.click();
		Wait_For_element(Input_Notice_Description);
		Input_Notice_Description.sendKeys("Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum");
//		Wait_For_element(Upload_Image_Of_Notice);
		PauseScript(1);
//		Upload_Image_Of_Notice.sendKeys(Path());
		Wait_For_element(Check_Publish_This_Notice_CheckBox);
		Check_Publish_This_Notice_CheckBox.click();
		Wait_For_element(Notice_Publish_And_Submit_BTN);
		Notice_Publish_And_Submit_BTN.click();
		Validation_Message();
		
	}
	
//	=============== Create Notice For Student ============
	
	@FindBy(xpath = "//input[@name='send_to_student']")
	WebElement Select_Student_CheckBox;
	
	public void Create_Notice_For_Student() {
		Wait_For_element(Notices_Link);
		Notices_Link.click();
		Wait_For_element(Add_Notice_BTN);
		Add_Notice_BTN.click();
		int n = 10;
		String Notice_Title = "Random " +RequiredString(n)+ " Notice";
		Wait_For_element(Input_Title_Of_Notice);
		Input_Title_Of_Notice.sendKeys(Notice_Title);
		Save_Faculty_Notice_Title(Notice_Title);
		Wait_For_element(Select_All_Batchs);
		Select_All_Batchs.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Select_Student_CheckBox);
		Select_Student_CheckBox.click();
		Wait_For_element(Input_Notice_Description);
		Input_Notice_Description.sendKeys("Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum");
//		Wait_For_element(Upload_Image_Of_Notice);
		PauseScript(1);
//		Upload_Image_Of_Notice.sendKeys(Path());
		Wait_For_element(Check_Publish_This_Notice_CheckBox);
		Check_Publish_This_Notice_CheckBox.click();
		Wait_For_element(Notice_Publish_And_Submit_BTN);
		Notice_Publish_And_Submit_BTN.click();
		Validation_Message();
		
	}
	
//	================ Create Notice for Both Student and Faculty ===============
	
	public void Create_Notice_For_Student_And_Faculty() {
		Wait_For_element(Notices_Link);
		Notices_Link.click();
		Wait_For_element(Add_Notice_BTN);
		Add_Notice_BTN.click();
		int n = 10;
		String Notice_Title = "Random " +RequiredString(n)+ " Notice";
		Wait_For_element(Input_Title_Of_Notice);
		Input_Title_Of_Notice.sendKeys(Notice_Title);
		Save_Faculty_Notice_Title(Notice_Title);
		Wait_For_element(Select_All_Batchs);
		Select_All_Batchs.sendKeys("a" + Keys.ENTER);
		Wait_For_element(Select_Student_CheckBox);
		Select_Student_CheckBox.click();
		Wait_For_element(Select_Faculty_CheckBox);
		Select_Faculty_CheckBox.click();
		Wait_For_element(Input_Notice_Description);
		Input_Notice_Description.sendKeys("Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum");
//		Wait_For_element(Upload_Image_Of_Notice);
		PauseScript(1);
//		Upload_Image_Of_Notice.sendKeys(Path());
		Wait_For_element(Check_Publish_This_Notice_CheckBox);
		Check_Publish_This_Notice_CheckBox.click();
		Wait_For_element(Notice_Publish_And_Submit_BTN);
		Notice_Publish_And_Submit_BTN.click();
		Validation_Message();
		
	}

}
