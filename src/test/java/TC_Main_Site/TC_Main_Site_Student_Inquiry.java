package TC_Main_Site;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Main_Site_Student_Inquiry extends Base{
	
	@Test
	public void TC_Student_Inquiry()
	{ 

		for(int i = 1; i<=487; i++) {
			
		
		driver.get("http://192.168.11.55/khushbu/nirbhar_qa/lmd-website-new/trainee");
//		driver.get("https://staging.nirbharkaushal.com/trainee");
		
		PO_Main_Site_STD_Inq.Search_Inquiry();
		
		PO_Main_Site_STD_Inq.Inquiry_Without_TIC_Code();
		}
	}

}
