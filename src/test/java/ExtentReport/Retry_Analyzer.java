package ExtentReport;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

import Abstract.abstractClass;
import Resource.Base;

public class Retry_Analyzer extends Base implements IRetryAnalyzer {

	
	private int count =0;
	private int retryLimit = 3;
	
	@Override
	public boolean retry(ITestResult result) {
		
		if(count<retryLimit) {
			System.out.println("Retrying " + result.getName() + " again and the count is " + (count+1));
			abstractClass ab = new abstractClass();
//			driver.quit();
			ab.User_logout();
			count++;
			return true;
		}
//		Logout();
		return false;
		
	}

}
