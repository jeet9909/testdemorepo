package Android_Apps;

import java.time.Duration;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import org.openqa.selenium.Keys;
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

public class Faculty_Android_App extends Base {

	public AndroidDriver driverapp;
//	private WebElement  MobileElement Notice = (MobileElement);

	public Faculty_Android_App(AndroidDriver driverapp) {

		PageFactory.initElements(new AppiumFieldDecorator(driverapp), this);
		this.driverapp = driverapp;
	}

//	=============== Faculty App Static Login ======================

	public void Faculty_App_Login() throws InterruptedException {
		PauseScript(10);
		driverapp.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button")).click();
		Thread.sleep(1000);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.sendKeys("Tic-250203010268");
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"))
				.sendKeys("christopherjeery@yopmail.com");
//				.sendKeys("testdataemp@yopmail.com");
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]"))
				.sendKeys("Test@123");
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]"))
				.click();
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.accessibilityId("Login")).click();
		Thread.sleep(2000);
		driverapp
				.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"))
				.click();
		Thread.sleep(500);
		// find element where content-desc contains 'TIC-'
		WebElement element = driverapp
				.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc,'TIC-')]"));

		String text = element.getAttribute("contentDescription");
		System.out.println("Captured dynamic text: " + text);
//		String Verify_Dashboard = driverapp.findElement(AppiumBy.xpath("//*[@id=\"sourceContainer\"]/div/div/div/div[3]/div/div/div/div[12]/span[3]")).getText();
//		System.out.println("Capture Center Code Form Dashboard:- " + Verify_Dashboard);

	}

//	=================== Faculty App Daynamic Login ================

	public void Faculty_Daynmic_login() throws InterruptedException {

		String Faculty_Center_Code = Get_Faculty_Center_Code();
		String Faculty_Username = Get_Faculty_UserName();
		String Faculty_Password = Get_Faculty_Password();

		Thread.sleep(10000);
		driverapp.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_button")).click();
		Thread.sleep(1000);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[1]"))
				.sendKeys(Faculty_Center_Code);
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[2]"))
				.sendKeys(Faculty_Username);
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]"))
				.click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.widget.EditText[3]"))
				.sendKeys(Faculty_Password);
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[2]"))
				.click();
		Thread.sleep(500);
		driverapp.findElement(AppiumBy.accessibilityId("Login")).click();
		Thread.sleep(5000);
		driverapp
				.findElement(AppiumBy.id("com.android.permissioncontroller:id/permission_allow_foreground_only_button"))
				.click();
		Thread.sleep(500);
	}

//		============= Faculty Dashbaord pagination==============

	public void Faculty_Dashboard_Pagination() throws InterruptedException {
		String Tic_Code = driverapp.findElement(AppiumBy.accessibilityId("TIC-250203010268")).getText();
//		String ticCode = Tic_Code.getText();
		System.out.println("Captured Tic Code:- " + Tic_Code);
//			if (Tic_Code.equalsIgnoreCase("TIC-250203010268")) {
		Thread.sleep(2000);
		driverapp.findElement(AppiumBy.className("android.widget.Button")).click();
//		Navigate_TO_Profile.click();
		Thread.sleep(2000);
//		Back_To_Dashboard.click();
		driverapp.findElement(AppiumBy.className("android.widget.ImageView")).click();
//				String Basic_Information = driverapp.findElement(AppiumBy.accessibilityId("Basic Information\\nName:\\nchristopher  Jeery\\nMobile No:\\n3216548975\\nEmail ID:\\nchristopherjeery@yopmail.com\\nAdhar Card No:\\n4781 5923 6851\\nPan Card No:\\nFDGYF2548F\\nQualification:\\nM.C.A.")).getText();
//				System.out.println(Basi c_Information);

//			}else {
//				System.out.println("Script Logic Failed");
//			}
	}

//	================= Faculty Mark My Attendance ============

	public void Facutly_Mark_my_Attendance() {

	}

//	================= Faculty Holiday page =================

	public void Faculty_Holiday_Pagination() {

		driverapp.findElement(AppiumBy.accessibilityId("Holiday\\n17 April\\n@#$@#WR$@#$@$@")).click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[4]"))
				.click();
		String No_Holiday = driverapp.findElement(AppiumBy.accessibilityId("No Holiday Available")).getText();
		System.out.println("Empty Hoilday List: " + No_Holiday);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();

	}

//	================== Daynamic holiday curd and verify from faculty app ========

	public void Faculty_App_Verify_daynamic_Holiday_list_Curd() {

		WebElement Dashboard_Holiday_Tab = driverapp
				.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc,'Holiday')]"));

		Dashboard_Holiday_Tab.click();
//		WebElement holidayCard = driverapp.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc,'Holiday')]"));
//
//		holidayCard.click();
		PauseScript(2);
//		List<WebElement> elements = driverapp.findElements(AppiumBy.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[7]/android.view.View"));
		List<WebElement> elements = driverapp
				.findElements(AppiumBy.xpath("//android.view.View[contains(@content-desc,'Apr')]"));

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
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView"))
				.click();
		PauseScript(1);
	}

//	============== FAculty My Attendance Log =============

	public void Faculty_My_Attendance_log() {

		driverapp.findElement(AppiumBy.accessibilityId("My Attendance\nLog")).click();
		String Page_Verification = driverapp.findElement(AppiumBy.accessibilityId("My Attendance")).getText();
		System.out.println("Verify The My Attendance page:- " + Page_Verification);
		String Total_Present = driverapp.findElement(AppiumBy.xpath("//android.view.View[@content-desc=\"02\"]"))
				.getText();
		System.out.println("Faculty Total Present:- " + Total_Present);
		String Total_Absent = driverapp.findElement(AppiumBy.xpath("//android.view.View[@content-desc=\"05\"]"))
				.getText();
		System.out.println("Faculty Total Absent:- " + Total_Absent);
		String Total_Holiday = driverapp.findElement(AppiumBy.xpath("//android.view.View[@content-desc=\"01\"]"))
				.getText();
		System.out.println("Faculty Total Hoilday:- " + Total_Holiday);

	}
//	================= Faculty Student Attendace ============

	public void Faculty_Take_Student_Attendance() {
		driverapp.findElement(AppiumBy.accessibilityId("Student\nAttendance")).click();
		for (int i = 0; i <= 50; i++) {
			PauseScript(4); // String
//	 Attendance_lsit_Page =
			driverapp.findElement(AppiumBy.accessibilityId("Attendance List")).getText();
			// System.out.println("Verify Student Attendance List page:- "
			// +Attendance_lsit_Page);
			driverapp.findElement(AppiumBy.xpath(
					"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]"))
					.click();

			PauseScript(2);

			if (driverapp.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc,'BA-')][1]")).isDisplayed()) {
				
				WebElement Batches = driverapp.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc,'BA-')][1]"));

				Batches.click();
				PauseScript(2);

				driverapp.findElement(AppiumBy.accessibilityId("Select Subject")).click();

				PauseScript(2);
				int j = 1;
				WebElement Subjects = driverapp
						.findElement(AppiumBy.xpath("//android.widget.Button[@content-desc][" + j + "]"));

				if (Subjects.isDisplayed()) {

					// =========== Absent Somes Student ======== PauseScript(2);
					Subjects.click();
					PauseScript(2);
					WebElement Students = driverapp
							.findElement(AppiumBy.xpath("//android.view.View[contains(@content-desc, 'UID')]"));
					PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
					Sequence swipe = new Sequence(finger, 1);

					swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(),
							500, 2500));
					swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
					swipe.addAction(
							finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 500, 1500));
					swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

					driverapp.perform(Arrays.asList(swipe));
					PauseScript(1);
					driverapp.perform(Arrays.asList(swipe));
					PauseScript(2);
					Students.click(); //
//	 ======== attendance taken =====
					driverapp.findElement(AppiumBy.accessibilityId("Next")).click();
					PauseScript(2);
					driverapp.findElement(AppiumBy.className("android.widget.EditText")).click();
					PauseScript(2);
					driverapp.findElement(AppiumBy.className("android.widget.EditText"))
							.sendKeys("What is Lorem Ipsum?");
					PauseScript(1);
					driverapp.navigate().back();
					PauseScript(2);
					driverapp.findElement(AppiumBy.accessibilityId("Finish")).click();
					PauseScript(1);
				} else {
					break;
				}
			}

		}

		// String Verify_Attendance_Taken =
//	 driverapp.findElement(AppiumBy.accessibilityId(  "Batch Name: \\nBA-250408000001\\nCourse Name: \\nElectric Vehicle Service Lead Technician\\nSubject: \\n(ASC/N9801	) Organize work and resources (Service)	\\nTotal Present\\n46\\nTotal Absent\\n02\\nTotal Student\\n48"
//	 ))
		// .getText(); // System.out.println("Verify The Attendance Taken:- " +
		// Verify_Attendance_Taken);

	}

	/*
	 * public void Faculty_Take_Student_Attendance() { int i = 0;
	 * driverapp.findElement(AppiumBy.accessibilityId("Student\nAttendance")).click(
	 * ); PauseScript(2); do { PauseScript(4); driverapp.findElement(AppiumBy.xpath(
	 * "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView[2]"
	 * )) .click();
	 * 
	 * // WebElement Batches = driverapp // .findElement(AppiumBy.xpath(
	 * "//android.view.View[contains(@content-desc,'BA-')][1]")); WebElement Batches
	 * = driverapp.findElement(AppiumBy.xpath(
	 * "//android.view.View[contains(@content-desc,'BA-')][1]")); boolean
	 * isBatchDisplayed = Batches.isDisplayed();
	 * 
	 * PauseScript(2);
	 * 
	 * if (Batches.isDisplayed()) { Batches.click(); PauseScript(2);
	 * 
	 * driverapp.findElement(AppiumBy.accessibilityId("Select Subject")).click();
	 * PauseScript(2);
	 * 
	 * int j = 1; WebElement Subjects = driverapp
	 * .findElement(AppiumBy.xpath("//android.widget.Button[@content-desc][" + j +
	 * "]"));
	 * 
	 * if (Subjects.isDisplayed()) {
	 * 
	 * // ======= Absent Some Students ====== PauseScript(2); Subjects.click();
	 * PauseScript(2);
	 * 
	 * WebElement Students = driverapp .findElement(AppiumBy.
	 * xpath("//android.view.View[contains(@content-desc, 'UID')]"));
	 * 
	 * PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
	 * Sequence swipe = new Sequence(finger, 1);
	 * 
	 * swipe.addAction(finger.createPointerMove(Duration.ofMillis(700),
	 * PointerInput.Origin.viewport(), 500, 2500));
	 * swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg(
	 * ))); swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
	 * PointerInput.Origin.viewport(), 500, 1500));
	 * swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg())
	 * );
	 * 
	 * driverapp.perform(Arrays.asList(swipe)); PauseScript(1);
	 * driverapp.perform(Arrays.asList(swipe)); PauseScript(2);
	 * 
	 * Students.click();
	 * 
	 * // ====== Attendance Taken ======
	 * driverapp.findElement(AppiumBy.accessibilityId("Next")).click();
	 * PauseScript(2);
	 * 
	 * driverapp.findElement(AppiumBy.className("android.widget.EditText")).click();
	 * PauseScript(2);
	 * 
	 * driverapp.findElement(AppiumBy.className("android.widget.EditText"))
	 * .sendKeys("What is Lorem Ipsum?"); PauseScript(1);
	 * 
	 * driverapp.navigate().back(); PauseScript(2);
	 * 
	 * driverapp.findElement(AppiumBy.accessibilityId("Finish")).click();
	 * PauseScript(1); } }
	 * 
	 * i++; // increment i after each loop } while (!isBatchDisplayed && i <= 50); }
	 */

//	================== Faculty Notice =============

	public void Faculty_Notice() {

		driverapp.findElement(AppiumBy.accessibilityId("Notice\\n@#$W@#@!#")).click();
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();

	}

//	=========== Verify_latest_Uploded_Notice_In_Faculty_App ============

	public void Verify_latest_Uploded_Notice_In_Faculty_App() {

		String Xpath_For_Notification = Get_Faculty_Notice_Title();
		((AndroidDriver) driverapp).openNotifications();

		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		WebElement notification = wait.until(ExpectedConditions.presenceOfElementLocated(
				AppiumBy.xpath("//android.widget.TextView[@text='" + Xpath_For_Notification + "']")));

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
		driverapp.findElement(AppiumBy.accessibilityId("Notice\n" + Xpath_For_Notification)).click();
		PauseScript(4);
		WebElement Notice = driverapp.findElement(AppiumBy.accessibilityId(Xpath_For_Notification
				+ "\nLorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum\n"
				+ DatePicker() + "\nRead More"));

		PauseScript(2);
		Notice.click();
		PauseScript(2);
		WebElement Inside_Notice = driverapp.findElement(AppiumBy.accessibilityId(Xpath_For_Notification));

		String Notice_Title = Inside_Notice.getAttribute("contentDescription");
		System.out.println("Capture latest Notice Title Uploded by Traiing Center:- " + Notice_Title);
		PauseScript(1);

		WebElement Attachment_Download = driverapp.findElement(AppiumBy.accessibilityId("Attachment Download"));

		if (Attachment_Download.isEnabled()) {

			WebElement Attachment_Download1 = wait.until(
					ExpectedConditions.presenceOfElementLocated((AppiumBy.accessibilityId("Attachment Download"))));
			Attachment_Download1.click();
			PauseScript(2);
			driverapp.findElement(AppiumBy.accessibilityId("Okay")).click();

		}

		PauseScript(1);
		driverapp.findElement(AppiumBy.xpath("//android.widget.ImageView")).click();
		PauseScript(2);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();
		PauseScript(3);
	}

//	============= Notice created From Training Center for both faculty and Student ===========

	public void Student_Notice_From_Tic() {

		String Xpath_For_Notification = Get_Faculty_Notice_Title();

		WebDriverWait wait = new WebDriverWait(driverapp, Duration.ofSeconds(30));
		PauseScript(1);
		PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
		Sequence swipe = new Sequence(finger, 1);

		swipe.addAction(finger.createPointerMove(Duration.ofMillis(0), PointerInput.Origin.viewport(), 500, 700));
		swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
		swipe.addAction(finger.createPointerMove(Duration.ofMillis(700), PointerInput.Origin.viewport(), 500, 1500));
		swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

		driverapp.perform(Arrays.asList(swipe));
		PauseScript(2);
		driverapp.findElement(AppiumBy.accessibilityId("Notice\n" + Xpath_For_Notification)).click();
		PauseScript(4);
		WebElement Notice = driverapp.findElement(AppiumBy.accessibilityId(Xpath_For_Notification
				+ "\nLorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged. It was popularised in the 1960s with the release of Letraset sheets containing Lorem Ipsum passages, and more recently with desktop publishing software like Aldus PageMaker including versions of Lorem Ipsum\n"
				+ DatePicker() + "\nRead More"));

		PauseScript(2);
		Notice.click();
		PauseScript(2);
		WebElement Inside_Notice = driverapp.findElement(AppiumBy.accessibilityId(Xpath_For_Notification));

		String Notice_Title = Inside_Notice.getAttribute("contentDescription");
		System.out.println("Capture latest Notice Title Uploded by Traiing Center:- " + Notice_Title);
		PauseScript(1);

		WebElement Attachment_Download = driverapp.findElement(AppiumBy.accessibilityId("Attachment Download"));

		if (Attachment_Download.isEnabled()) {

			WebElement Attachment_Download1 = wait.until(
					ExpectedConditions.presenceOfElementLocated((AppiumBy.accessibilityId("Attachment Download"))));
			Attachment_Download1.click();
			PauseScript(2);
			driverapp.findElement(AppiumBy.accessibilityId("Okay")).click();

		}

		PauseScript(1);
		driverapp.findElement(AppiumBy.xpath("//android.widget.ImageView")).click();
		PauseScript(2);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.widget.ImageView"))
				.click();
		PauseScript(3);
	}

//	============== Faculty app logout ===================
	public void Faculty_Logout() throws InterruptedException {
		PauseScript(3);
		driverapp.findElement(AppiumBy.xpath(
				"//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.View/android.view.View/android.view.View/android.view.View/android.view.View[1]/android.view.View[1]/android.widget.ImageView"))
				.click();
		Thread.sleep(1000);
		driverapp.findElement(AppiumBy.accessibilityId("Logout")).click();
		Thread.sleep(1000);
		driverapp.findElement(AppiumBy.accessibilityId("Log Out")).click();
		Thread.sleep(1500);
	}

}
