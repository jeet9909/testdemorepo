package TC_Training_Center;

import org.testng.annotations.Test;

import Resource.Base;

public class TC_Training_Center_Batch_Creations extends Base{
	
	@Test
	public void Training_Center_Batch_Create()
	{
		PO_TIC_Batch_Create.Create_Batch_For_Transfred_Students();
	}

}
