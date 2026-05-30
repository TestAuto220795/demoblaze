package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import base.BasePage;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	
	@FindBy(id = "login2") 
	private WebElement loginLink;
	
	public LoginPage clickLogin() {
		
		wait.waitForElementToBeClickable(loginLink);

		loginLink.click();
		
		return new LoginPage(driver);
	}
	
	
	

}
