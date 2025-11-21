package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import testsComponent.BaseTest;
import webPageObjects.ProductPage;

public class VerifyAddProductCartFunctionality extends BaseTest
{
	@Test
	public void VerifyAddToCartFunctionality()
	{
		landingPageObj.login("standard_user", "secret_sauce");
		ProductPage pc = new ProductPage(driver);
		pc.clickaddToCartBtn();
		
		// verify items in cart
		String exp = "2";
		String act = pc.viewItemInCart();
		Assert.assertEquals(act, exp);
		System.out.println("Item added successfully in cart.");
		
		
	}
}
