package TC_Oem;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_OEM_Virtual_Assessment_Scheduled_And_Approve extends Base{
	
	@Test
	public void TC_Virtual_Assessment_Schedule()
	{
		PO_OEM_Vir_Assem.Daynamic_Virtual_Assessment_Schedule();
		
		PO_OEM_Vir_Assem.Daynamic_Virtual_Inspection_Approval();
		
		
	}

}
