package Oem;

import java.awt.Desktop.Action;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Abstract.abstractClass;

public class OEM_Payment_Reconcile extends abstractClass{
	
	public WebDriver driver;
	
	public OEM_Payment_Reconcile(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		this.driver=driver;
	}
	
//	================================= Approve Payment from Training Center ===================
	
	@FindBy(xpath = "//span[normalize-space()='Payment Reconcile']")
	WebElement Payment_Reconcile_Link;
	
	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement Search_Bar_Payment;
	
	@FindBy(xpath = "//a[normalize-space()='Actions']")
	WebElement Action_Dropdown;
	
	@FindBy(xpath = "//a[normalize-space()='Payment Received']")
	WebElement Select_Payment_Recived_Option;
	
	@FindBy(xpath = "//button[normalize-space()='Yes, I confirm!']")
	WebElement Yes_I_Confirn_BTN;
	
	@FindBy(xpath = "//button[normalize-space()='OK']")
	WebElement Valdiation_Delete_Sucessfully_OK_BTN;
	
	public void Status_Managed_TO_Approve()
	{
		Wait_For_element(Payment_Reconcile_Link);
		Payment_Reconcile_Link.click();
		Wait_For_element(Search_Bar_Payment);
		Search_Bar_Payment.sendKeys(Get_TIC_Center_Code());
//		Wait_For_element(Action_Dropdown);
//		Action_Dropdown.click();
		Wait_For_element(Select_Payment_Recived_Option);
		Select_Payment_Recived_Option.click();
		Wait_For_element(Yes_I_Confirn_BTN);
		Yes_I_Confirn_BTN.click();
		Wait_For_element(Valdiation_Delete_Sucessfully_OK_BTN);
		Valdiation_Delete_Sucessfully_OK_BTN.click();
	}

	
//	=================== Reject Payment from Training Center ===========
	
	
	
	public void Status_Managed_TO_Reject()
	{
		
		
	}
	
//	getcountfor_training_Cen_EMP
}
