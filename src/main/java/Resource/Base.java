package Resource;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;
import java.util.Optional;

import org.apache.commons.io.FileUtils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v117.network.Network;
import org.openqa.selenium.devtools.v117.network.model.RequestId;
import org.openqa.selenium.devtools.v117.network.model.Response;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;

import Abstract.abstractClass;
import Android_Apps.Faculty_App_Login_Credationls;
import Android_Apps.Student_Login;
import Json_DATA.Fetch_Json_response;
import Main_Site.GET_Creds_From_Mail_OF_Training_Center;
import Main_Site.MainSite_Book_Your_EV_Vehicle;
import Main_Site.Main_Site_Student_Inquiry;
import Main_Site.Pincode;
import Main_Site.TIC_Inquiry_Form;
import Main_Site.TIC_Service_And_Training_Center_Request;
import Main_Site.Training_Center_Inquiry;
import Main_Site.Training_Center_Registration;
import Main_Site.Training_Center_Request_Approved;
import New_Full_Center_Create_Flow.Center_Login_From_mail;
import New_Full_Center_Create_Flow.Oem_Request_Handel;
import Oem.OEM_Agreements;
import Oem.OEM_Batch_Management;
import Oem.OEM_Change_Password;
import Oem.OEM_Dispatch;
import Oem.OEM_Documents;
import Oem.OEM_Employee;
import Oem.OEM_Equipment;
import Oem.OEM_Fee_Structure;
import Oem.OEM_Final_Inspection_Approve;
import Oem.OEM_Payment_Reconcile;
import Oem.OEM_Physical_Assessment_Scheduled_And_Approve;
import Oem.OEM_Roles_Permissions;
import Oem.OEM_ServiceAndTraining_Center;
import Oem.OEM_Trainings;
import Oem.OEM_Virtual_Assessment_Scheduled_And_Approve;
import Oem.Oem_Department;
import Oem.Oem_Designation;
import Oem.Roles;
import Regional_Partner.Regional_Partner_login;
import Service_Center.Service_Center_Roles;
import Super_Admin.SuperAdmin;
import Super_Admin.SuperAdmin_State;
import Super_Admin.Super_Admin_Caste;
import Super_Admin.Super_Admin_Cities;
import Super_Admin.Super_Admin_Constituency;
import Super_Admin.Super_Admin_Course;
import Super_Admin.Super_Admin_Districts;
import Super_Admin.Super_Admin_PinCode;
import Super_Admin.Super_Admin_Zones;
import TIC_Center_Body.Center_Body_Roles;
import TIC_Center_Body.Central_Body_Costs;
import TIC_Center_Body.Central_Body_Department;
import TIC_Center_Body.Central_Body_Designation;
import TIC_Center_Body.Central_Body_Employees;
import TIC_Center_Body.Central_Body_Mamage_Batches;
import TIC_Center_Body.Central_Body_Quota_Grand_Master;
import TIC_Center_Body.Central_Body_Quota_Sanction_Order_Details;
import TIC_Center_Body.Central_Body_Quota_Schemes;
import TIC_Center_Body.Central_Body_Reasons;
import TIC_Center_Body.Central_Body_Student_Inquiry;
import TIC_Center_Body.Central_Body_Student_Transfer;
import TIC_Center_Body.Central_Body__Change_Password;
import Training_Center.Training_Center_Batch_Creations;
import Training_Center.Training_Center_Departments;
import Training_Center.Training_Center_Designation;
import Training_Center.Training_Center_Employees;
import Training_Center.Training_Center_Hoilday;
import Training_Center.Training_Center_Login;
import Training_Center.Training_Center_Notice;
import Training_Center.Training_Center_Payment_Details;
import Training_Center.Training_Center_Student_Inquiry;
import Training_Center.Training_Center_Student_Transfer;
import Training_Center.Training_Cetner_Roles;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

public class Base extends abstractClass {

	public WebDriver driver;
	public DevTools devTools;
	public Roles po;
	public abstractClass PO_abstract;
	public SuperAdmin PO_Superadmin;
	public SuperAdmin_State PO_SP_State;
	public Center_Body_Roles PO_Central_Body;
	public Super_Admin_Caste PO_SP_Caste;
	public Central_Body_Designation PO_TIC_Deg;
	public Central_Body_Department PO_TIC_Dep;
	public Central_Body_Employees PO_TIC_Employee;
	public Super_Admin_Zones PO_SUperAdmin_Zones;
	public Regional_Partner_login PO_Regional_partners;
	public Super_Admin_Cities PO_SuperAdmin_City;
	public Super_Admin_Districts PO_SuperAdmin_District;
	public Super_Admin_PinCode PO_SuperAdmin_PinCode;
	public Super_Admin_Constituency PO_SuperAdmin_constituency;
	public Super_Admin_Course PO_SuperAdmin_Course;
	public Central_Body__Change_Password PO_TIC_ChangePassword;
	public OEM_Change_Password PO_OEM_ChangePassword;
	public TIC_Inquiry_Form PO_Main_Inquiry;
	public Oem_Designation PO_OEM_Designation;
	public Oem_Department PO_OEM_Department;
	public OEM_Fee_Structure PO_OEM_Fee;
	public OEM_Trainings PO_OEM_Training;
	public OEM_Employee PO_OEM_Employee;
	public OEM_Documents PO_OEM_Documents;
	public OEM_Agreements PO_OEM_Agreement;
	public OEM_ServiceAndTraining_Center PO_OEM_ServiceCenter;
	public TIC_Service_And_Training_Center_Request PO_WebSite_Service_Form;
	public OEM_Batch_Management PO_OEM_Batch_Manag;
	public Oem_Request_Handel PO_OEM_Req_Handel;
	public Center_Login_From_mail PO_Center_Login_Mail;
	public Pincode PO_Pincode;
	public Training_Center_Inquiry PO_Training_Center_Inquiry;
	public Training_Center_Registration PO_Training_Center_Mail;
	public OEM_Equipment PO_OEM_Equick;
	public Service_Center_Roles PO_Center_Apply_Batch;
	public Training_Center_Request_Approved PO_TIC_Req_Accept;
	public GET_Creds_From_Mail_OF_Training_Center PO_TIC_MAIl;
	public Training_Cetner_Roles PO_Training_Roles;
	public Training_Center_Login PO_Training_Login;
	public Training_Center_Departments PO_Training_Dept;
	public Training_Center_Designation PO_Training_Desg;
	public Training_Center_Employees PO_Training_EMP;
	public Training_Center_Payment_Details PO_Training_Payment;
	public OEM_Payment_Reconcile PO_OEM_Payment_rec;
	public Central_Body_Reasons PO_TIC_Reason;
	public Central_Body_Quota_Grand_Master PO_TIC_Quota_Grand;
	public Central_Body_Quota_Schemes PO_TIC_Quota_Scheme;
	public Central_Body_Costs PO_TIC_Quota_Cost;
	public Central_Body_Quota_Sanction_Order_Details PO_TIC_Sanction;
	public OEM_Roles_Permissions PO_OEM_Role_Permission;
	public Fetch_Json_response PO_TIC_Media;
	public OEM_Virtual_Assessment_Scheduled_And_Approve PO_OEM_Vir_Assem;
	public OEM_Dispatch PO_OEM_Disp;
	public OEM_Physical_Assessment_Scheduled_And_Approve PO_OEM_Physical_Ass;
	public OEM_Final_Inspection_Approve PO_OEM_Final_Ass;
	public Main_Site_Student_Inquiry PO_Main_Site_STD_Inq;
	public Central_Body_Student_Inquiry PO_Central_Std_Inq;
	public Training_Center_Student_Inquiry PO_TIC_Std_Con;
	public MainSite_Book_Your_EV_Vehicle PO_Main_Captcha;
	public Central_Body_Student_Transfer PO_Central_Std_Tran;
	public Training_Center_Student_Transfer PO_TIC_Std_Tran;
	public Training_Center_Batch_Creations PO_TIC_Batch_Create;
	public Central_Body_Mamage_Batches PO_Central_man_Batch;
	public Faculty_App_Login_Credationls PO_Fac_App;
	public Training_Center_Notice PO_TIC_Notice;
	public Training_Center_Hoilday PO_TIC_Holiday;
//	public Student_Login APP_PO_Std_Login;

	@BeforeClass
	public WebDriver invoke_driver() throws IOException, URISyntaxException {

//		WebDriverManager.chromedriver().setup();

		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--headless");
//		options.addArguments("--auto-open-devtools-for-tabs"); 
//		options.addArguments("--enable-logging"); 
		driver = new ChromeDriver(options);

		driver.manage().window().maximize();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		devTools = ((ChromeDriver) driver).getDevTools();
		devTools.createSession();

		devTools.send(Network.enable(Optional.empty(), Optional.empty(), Optional.empty()));

		return driver;

	}

//	============ Appium Driver invoking =============
//	public String getApkFileName(String appType) {
//		switch (appType.toLowerCase()) {
//		case "faculty":
//			return "\\lmd-dev-faculty-release.apk";
//		case "student":
//			return "\\lmd-student-release-08_04_2025-1.apk";
//		case "assessor":
//			return "\\hayasa_assessor-dev-release.apk";
//		case "center":
//			return "\\trainingcenter-dev-release.apk";
//		default:
//			throw new IllegalArgumentException("Invalid App Type!");
//		}
//	}
//	
//	public AndroidDriver driverapp;
//	public AppiumDriverLocalService service;
//
//	public void Appium_Configration(String apkFileName) throws MalformedURLException, URISyntaxException {
//		
//		String basePath = System.getProperty("user.dir") + "\\src\\test\\java\\Appium_Apks";
//	    String apkFullPath = basePath + apkFileName;  // combine the path and filename
//	    
//		service = new AppiumServiceBuilder()
//				.withAppiumJS(
//						new File("C:\\Users\\netsol\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js"))
//				.withIPAddress("127.0.0.1").usingPort(4723).build();
//		service.start();
//
//		UiAutomator2Options Appium_options = new UiAutomator2Options();
//		Appium_options.setDeviceName("JeetMobile");
//		Appium_options.setApp(apkFullPath);
//
//		/*
//		 * .amend("appium:ensureWebviewsHavePages", true)
//		 * .amend("appium:nativeWebScreenshot", true) .amend("appium:newCommandTimeout",
//		 * 3600) .amend("appium:connectHardwareKeyboard", true);
//		 */
//
//		driverapp = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), Appium_options);
////		Android_Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//
//	}
//
//	
//
//	public void Appium_Tear_Down() {
//		driverapp.quit();
//		service.stop();
//	}

	public String captureNetworkResponse(String urlContains) {
		final String[] responseBody = { null }; // Array to capture response body

		// Add a listener to capture network responses
		devTools.addListener(Network.responseReceived(), responseReceived -> {
			RequestId requestId = responseReceived.getRequestId();
			Response response = responseReceived.getResponse();

			// Check if the response URL matches the condition (URL contains specific
			// string)
			if (response.getUrl().contains(urlContains)) {
				System.out.println("Captured URL: " + response.getUrl());
				System.out.println("Status Code: " + response.getStatus());

				// Fetch the response body
				Network.GetResponseBodyResponse bodyResponse = devTools.send(Network.getResponseBody(requestId));

				if (bodyResponse != null) {
					if (bodyResponse.getBase64Encoded()) {
						byte[] decodedBody = java.util.Base64.getDecoder().decode(bodyResponse.getBody());
						responseBody[0] = new String(decodedBody);
						System.out.println("Response Body (Decoded): " + responseBody[0]);
					} else {
						responseBody[0] = bodyResponse.getBody();
						System.out.println("Response Body: " + responseBody[0]);
//                        Wait_For_element(bodyResponse);
						SaveSiteResponsetoken(responseBody[0]);
					}
				}
			}
		});

		return responseBody[0]; // Return the captured response body
	}

	public String captureNetworkResponseOFEditprofile(String urlContains) {
		final String[] responseBody = { null }; // Array to capture response body

		// Add a listener to capture network responses
		devTools.addListener(Network.responseReceived(), responseReceived -> {
			RequestId requestId = responseReceived.getRequestId();
			Response response = responseReceived.getResponse();

			// Check if the response URL matches the condition (URL contains specific
			// string)
//            if (response.getUrl().contains(urlContains) && "GET".equalsIgnoreCase(response.getRequestHeaders().get())) 
			if (response.getUrl().contains(urlContains)) {
				System.out.println("Captured URL: " + response.getUrl());
				System.out.println("Status Code: " + response.getStatus());

				// Fetch the response body
				Network.GetResponseBodyResponse bodyResponse = devTools.send(Network.getResponseBody(requestId));

				if (bodyResponse != null) {
					if (bodyResponse.getBase64Encoded()) {
						byte[] decodedBody = java.util.Base64.getDecoder().decode(bodyResponse.getBody());
						responseBody[0] = new String(decodedBody);
						System.out.println("Response Body (Decoded): " + responseBody[0]);
					} else {
						responseBody[0] = bodyResponse.getBody();
						System.out.println("Response Body: " + responseBody[0]);
//                        Wait_For_element(bodyResponse);
						SaveSiteResponse(responseBody[0]);
					}
				}
			}
		});

		return responseBody[0]; // Return the captured response body
	}

//	================== CApture response for Oem Token ============

	public String captureNetworkResponseOFOEM(String urlContains) {
		final String[] responseBody = { null }; // Array to capture response body

		// Add a listener to capture network responses
		devTools.addListener(Network.responseReceived(), responseReceived -> {
			RequestId requestId = responseReceived.getRequestId();
			Response response = responseReceived.getResponse();

			// Check if the response URL matches the condition (URL contains specific
			// string)
			if (response.getUrl().contains(urlContains)) {
				System.out.println("Captured URL: " + response.getUrl());
				System.out.println("Status Code: " + response.getStatus());

				// Fetch the response body
				Network.GetResponseBodyResponse bodyResponse = devTools.send(Network.getResponseBody(requestId));

				if (bodyResponse != null) {
					if (bodyResponse.getBase64Encoded()) {
						byte[] decodedBody = java.util.Base64.getDecoder().decode(bodyResponse.getBody());
						responseBody[0] = new String(decodedBody);
						System.out.println("Response Body (Decoded): " + responseBody[0]);
					} else {
						responseBody[0] = bodyResponse.getBody();
						System.out.println("Response Body: " + responseBody[0]);
//                        Wait_For_element(bodyResponse);
						SaveSiteResponsetokenOfOEM(responseBody[0]);
					}
				}
			}
		});

		return responseBody[0]; // Return the captured response body
	}

//	@AfterMethod
	public void afterMethod(ITestResult result) throws InterruptedException {
		if (result.getStatus() == ITestResult.FAILURE) {
			// If the test case fails, take a screenshot and perform logout
			String testCaseName = result.getMethod().getMethodName();
			try {
				String screenshotPath = getScreenshot(testCaseName, driver);
				System.out.println("Screenshot taken: " + screenshotPath);
//				User_logout();
			} catch (IOException e) {
				e.printStackTrace();
			}

		}
	}

	public String getScreenshot(String TestCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + TestCaseName + ".png");
		FileUtils.copyFile(source, file);
		System.out.println(file);
		return System.getProperty("user.dir") + "//reports//" + TestCaseName + ".png";
	}

//	@AfterMethod
	public void afterMethod1(ITestResult result) throws InterruptedException {
		if (result.getStatus() == ITestResult.FAILURE) {
			// If the test case fails, take a screenshot and perform logout
			String testCaseName = result.getMethod().getMethodName();
			try {

				String screenshotPath = getScreenshot(testCaseName, driver);
				System.out.println("Screenshot taken: " + screenshotPath);

			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	@BeforeClass
	public void pageobject() {
		po = new Roles(driver);
		PO_abstract = new abstractClass();
		PO_Superadmin = new SuperAdmin(driver);
		PO_SP_State = new SuperAdmin_State(driver);
		PO_Central_Body = new Center_Body_Roles(driver);
		PO_SP_Caste = new Super_Admin_Caste(driver);
		PO_TIC_Deg = new Central_Body_Designation(driver);
		PO_TIC_Dep = new Central_Body_Department(driver);
		PO_TIC_Employee = new Central_Body_Employees(driver);
		PO_SUperAdmin_Zones = new Super_Admin_Zones(driver);
		PO_Regional_partners = new Regional_Partner_login(driver);
		PO_SuperAdmin_City = new Super_Admin_Cities(driver);
		PO_SuperAdmin_District = new Super_Admin_Districts(driver);
		PO_SuperAdmin_PinCode = new Super_Admin_PinCode(driver);
		PO_SuperAdmin_constituency = new Super_Admin_Constituency(driver);
		PO_TIC_ChangePassword = new Central_Body__Change_Password(driver);
		PO_OEM_ChangePassword = new OEM_Change_Password(driver);
		PO_SuperAdmin_Course = new Super_Admin_Course(driver);
		PO_Main_Inquiry = new TIC_Inquiry_Form(driver);
		PO_OEM_Designation = new Oem_Designation(driver);
		PO_OEM_Department = new Oem_Department(driver);
		PO_OEM_Fee = new OEM_Fee_Structure(driver);
		PO_OEM_Training = new OEM_Trainings(driver);
		PO_OEM_Employee = new OEM_Employee(driver);
		PO_OEM_Documents = new OEM_Documents(driver);
		PO_OEM_Agreement = new OEM_Agreements(driver);
		PO_OEM_ServiceCenter = new OEM_ServiceAndTraining_Center(driver);
		PO_WebSite_Service_Form = new TIC_Service_And_Training_Center_Request(driver);
		PO_OEM_Batch_Manag = new OEM_Batch_Management(driver);
		PO_OEM_Req_Handel = new Oem_Request_Handel(driver);
		PO_Center_Login_Mail = new Center_Login_From_mail(driver);
		PO_Pincode = new Pincode(driver);
		PO_Training_Center_Inquiry = new Training_Center_Inquiry(driver);
		PO_Training_Center_Mail = new Training_Center_Registration(driver);
		PO_OEM_Equick = new OEM_Equipment(driver);
		PO_Center_Apply_Batch = new Service_Center_Roles(driver);
		PO_TIC_Req_Accept = new Training_Center_Request_Approved(driver);
		PO_TIC_MAIl = new GET_Creds_From_Mail_OF_Training_Center(driver);
		PO_Training_Roles = new Training_Cetner_Roles(driver);
		PO_Training_Login = new Training_Center_Login(driver);
		PO_Training_Dept = new Training_Center_Departments(driver);
		PO_Training_Desg = new Training_Center_Designation(driver);
		PO_Training_EMP = new Training_Center_Employees(driver);
		PO_Training_Payment = new Training_Center_Payment_Details(driver);
		PO_OEM_Payment_rec = new OEM_Payment_Reconcile(driver);
		PO_TIC_Reason = new Central_Body_Reasons(driver);
		PO_TIC_Quota_Grand = new Central_Body_Quota_Grand_Master(driver);
		PO_TIC_Quota_Scheme = new Central_Body_Quota_Schemes(driver);
		PO_TIC_Quota_Cost = new Central_Body_Costs(driver);
		PO_TIC_Sanction = new Central_Body_Quota_Sanction_Order_Details(driver);
		PO_OEM_Role_Permission = new OEM_Roles_Permissions(driver);
		PO_TIC_Media = new Fetch_Json_response(driver);
		PO_OEM_Vir_Assem = new OEM_Virtual_Assessment_Scheduled_And_Approve(driver);
		PO_OEM_Disp = new OEM_Dispatch(driver);
		PO_OEM_Physical_Ass = new OEM_Physical_Assessment_Scheduled_And_Approve(driver);
		PO_OEM_Final_Ass = new OEM_Final_Inspection_Approve(driver);
		PO_Main_Site_STD_Inq = new Main_Site_Student_Inquiry(driver);
		PO_Central_Std_Inq = new Central_Body_Student_Inquiry(driver);
		PO_TIC_Std_Con = new Training_Center_Student_Inquiry(driver);
		PO_Main_Captcha = new MainSite_Book_Your_EV_Vehicle(driver);
		PO_Central_Std_Tran = new Central_Body_Student_Transfer(driver);
		PO_TIC_Std_Tran = new Training_Center_Student_Transfer(driver);
		PO_TIC_Batch_Create = new Training_Center_Batch_Creations(driver);
		PO_Central_man_Batch = new Central_Body_Mamage_Batches(driver);
		PO_Fac_App = new Faculty_App_Login_Credationls(driver);
		PO_TIC_Notice = new Training_Center_Notice(driver);
		PO_TIC_Holiday = new Training_Center_Hoilday(driver);
//		APP_PO_Std_Login = new Student_Login(driverapp);

	}

	@AfterMethod
	public void Close() {
		driver.quit();

	}

}
