package Abstract;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class abstractClass extends Random_Name {

	public static WebDriver driver;
	

//	================== Check the element is visible or not =========

	public boolean isElementVisible(WebElement element) {
		try {
//			Wait_For_element(element);
			return element.isDisplayed();
		} catch (Exception e) {
			return false; // Element is not visible or doesn't exist
		}
	}

//	================== Check Element is enabled or not ======

	public boolean isElementEnabled(WebElement element) {
		try {
			return element.isEnabled();
		} catch (Exception e) {
			return false; // Element is not visible or doesn't exist
		}
	}

//	=========================== To pause the script ==========
	public void PauseScript(double d) {
		try {
			Thread.sleep((long) (d * 1000));
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
//	=============================== Scroll To the Element =========================

	public void scrollTo(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
//		Wait_For_element(element);
		js.executeScript("arguments[0].scrollIntoView(true);", element);
	}

//	================= Wait by element ====================
	public void Wait_For_element(WebElement element) {
		// Thread.sleep(sec * 1000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(element));

	}

//	======================= implicit wait ============

	public void implicit_wait() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

//	=================== Handle VAlidation toast message ===============

	@FindBy(xpath = "//div[@class='Toastify']")
	WebElement Capture_Message;

//	@FindBy(xpath = "//div[contains(text(),'Designation Updated Successfully')]")
	@FindBy(xpath = "//*[@class='Toastify__toast-container Toastify__toast-container--top-right']//div//button")
	public WebElement validation_Remove;

	public void Validation_Message() {

		Wait_For_element(Capture_Message);
		System.out.println(Capture_Message.getText());
		Wait_For_element(validation_Remove);
		validation_Remove.click();
	}

//	======================== Image Path ====================

	public String Path() {
		String Path = System.getProperty("user.dir") + "\\TestImage.jpg";
		return Path;
	}

	public String Path_PDF() {
		String Path = System.getProperty("user.dir") + "\\dummy.pdf";
		return Path;
	}
//	===================== Search Box ============

	@FindBy(xpath = "//input[@placeholder='Search']")
	WebElement search_Box;

	public WebDriver driver2;

	public void Searh_Fun(String data) {
		search_Box.sendKeys(data);
	}

	public String DatePicker() {

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);

		return date;

	}

	public String DateYear() {

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/yyyy");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);

		return date;

	}

	public String DateMonth() {

		SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);

		return date;

	}
	public String DateDay() {

		SimpleDateFormat dateFormat = new SimpleDateFormat("MM/yyyy");
		Date today = Calendar.getInstance().getTime();
		String date = dateFormat.format(today);

		return date;

	}
	
//	======================================= Unique Field data =============================

	protected static int GetCounterFOR_ServiceCenter() {
		try {
			if (Files.exists(Paths.get(System.getProperty("user.dir")+ "\\counter.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir")+ "\\counter.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void SaveCounterFOR_ServiceCenter(int counter) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\counter.txt"))) {
			writer.write(String.valueOf(counter));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	======================================= Center Employuee Autoincremnt code =============================

	protected static int getcounterFromFile() {
		try {
			if (Files
					.exists(Paths.get(System.getProperty("user.dir") + "\\employee.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\employee.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void savecounterToFile(int counter) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\employee.txt"))) {
			writer.write(String.valueOf(counter));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	================================ Regional Partner Incremeted Valus ============

	protected static int getcountRegionalOwner() {
		try {
			if (Files.exists(Paths.get(System.getProperty("user.dir") + "\\employee.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\count.txt"))).trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void savecountRegionalOwner(int Count) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\count.txt"))) {
			writer.write(String.valueOf(Count));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	=============================== User Logout =======================

//	@FindBy(xpath = "//*[@id=\"kt_app_header_wrapper\"]/div[2]/div[2]/div[1]")
	@FindBy(xpath = "//div[@data-kt-menu-trigger=\"{default: 'click'}\"]//img")
	WebElement Site_Logo_For_Logout;

	@FindBy(xpath = "//a[normalize-space()='Sign Out']")
	WebElement SignOut_Link;

	@FindBy(xpath = "//h1[@class='text-gray-900 fw-bolder mb-3']")
	WebElement Verify_User_Logout_Successfully;

	public void User_logout() {
		PauseScript(3);
//		Wait_For_element(Site_Logo_For_Logout);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOf(Site_Logo_For_Logout));
		Site_Logo_For_Logout.click();
//		Wait_For_element(SignOut_Link);
//		wait.until(ExpectedConditions.visibilityOf(SignOut_Link));
		PauseScript(2);
		SignOut_Link.click();
		PauseScript(2);
	}

//	==================== Action Method ===============================

//	@FindBy(xpath = "//a[normalize-space()='Actions']")
//	public WebElement Action_DropDown;

	@FindBy(xpath = "//a[normalize-space()='Edit']")
	public WebElement Select_Edit_Option;

	@FindBy(xpath = "//a[normalize-space()='View']")
	public WebElement Select_View_Option;

	@FindBy(xpath = "//a[@data-tooltip-id='schedule-tooltip']")
	public WebElement Select_Schedule_Option;

	@FindBy(xpath = "//a[normalize-space()='Start']")
	public WebElement Select_Start_Option;

	@FindBy(xpath = "//a[normalize-space()='Delete']")
	public WebElement Select_Delete_Option;

	@FindBy(xpath = "//button[normalize-space()='Yes, delete it!']")
	public WebElement Yes_Delete_BTN;

	@FindBy(xpath = "//button[normalize-space()='OK']")
	public WebElement Deleted_OK_BTN;

	@FindBy(xpath = "(//a[@data-tooltip-id='change-status-tooltip'][normalize-space()='Change Status'])[1]")
	public WebElement Change_Status_Option;

//	==================================== Training Center Unique field ============

	protected static int getcountfor_training_Cen() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\training_Center.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\training_Center.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void save_countfor_training_Cen(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\training_Center.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	======================== PinCode Auto increment ================

	protected static int Get_Last_Used_PinCode() {
		try {
			if (Files.exists(Paths.get(System.getProperty("user.dir") + "\\PinCode.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\PinCode.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void Save_Last_Used_PinCode(int PinCode) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\PinCode.txt"))) {
			writer.write(String.valueOf(PinCode));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//==================================== Training Center Employee Email field ============

	protected static int getcountfor_training_Cen_EMP() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\training_Center_EMP.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\training_Center_EMP.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void save_countfor_training_Cen_EMP(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\training_Center_EMP.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ==================================== TIC Central Body Grand field
	// ============

	protected static int getcountfor_TIC_Grand() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Grand.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\TIC_Grand.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void save_countfor_TIC_Grand(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TIC_Grand.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ==================================== TIC Central Body Grand field
	// ============

	protected static int getcountfor_TIC_Scheme() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Scheme.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\TIC_Scheme.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void save_countfor_TIC_Scheme(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TIC_Scheme.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	=============================== Daynamic url get method for Failed TEst cases ================

	public void generic_Logout() {
		String Current_URL = driver.getCurrentUrl();
		System.out.println(Current_URL);
	}

	// ==================================== TIC Central Body Grand field
	// ============

	protected static int GetCounter_TIC_Saction_Fields() {
		try {
			if (Files.exists(Paths.get(
					System.getProperty("user.dir") + "\\TCI_Saction_Uni_Fields.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\TCI_Saction_Uni_Fields.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void SaveCounter_TIC_Saction_Fields(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TCI_Saction_Uni_Fields.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ==================================== Get Response and use accordingly
	// ===========

	protected static String GetSiteResponse() {
		try {
			if (Files.exists(Paths.get(
					System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response.txt")))
						.trim();
				return (counterValue);
			} else {
//					return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//				return 1;
		}
		return null;
	}

	protected static void SaveSiteResponse(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ==================================== Get token and use accordingly
	// ===========

	protected static String GetSiteResponsetoken() {
		try {
			if (Files.exists(Paths.get(
					System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response_Token.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response_Token.txt")))
						.trim();
				return (counterValue);
			} else {
//							return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//						return 1;
		}
		return null;
	}

	protected static void SaveSiteResponsetoken(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response_Token.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		============================= GEt Training Center Center Code =========================

	protected static String GetTIC_ID() {
		try {
			if (Files.exists(Paths.get(System.getProperty("user.dir") + "\\TIC_ID.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\TIC_ID.txt"))).trim();
				return (counterValue);
			} else {
//					return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//				return 1;
		}
		return null;
	}

	protected static void SaveTIC_ID(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\TIC_ID.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	============================== save and get Center id from response =============

//	============================= GEt Training Center Center Code =========================

	protected static String GetTIC_Center_ID() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Center_ID.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\TIC_Center_ID.txt")))
						.trim();
				return (counterValue);
			} else {
//				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//			return 1;
		}
		return null;
	}

	protected static void SaveTIC_Center_ID(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\TIC_Center_ID.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		============================= GEt Training Center user Name =========================

	protected static String Get_Classroom_ID() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Classroom_ID.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\TIC_Classroom_ID.txt")))
						.trim();
				return (counterValue);
			} else {
//					return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//				return 1;
		}
		return null;
	}

	protected static void Save_Classroom_ID(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TIC_Classroom_ID.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
//	==================== Store Employee email ===========
	protected static String Get_Daynamic_Faculty_Email() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\Daynamic_Faculty_Email.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Daynamic_Faculty_Email.txt")))
						.trim();
				return (counterValue);
			} else {
//					return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//				return 1;
		}
		return null;
	}
	
	protected static void Save_Daynamic_Faculty_Email(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Daynamic_Faculty_Email.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		============================= GEt Training Center Password =========================

	protected static String Get_Laboraty_ID() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Laboraty_ID.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\TIC_Laboraty_ID.txt")))
						.trim();
				return (counterValue);
			} else {
//							return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//						return 1;
		}
		return null;
	}

	protected static void Save_Laboraty_ID(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\TIC_Laboraty_ID.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//				============================= GEt washroom id=========================

	protected static String Get_Washroom_ID() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Washroom_ID.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\TIC_Washroom_ID.txt")))
						.trim();
				return (counterValue);
			} else {
//									return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//								return 1;
		}
		return null;
	}

	protected static void Save_Washroom_ID(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\TIC_Washroom_ID.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	============================= GEt Training Center Password =========================

	protected static String Get_TIC_Center_Code() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\TIC_Center_Code.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\TIC_Center_Code.txt")))
						.trim();
				return (counterValue);
			} else {
//						return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//					return 1;
		}
		return null;
	}

	protected static void Save_TIC_Center_Code(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\TIC_Center_Code.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ==================================== Get token and use accordingly of OEm
	// Login ===========

	protected static String GetSiteResponsetokenOfOem() {
		try {
			if (Files.exists(Paths.get(
					System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response_TokenOfOEM.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response_TokenOfOEM.txt")))
						.trim();
				return (counterValue);
			} else {
//							return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
//						return 1;
		}
		return null;
	}

	protected static void SaveSiteResponsetokenOfOEM(String responseBody) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\TIC_Edit_Profile_Response_TokenOfOEM.txt"))) {
			writer.write(String.valueOf(responseBody));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	// ==================================== Training Center Toolkit Payment field
	// ============

	protected static int getcountfor_training_Cen_Tookit_pay() {
		try {
			if (Files.exists(Paths.get(
					System.getProperty("user.dir") + "\\training_Center_Tookit_pay.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\training_Center_Tookit_pay.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void save_countfor_training_Cen_Tookit_pay(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\training_Center_Tookit_pay.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		==================================== Student Inquiry student name with out tic code  ============

	protected static int Get_Student_Inq_Student_Name() {
		try {
			if (Files.exists(Paths.get(
					System.getProperty("user.dir") + "\\Student_Inq_Student_Name.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\Student_Inq_Student_Name.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void Save_Student_Inq_Student_Name(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Student_Inq_Student_Name.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		==================================== Student Inquiry student name with out tic code  ============

	protected static int Get_Student_Confirm_UUID() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Student_Confirm_UUID.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths.get(
						System.getProperty("user.dir") + "\\Student_Confirm_UUID.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void Save_Student_Confirm_UUID(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Student_Confirm_UUID.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		==================================== FAculty -- Faculty number incremented valu  ============

	protected static int Get_Faculty_No() {
		try {
			if (Files.exists(
					Paths.get(System.getProperty("user.dir") + "\\Faculty_No.txt"))) {
				String counterValue = new String(Files.readAllBytes(
						Paths.get(System.getProperty("user.dir") + "\\Faculty_No.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void Save_Faculty_No(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter(System.getProperty("user.dir") + "\\Faculty_No.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//		==================================== unicqu mobile nuber for students inquires  ============

	protected static int Get_Std_Inq_Mobile_No() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Std_Inq_Mobile_No.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Std_Inq_Mobile_No.txt")))
						.trim();
				return Integer.parseInt(counterValue);
			} else {
				return 1;
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return 1;
		}
	}

	protected static void Save_Std_Inq_Mobile_No(int training_Center) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Std_Inq_Mobile_No.txt"))) {
			writer.write(String.valueOf(training_Center));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

//	==================================== unicqu mobile nuber for students inquires  ============

	protected static String Get_Transfred_STD_Batch_Code() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Transfred_STD_Batch_Code.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Transfred_STD_Batch_Code.txt")))
						.trim();
				return (counterValue);
			} else {
				return "1";
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return "1";
		}
	}

	protected static void Save_Transfred_STD_Batch_Code(String get_Batch_Code) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Transfred_STD_Batch_Code.txt"))) {
			writer.write(String.valueOf(get_Batch_Code));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
//	==================================== Save Faculty Center Code ============
	
	protected static String Get_Faculty_Center_Code() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Faculty_Center_Code.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Faculty_Center_Code.txt")))
						.trim();
				return (counterValue);
			} else {
				return "1";
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return "1";
		}
	}
	
	protected static void Save_Faculty_Center_Code(String get_Batch_Code) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Faculty_Center_Code.txt"))) {
			writer.write(String.valueOf(get_Batch_Code));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
//	==================================== Save Faculty Password ============
	
	protected static String Get_Faculty_Password() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Faculty_Password.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Faculty_Password.txt")))
						.trim();
				return (counterValue);
			} else {
				return "1";
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return "1";
		}
	}
	
	protected static void Save_Faculty_Password(String get_Batch_Code) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Faculty_Password.txt"))) {
			writer.write(String.valueOf(get_Batch_Code));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
//	==================================== Save Faculty UserName ============
	
	protected static String Get_Faculty_UserName() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Faculty_UserName.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Faculty_UserName.txt")))
						.trim();
				return (counterValue);
			} else {
				return "1";
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return "1";
		}
	}
	
	protected static void Save_Faculty_UserName(String get_Batch_Code) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Faculty_UserName.txt"))) {
			writer.write(String.valueOf(get_Batch_Code));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
//	==================================== Save Faculty Latest Notice Titile ============
	
	protected static String Get_Faculty_Notice_Title() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Faculty_Notice_Title.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Faculty_Notice_Title.txt")))
						.trim();
				return (counterValue);
			} else {
				return "1";
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return "1";
		}
	}
	
	protected static void Save_Faculty_Notice_Title(String get_Batch_Code) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Faculty_Notice_Title.txt"))) {
			writer.write(String.valueOf(get_Batch_Code));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
//	==================================== Save Faculty Latest Notice Titile ============
	
	protected static String Get_Holiday_Name() {
		try {
			if (Files.exists(Paths
					.get(System.getProperty("user.dir") + "\\Holiday_Name.txt"))) {
				String counterValue = new String(Files.readAllBytes(Paths
						.get(System.getProperty("user.dir") + "\\Holiday_Name.txt")))
						.trim();
				return (counterValue);
			} else {
				return "1";
			}
		} catch (IOException | NumberFormatException e) {
			e.printStackTrace();
			return "1";
		}
	}
	
	protected static void Save_Holiday_Name(String get_Batch_Code) {
		try (BufferedWriter writer = new BufferedWriter(new FileWriter(
				System.getProperty("user.dir") + "\\Holiday_Name.txt"))) {
			writer.write(String.valueOf(get_Batch_Code));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
