package tests;

import static org.testng.Assert.assertEquals;

import org.testng.annotations.Test;

import testsComponent.BaseTest;

public class VerifyLogoutFunctionality extends BaseTest 

{
   @Test
   public void VerifyLogout() throws InterruptedException
   {
	   landingPageObj.login("standard_user", "secret_sauce");
	   landingPageObj.menuBar();
	   String exp = "Swag Labs";
	   String act = landingPageObj.getLogoTxt();
	   assertEquals(act, exp);
	   System.out.println("Logout Successfully.");
   }
	 	
}
