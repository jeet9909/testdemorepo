package Android_Apps;

import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Abstract.abstractClass;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class Training_Cetner_App extends abstractClass{
	
	
	public AndroidDriver driverapp;
	
	public Training_Cetner_App(AndroidDriver driverapp) {
		
		PageFactory.initElements(driverapp, this);
		this.driverapp=driverapp;
	}

	
//	=================== Dynamic Login Of Training Center App =============
	
//	TIC-250416010345
//	QMM#lvDf5w
//	christophernolan9989@yopmail.com
	
	public void Dynamic_login_Of_Training_Center() {
		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		WebElement user_email = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]")));
		PauseScript(1);
		user_email.click();
		user_email.sendKeys("christophernolan9989@yopmail.com");
		
		WebElement user_password  = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]")));
		user_password.click();
		user_password.sendKeys("QMM#lvDf5w");
		
		WebElement user_Center_Code = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]")));
		user_Center_Code.click();
		user_Center_Code.sendKeys("TIC-250416010345");
		
		WebElement Blank_Space = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id='android:id/content']/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[8]")));
		Blank_Space.click();
		
		WebElement Login_Btn = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.accessibilityId("Login")));
		Login_Btn.click();
		
		WebElement Verify_Hoem_page = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.view.View[@content-desc='Home']")));
		String Home_Page_Text = Verify_Hoem_page.getAttribute("content-desc");
		System.out.println("Text of Home page: - " + Home_Page_Text);

	}
	
//	======================= Uplaod Media of Training center ==========
	
	public void Upload_Images_And_Video_Of_Training_Center() {
		
		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		WebElement Training_center = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.ImageView[@content-desc='Training Center']")));
		PauseScript(1);
		Training_center.click();
		
		WebElement Location_Permission = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_foreground_only_button']")));
		PauseScript(0.5);
		Location_Permission.click();
		
		WebElement Add_Photo_1 = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.view.View[@content-desc='Add Photos\r\nTraining Center (0/2)']/android.widget.ImageView[1]")));
		PauseScript(0.5);
		Add_Photo_1.click();
		
		WebElement Allow_Record_Permission = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_foreground_only_button']")));
		PauseScript(0.5);
		Allow_Record_Permission.click();
		
//		============ Need to change the xpath when the code will updated ===========
		WebElement Tap_Shutter_Btn = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@resource-id='com.android.permissioncontroller:id/permission_allow_foreground_only_button']")));
		PauseScript(2.5);
		Tap_Shutter_Btn.click();
		
		WebElement Upload_Confirm_BTN = wait.until(ExpectedConditions.presenceOfElementLocated(AppiumBy.xpath("//android.widget.Button[@content-desc='Confirm']")));
		PauseScript(0.5);
		Upload_Confirm_BTN.click();
		
		
		
		
	}
	
	
}
