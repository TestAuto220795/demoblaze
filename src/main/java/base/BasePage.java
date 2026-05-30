package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtility;

public class BasePage {
	
	protected WebDriver driver;
	protected WaitUtility wait;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		wait = new WaitUtility(driver);
	}

}
