package Super_Admin;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Super_Admin_Cities extends abstractClass{
	
	private WebDriver driver;

	public Super_Admin_Cities(WebDriver driver)
	{
		
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	============================ Add Cities ===========================
	
	@FindBy(xpath = "//span[normalize-space()='Sub Districts']")
	WebElement Cities_link;

	@FindBy(xpath = "//button[normalize-space()='Add Sub District']")
	WebElement Add_Cities_BTN;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	WebElement Enter_Citie_name;
	
	@FindBy(xpath = "//input[@role='combobox']")
	WebElement District_DropDown;
	
	@FindBy(xpath = "//select[@name='city_category_id']")
	WebElement City_Categories_DropDown;
	
	@FindBy(xpath = "//*[@id=\"kt_modal_add_city_form\"]/div[3]/select/option[2]")
	WebElement Select_Surat_Option;
	
	@FindBy(xpath = "//button[@data-kt-city-modal-action='submit']")
	WebElement City_Submit_BTN;
	
	
	
	
	public void Add_Cities() throws InterruptedException
	{
		Wait_For_element(Cities_link);
		Cities_link.click();
		Wait_For_element(Add_Cities_BTN);
		Add_Cities_BTN.click();
		Wait_For_element(Enter_Citie_name);
		Enter_Citie_name.sendKeys("1Demo Test City");
		Wait_For_element(District_DropDown);
		District_DropDown.sendKeys("g");
		District_DropDown.sendKeys(Keys.ENTER);
		Wait_For_element(City_Categories_DropDown);
		City_Categories_DropDown.click();
		Wait_For_element(Select_Surat_Option);
		Select_Surat_Option.click();
		City_Submit_BTN.click();
		Validation_Message();
	}
	
//	========================== Edit Cities ====================
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Edit']")
	WebElement Select_Edit_Option;
	
	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Validation_Message;
	
	public void Edit_Cities() throws InterruptedException
	{
		Searh_Fun("1Demo Test City");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Edit_Option);
		Select_Edit_Option.click();
		Wait_For_element(Enter_Citie_name);
		Enter_Citie_name.sendKeys(Keys.CONTROL + "a" + Keys.BACK_SPACE);
		Enter_Citie_name.sendKeys("1Test City");
		Wait_For_element(District_DropDown);
		District_DropDown.sendKeys("g" + Keys.ENTER);
		Wait_For_element(City_Submit_BTN);
		City_Submit_BTN.click();
		Validation_Message();
	}
	
//	========================= Delete Cities =====================
	
	@FindBy(xpath = "//a[normalize-space()='Delete']")
	WebElement Select_Delete_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	WebElement yes_Delete_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Verify_Delete_Ok_BTN;
	
	
	public void Delete_Cities() throws InterruptedException
	{
		Searh_Fun(Keys.CONTROL + "a" + Keys.BACK_SPACE);
		Searh_Fun("1Test City");
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Delete_Option);
		Select_Delete_Option.click();
		Wait_For_element(yes_Delete_BTN);
		yes_Delete_BTN.click();
		Wait_For_element(Verify_Delete_Ok_BTN);
		Verify_Delete_Ok_BTN.click();
		
	}
	
	
//	========================
}
