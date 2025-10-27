package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Zones extends abstractClass{

	
	private WebDriver driver;

	public Super_Admin_Zones(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
	@FindBy(xpath = "//span[normalize-space()='Zones']")
	WebElement Zones_Link;
	
	@FindBy(xpath = "//button[normalize-space()='Add Zone']")
	WebElement Add_Zones;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_zone_scroll\"]/div[1]/input")
	WebElement Enter_ZoneName;
	
	@FindBy(xpath = "//textarea[@placeholder='Enter description']")
	WebElement Enter_Description;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_zone_form\"]/div[2]/button[2]")
	WebElement 	Add_Zone_Submit_BTN;
	
	public void Add_Zones() throws InterruptedException
	{
		Wait_For_element(Zones_Link);
		Zones_Link.click();
		Wait_For_element(Add_Zones);
		Add_Zones.click();
		Wait_For_element(Enter_ZoneName);
		Enter_ZoneName.sendKeys("1Test Zone");
		Wait_For_element(Enter_Description);
		Enter_Description.sendKeys("Demo Description");
		Wait_For_element(Add_Zone_Submit_BTN);
		Add_Zone_Submit_BTN.click();
		Validation_Message();
	}
	
	
//	============================ Edit Zones ============================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Zones_Edit_Button;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	public void Edit_Zones() throws InterruptedException
	{
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Zones_Edit_Button);
		Zones_Edit_Button.click();
		Wait_For_element(Enter_ZoneName);
		Enter_ZoneName.sendKeys(Keys.LEFT_CONTROL + "a" + Keys.BACK_SPACE);
		Enter_ZoneName.sendKeys("1Demo Test Zones");
		Wait_For_element(Add_Zone_Submit_BTN);
		Add_Zone_Submit_BTN.click();
		Validation_Message();
	}
	
//	================================ Delete Zones ==================================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement Yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Confirm_Ok_BTN;
	
	@FindBy(xpath = "//div[@id='swal2-html-container']")
	WebElement Capture_Message;
	
	public void Delete_Zones() throws InterruptedException
	{
		Searh_Fun("1Demo Test Zones");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(Yes_Delete_BTN);
		Yes_Delete_BTN.click();
		Wait_For_element(Confirm_Ok_BTN);
		System.out.println(Capture_Message.getText());
		Confirm_Ok_BTN.click();
	}
}
