package TIC_Center_Body;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class Central_Body_Student_Transfer extends abstractClass {

	public WebDriver driver;

	public Central_Body_Student_Transfer(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

//	================ requeast of student transfer from Central body =========

	@FindBy(xpath = "//span[normalize-space()='Student Transfer']")
	WebElement Student_Transfer_link;

	@FindBy(xpath = "//button[normalize-space()='Add Student Transfer']")
	WebElement Add_Student_Transfer_BTN;

	@FindBy(xpath = "//*[@id=\"kt_app_content_container\"]/div/div[2]/form/div[1]/div[1]/div/div[1]/div/div/div[1]/div[2]")
	WebElement Select_From_TIC_Code;

	@FindBy(xpath = "(//input[@role='combobox'])[1]")
	WebElement Enter_From_TIC_Code;

	@FindBy(xpath = "(//input[@role='combobox'])[2]")
	WebElement Select_Course_Name;

	@FindBy(xpath = "(//input[@role='combobox'])[3]")
	WebElement Select_Scheme_Name;

	@FindBy(xpath = "(//input[@type='checkbox'])[2]")
	WebElement Select_Student_1;

	@FindBy(xpath = "(//input[@type='checkbox'])[3]")
	WebElement Select_Student_2;

	@FindBy(xpath = "(//input[@type='checkbox'])[4]")
	WebElement Select_Student_3;

	@FindBy(xpath = "(//input[@type='checkbox'])[5]")
	WebElement Select_Student_4;

	@FindBy(xpath = "(//input[@type='checkbox'])[6]")
	WebElement Select_Student_5;

	@FindBy(xpath = "(//input[@type='checkbox'])[7]")
	WebElement Select_Student_6;

	@FindBy(xpath = "(//input[@type='checkbox'])[8]")
	WebElement Select_Student_7;

	@FindBy(xpath = "(//input[@type='checkbox'])[9]")
	WebElement Select_Student_8;

	@FindBy(xpath = "(//input[@type='checkbox'])[10]")
	WebElement Select_Student_9;

	@FindBy(xpath = "(//input[@type='checkbox'])[11]")
	WebElement Select_Student_10;

	@FindBy(xpath = "(//input[@role='combobox'])[4]")
	WebElement Select_To_TIC_Code;

	@FindBy(xpath = "(//button[@type='submit'])[1]")
	WebElement Student_Transfer_Submit_BTN;

	public void Requesting_Student_Transfer() {
		Wait_For_element(Student_Transfer_link);
		Student_Transfer_link.click();
		Wait_For_element(Add_Student_Transfer_BTN);
		Add_Student_Transfer_BTN.click();
		Wait_For_element(Enter_From_TIC_Code);
		Select_From_TIC_Code.click();
		PauseScript(1);
		Enter_From_TIC_Code.sendKeys("269");
		PauseScript(1);
		Enter_From_TIC_Code.sendKeys(Keys.ENTER);
		Wait_For_element(Select_Course_Name);
		Select_Course_Name.click();
		Select_Course_Name.sendKeys(Keys.ENTER);
		Wait_For_element(Select_Scheme_Name);
		Select_Scheme_Name.sendKeys("test grand55" + Keys.ENTER);

//		==== Selection Of Students ==========
		if (isElementVisible(Select_Student_1)) {

			Wait_For_element(Select_Student_1);
			Select_Student_1.click();
			if (isElementVisible(Select_Student_2)) {

				Wait_For_element(Select_Student_2);
				Select_Student_2.click();
				if (isElementVisible(Select_Student_3)) {

					Wait_For_element(Select_Student_3);
					Select_Student_3.click();
					if (isElementVisible(Select_Student_4)) {

						Wait_For_element(Select_Student_4);
						Select_Student_4.click();
						if (isElementVisible(Select_Student_5)) {

							Wait_For_element(Select_Student_5);
							Select_Student_5.click();
							if (isElementVisible(Select_Student_6)) {

								Wait_For_element(Select_Student_6);
								Select_Student_6.click();
								if (isElementVisible(Select_Student_7)) {

									Wait_For_element(Select_Student_7);
									Select_Student_7.click();
									if (isElementVisible(Select_Student_8)) {

										Wait_For_element(Select_Student_8);
										Select_Student_8.click();

										if (isElementVisible(Select_Student_9)) {

											Wait_For_element(Select_Student_9);
											Select_Student_9.click();

											if (isElementVisible(Select_Student_10)) {

												Wait_For_element(Select_Student_10);
												Select_Student_10.click();

											}
										}
									}
								}
							}
						}
					}
				}
			}
			Wait_For_element(Select_To_TIC_Code);
			Select_To_TIC_Code.sendKeys("268" + Keys.ENTER);
			Wait_For_element(Student_Transfer_Submit_BTN);
			Student_Transfer_Submit_BTN.click();
			Validation_Message();
		} else {

			System.out.println("The script logic is failed");
		}

	}

}
