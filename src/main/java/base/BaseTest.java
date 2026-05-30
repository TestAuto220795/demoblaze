package base;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;


import config.Config;
import config.DriverFactory;

import utils.LoggerUtility;

public class BaseTest {
	public static WebDriver driver;
	
	
	private static final Logger log = LoggerUtility.getLogger(BaseTest.class);
	
	@BeforeSuite
	public void setUpLogging() {
		Config.initFolders();
		log.info("Logging initialized");
	}
		
	
	
	@BeforeMethod(alwaysRun = true)
	public void setUp() {
		DriverFactory.initDriver();
		driver = DriverFactory.getDriver();
		driver.get(Config.BASE_URL);
		log.info("Browser Launched");
	}
	
	
	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		DriverFactory.quitDriver();
	}

}
