package tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import testsComponent.BaseTest;


public class VerifySuccessfullLogin extends BaseTest {

	
	@Test
	public void verifyLoginsuccessfully()
	{
	   landingPageObj.login("standard_user", "secret_sauce");
	   String exp = "https://www.saucedemo.com/inventory.html";
 	   String act  = driver.getCurrentUrl();
 	   Assert.assertEquals(act, exp);
 	   System.out.println("Login Successfully.");
	}

}
