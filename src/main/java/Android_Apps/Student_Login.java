package Android_Apps;

import org.openqa.selenium.support.PageFactory;

import Resource.Base;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Student_Login extends Base {

	public AndroidDriver driverapp;

	public Student_Login(AndroidDriver driverapp) {

		PageFactory.initElements(new AppiumFieldDecorator(driverapp), this);
		this.driverapp = driverapp;
	}

//	========== Static Student APp Login =============

	public void Static_Student_Login() throws InterruptedException {
		Thread.sleep(10000);
		driverapp.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button")).click();
		Thread.sleep(2000);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.sendKeys("tic-250203010268");
		Thread.sleep(1000);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"))
				.sendKeys("testautomationstudent11@yopmail.com");

		Thread.sleep(1000);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]"))
				.sendKeys("Oem@123!");

		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[3]"))
				.click();

		Thread.sleep(2000);
		driverapp.findElement(AppiumBy.className("android.widget.Button")).click();

	}


}
