package Android_Apps;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Resource.Base;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class Student_Android_App extends Base {

	public AndroidDriver driverapp;

	public Student_Android_App(AndroidDriver driverapp) {

		this.driverapp = driverapp;
		PageFactory.initElements(new AppiumFieldDecorator(driverapp), this);
	}

	public void Student_Static_login() throws InterruptedException {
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

//	=============== Verify_latest_Uploded_Notice_In_Student_App  ===========

	public void Verify_latest_Uploded_Notice_In_Student_App() {
		PauseScript(2);
		String Latest_Notice = Get_Faculty_Notice_Title();
		((AndroidDriver) driverapp).openNotifications();

		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		WebElement notification = wait.until(ExpectedConditions
				.presenceOfElementLocated(AppiumBy.xpath("//android.widget.TextView[@text='" + Latest_Notice + "']")));

		System.out.println("Notification Text: " + notification.getText());
		PauseScript(1);
		driverapp.navigate().back();
		PauseScript(1);
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);

		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 500, 700));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), 500, 1500));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driverapp.perform(Arrays.asList(swipe));
		PauseScript(2);
		driverapp.findElement(AppiumBy.accessibilityId("Notice Board\n" + Latest_Notice)).click();
		PauseScript(3);
		driverapp.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc, '" + Latest_Notice + "')]"))
				.click();

		WebElement element = driverapp
				.findElement(AppiumBy.xpath("//android.view.View[@content-desc='" + Latest_Notice + "']"));

		String Notice_Of_App = element.getAttribute("content-desc");

		if (Latest_Notice.equals(Notice_Of_App)) {

			System.out.println("✅ Matching Record Found: " + Notice_Of_App);

		}

		WebElement Attachment_Download = driverapp.findElement(AppiumBy.accessibilityId("Attachment Download"));

		if (Attachment_Download.isEnabled()) {

			WebElement Attachment_Download1 = wait.until(
					ExpectedConditions.presenceOfElementLocated((AppiumBy.accessibilityId("Attachment Download"))));
			Attachment_Download1.click();
			PauseScript(2);
			driverapp.findElement(AppiumBy.accessibilityId("Okay")).click();

		}

		driverapp.findElement(AppiumBy.className("android.widget.ImageView")).click();
		PauseScript(2);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();

	}

//	================== Notice from Training Center For Both Student and Faculty ===========

	public void Notice_From_Tic() {
		PauseScript(1);
		String Latest_Notice = Get_Faculty_Notice_Title();

		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);

		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 500, 700));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), 500, 1500));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driverapp.perform(Arrays.asList(swipe));
		PauseScript(2);
		driverapp.findElement(AppiumBy.accessibilityId("Notice Board\n" + Latest_Notice)).click();
		PauseScript(3);
		driverapp.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc, '" + Latest_Notice + "')]"))
				.click();

		WebElement element = driverapp
				.findElement(AppiumBy.xpath("//android.view.View[@content-desc='" + Latest_Notice + "']"));

		String Notice_Of_App = element.getAttribute("content-desc");

		if (Latest_Notice.equals(Notice_Of_App)) {

			System.out.println("✅ Matching Record Found: " + Notice_Of_App);

		}

		WebElement Attachment_Download = driverapp.findElement(AppiumBy.accessibilityId("Attachment Download"));

		if (Attachment_Download.isEnabled()) {

			WebElement Attachment_Download1 = wait.until(
					ExpectedConditions.presenceOfElementLocated((AppiumBy.accessibilityId("Attachment Download"))));
			Attachment_Download1.click();
			PauseScript(2);
			driverapp.findElement(AppiumBy.accessibilityId("Okay")).click();

		}

		driverapp.findElement(AppiumBy.className("android.widget.ImageView")).click();
		PauseScript(2);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();
	}

//	================== Dynamic Holiday curds and verify from Student Application ============

	public void Student_App_Verify_daynamic_Holiday_list_Curd() {

		WebElement Dashboard_Holiday_Tab = driverapp
				.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc,'Holiday')]"));

		Dashboard_Holiday_Tab.click();
		LocalDate tomorrow = LocalDate.now();

		System.out.println("Current System Date:- " + LocalDate.now());
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM");
		String Current_Month = tomorrow.format(formatter);

		System.out.println("Current Moth:- " + Current_Month);
//			Input_Start_Date.sendKeys(formattedDate);
		PauseScript(2);
		List<WebElement> elements = driverapp
				.findElements(AppiumBy.xpath("//android.view.View[contains(@content-desc,'" + Current_Month + "')]"));

		System.out.println("Total Elements Found: " + elements.size());
		String Get_Holiday = Get_Holiday_Name();
		for (WebElement element : elements) {

			String actualtext = element.getAttribute("content-desc");
			if (actualtext != null && actualtext.contains(Get_Holiday)) {
				System.out.println("✅ Matching Record Found: " + actualtext);
			} else {
				System.out.println("❌ No Match: " + actualtext);
			}

		}

		System.out.println("Latest Holiday Created By Tic:- " + Get_Holiday);
		PauseScript(4);
		driverapp.findElement(AppiumBy.xpath("//android.widget.ImageView")).click();
		PauseScript(2);
		driverapp.findElement(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView"))
			.click();
		PauseScript(1);
	}

//	============== Student App Logout ===========

	public void Student_logout() {
		PauseScript(2);
		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		wait.until(
				ExpectedConditions.presenceOfElementLocated((AppiumBy.xpath(
						"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView"))));
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView"))
			.click();
		PauseScript(1);
		driverapp.findElement(AppiumBy.accessibilityId("Logout")).click();
		PauseScript(2);
		driverapp.findElement(AppiumBy.accessibilityId("Log Out")).click();

	}
}
