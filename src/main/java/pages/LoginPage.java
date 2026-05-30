package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class LoginPage extends BasePage{

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(id = "loginusername")
	private WebElement user_txt;
	
	@FindBy(id = "loginpassword")
	private WebElement pass_txt;
	
	@FindBy(xpath = "//button[contains(text(), 'Log in')]")
	private WebElement login_btn;
	
	
	public HomePage logintoApp(String username, String password) {
		user_txt.sendKeys(username);
		pass_txt.sendKeys(password);
		
		login_btn.click();
		
		return new HomePage(driver);
		
	}
	

}
