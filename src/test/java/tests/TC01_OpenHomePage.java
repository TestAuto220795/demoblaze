package tests;

import org.testng.annotations.Test;

import base.BaseTest;
import pages.HomePage;

public class TC01_OpenHomePage extends BaseTest {
	
	@Test
	public void verifyLoginLink() {
		
		HomePage hp = new HomePage(driver);
		hp.clickLogin();
	
		
	}
	

}
