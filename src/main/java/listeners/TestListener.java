package listeners;

import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import utils.ExtentManager;
import utils.LoggerUtility;
import utils.ScreenShotUtility;

public class TestListener implements ITestListener {
	
	private Logger log = LoggerUtility.getLogger(TestListener.class);
	
	private static ExtentReports extent = ExtentManager.getInstance();
	
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	
	public void onTestStart(ITestResult result) {
		test.set(extent.createTest(result.getMethod().getMethodName()));
		log.info("Test Started" +result.getName());
	}
	
	public void onTestSuccess(ITestResult result) {
		test.get().pass("Test Case is Passed" +result.getName());
		log.info("Test Case is Passed" +result.getName());
	}
	
	public void onTestFailure(ITestResult result) {
		
		String screenshot = ScreenShotUtility.takeScreenshot(result.getName());
		test.get().fail("Test Case Failed:" +result.getName());
		test.get().fail("Failed due to:" +result.getThrowable());
		test.get().addScreenCaptureFromPath(screenshot);
		log.info("Test Case Failed:" +result.getName());
		log.info("Failed due to:" +result.getThrowable());
	}
	
	public void onFinish(ITestContext context) {
		extent.flush();
	}

}
