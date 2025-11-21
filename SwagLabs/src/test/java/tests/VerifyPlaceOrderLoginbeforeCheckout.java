package tests;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import abstractCompoments.AbstractComponentsClass;
import testsComponent.BaseTest;
import webPageObjects.CartPage;
import webPageObjects.CheckoutInfoPage;
import webPageObjects.CheckoutOverviewPage;
import webPageObjects.ProductPage;

public class VerifyPlaceOrderLoginbeforeCheckout extends BaseTest {
	@Test
	public void verifyCheckoutFunctionality() throws InterruptedException, IOException 
	{
		landingPageObj.login("standard_user", "secret_sauce");
		
		ProductPage pc = new ProductPage(driver);
		
		pc.clickaddToCartBtn();
		
		pc.clickCartLink();
		
		CartPage cp = new CartPage(driver);
		
		cp.clickCheckoutbtn();
		
		CheckoutInfoPage cip = new CheckoutInfoPage(driver);
		
		cip.enterUserDetails("Neha", "verma", "ANX123");
		
		CheckoutOverviewPage cop = new CheckoutOverviewPage(driver);
		
		AbstractComponentsClass ab = new AbstractComponentsClass(driver); 
		
		ab.scrollToElement(driver.findElement(By.xpath("//button[@id='finish']")));
		
		cop.clickfinish();
		
		String exp ="Thank you for your order!";
		
		String act = pc.getThankYou();
		
		Assert.assertEquals(act, exp);
		
		System.out.println("Order placed successfully.");
		
        ab.captureScreenshot();
	}

}
