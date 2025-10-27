package TC_Main_Site;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_MainSite_Book_Your_EV_Vehicle extends Base{

	
	@Test
	public void verify_RECaptacha()
	{
//		driver.get("https://staging.nirbharkaushal.com/hayasa-nirbhar/ev-services");
//		driver.get("https://staging.nirbharkaushal.com/hayasa-nirbhar/index");
		
		driver.get("https://staging.nirbharkaushal.com/hayasa-nirbhar/connect-with-us");
		
		PO_Main_Captcha.Verify_The_Recaptcha_ContactUs_page();
		
		
//		PO_Main_Captcha.Verify_the_reCAPTCHA_token_the_user_is_not_bot();
		
//		PO_Main_Captcha.Fill_EV_Vehicle_Booking_Form();
	}
}
