package Oem;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;
import groovy.transform.Final;

public class OEM_Inspections_Status_Update extends abstractClass{
	
	public WebDriver driver;
	
	public OEM_Inspections_Status_Update(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	========================== Scheduled Virtual Inspection ==============

	@FindBy(xpath = "//span[contains(text(),'Center Inspection')]")
	WebElement Center_Inspection_Link;
	
	@FindBy(xpath = "//span[normalize-space()='Schedule Virtual Inspections']")
	WebElement Schedule_Virtual_Inspection;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_DropDown;
	
	@FindBy(xpath = "//a[normalize-space()='Schedule']")
	WebElement Select_Schedule_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, Schedule It!']")
	WebElement Yes_Schedult_It_BTN;
	
	public void Scheduled_Virtual_Inspection() {
		
		Wait_For_element(Center_Inspection_Link);
		Center_Inspection_Link.click();
		Center_Inspection_Link.click();
		Wait_For_element(Schedule_Virtual_Inspection);
		Schedule_Virtual_Inspection.click();
		int counter = getcountfor_training_Cen();
//		counter--;
		String incrementedValue = "traininguser" + counter + Keys.ENTER;
		Searh_Fun(incrementedValue);
		Wait_For_element(Action_DropDown);
		Action_DropDown.click();
		Wait_For_element(Select_Schedule_Option);
		Select_Schedule_Option.click();
		Wait_For_element(Yes_Schedult_It_BTN);
		Yes_Schedult_It_BTN.click();
		
	}
	
}
