package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import testsComponent.BaseTest;

public class VerifyAllProductsandProductDetailPage extends BaseTest 
{
  
	@Test
	public void VerifyAllProducts()
	{
		landingPageObj.login("standard_user", "secret_sauce");
		landingPageObj.clickItem();
		String exp = "carry.allTheThings() with the sleek, streamlined Sly Pack that melds uncompromising style with unequaled laptop and tablet protection.";   	
		String act = landingPageObj.getItemDetails();
		Assert.assertEquals(exp, act);
	    System.out.println("Verify  item detail is visible.");
	}
	
}
