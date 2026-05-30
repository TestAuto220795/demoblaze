package tests;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import config.Config;
import pages.HomePage;
import pages.LoginPage;

public class TC02_VerifyValidLogin extends BaseTest{
	
	@Test
	public void verifyUserLogin() throws InterruptedException {
		HomePage hp = new HomePage(driver);
		LoginPage lp = hp.clickLogin();
		
		lp.logintoApp(Config.username, Config.password);
		Thread.sleep(5000);
		
		System.out.print(driver.getTitle());
	}
	
	public void verifyLoginSuccess() {
		WebElement welcome = driver.findElement(By.id("nameofuser"));
		if(welcome.isDisplayed()) {
			Assert.assertTrue(true);
		} else {
			Assert.assertTrue(false);
		}
	}
	

}
