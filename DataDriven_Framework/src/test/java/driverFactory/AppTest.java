package driverFactory;

import org.testng.Reporter;
import org.testng.annotations.Test;

import com.relevantcodes.extentreports.ExtentReports;
import com.relevantcodes.extentreports.ExtentTest;
import com.relevantcodes.extentreports.LogStatus;

import commonFunctions.FunctionLibrary;
import utils.AppUtil;
import utils.ExcelFileUtil;

public class AppTest extends AppUtil{
	String fileinputpath ="./DataTables/LoginTestData.xlsx";
	String fileoutpath ="./DataTables/LoginResults.xlsx";
	ExtentReports reports;
	ExtentTest logger;
	@Test
	public void startTest() throws Throwable
	{
		//define html path to generate html report under target folder
		reports = new ExtentReports("./target/ExtentReports/adminlogin.html");
		//create reference object to call excelfileutil class methods
		ExcelFileUtil xl = new ExcelFileUtil(fileinputpath);
		//count no of rows in AdminLogin sheet
		int rc = xl.rowCount("AdminLogin");
		Reporter.log("No of rows are::"+rc,true);
		for(int i=1;i<=rc;i++)
		{
		logger =reports.startTest("Validate Admin Login");
		logger.assignAuthor("Ranga");
			//read username and password cells from AdminLogin sheet
			String username = xl.getCellData("AdminLogin", i, 0);
			String password = xl.getCellData("AdminLogin", i, 1);
			logger.log(LogStatus.INFO,username+"   "+ password);
			//call admin login method from funcctionlibrary class
			boolean res = FunctionLibrary.adminLogin(username, password);
			if(res)
			{
				//if res is true write as pass into status cell
				xl.setCellData("AdminLogin", i, 2, "Pass", fileoutpath);
				logger.log(LogStatus.PASS, "Login Success");
			}
			else
			{
				//if res is false write as Fail into status cell
				xl.setCellData("AdminLogin", i, 2, "fail", fileoutpath);
				logger.log(LogStatus.FAIL, "Login Fail");
			}
			reports.endTest(logger);
			reports.flush();
		}
	}

}
