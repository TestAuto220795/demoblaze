package utils;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import config.Config;
import config.DriverFactory;

public class ScreenShotUtility {
	
	public static String takeScreenshot(String testName) {
		
		File src = ((TakesScreenshot)DriverFactory.getDriver()).getScreenshotAs(OutputType.FILE);
		
		String path = Config.SCREENSHOTS_FOLDER + testName + Config.timeStamp + ".png";
		
		try {
			FileUtils.copyFile(src, new File(path));
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return path;
	}

}
