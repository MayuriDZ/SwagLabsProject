package webPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {
		
	WebDriver driver;
	
	public ProductPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-backpack']")
	WebElement addToCartBtnFirstItem;
	
	@FindBy(xpath="//button[@id='add-to-cart-sauce-labs-bike-light']")
	WebElement addToCartBtnSecondItem;
	
	@FindBy(xpath="//span[text()='2']")
	WebElement itemCount;
	
	@FindBy(xpath="//a[@class='shopping_cart_link']")
	WebElement cart;
	

	
	@FindBy(xpath="//h2[text()='Thank you for your order!']")
	WebElement thankYortxt;
	
	
	public void clickaddToCartBtn()
	{
		addToCartBtnFirstItem.click();
		addToCartBtnSecondItem.click();
	}
	
	public String viewItemInCart()
	{
		return itemCount.getText();
		
	}
    
	public void clickCartLink()
	{
		cart.click();
	}	
	
	public String getThankYou()
	{
		return thankYortxt.getText();
	}
	

}
