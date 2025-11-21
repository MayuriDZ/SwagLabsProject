package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import testsComponent.BaseTest;

public class VerifyLoginWithIncorrectCredentialsFunctionality extends BaseTest{
	
	@Test
	public void VerifyIncorrectCredentialsLogin()
	{
		   landingPageObj.login("standard_user", "secretsauce");
		   String exp = "Epic sadface: Username and password do not match any user in this service";
	 	   String act  = landingPageObj.getError();
	 	   Assert.assertEquals(act, exp);
	 	   System.out.println("Login unsuccessful.");
	}

}
