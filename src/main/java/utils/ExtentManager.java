package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import config.Config;

public class ExtentManager {
	
	private static ExtentReports extent;
	public static ExtentReports getInstance() {
		
		if(extent == null) {
			
			ExtentSparkReporter sparkReporter = new ExtentSparkReporter(Config.REPORTS_FOLDER + "report_" + Config.timeStamp + ".html" );
			extent = new ExtentReports();
			
			extent.attachReporter(sparkReporter);
			sparkReporter.config().setDocumentTitle("Automation Report");
			extent.setSystemInfo("Tester Name", "Keerthi Anand");
			extent.setSystemInfo("Environment", "QA");
			extent.setSystemInfo("Build Number", "v1.192");
			extent.setSystemInfo("Date", "10/03/2026");

		}
		return extent;
	}

}
