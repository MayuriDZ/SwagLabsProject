package webPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutInfoPage {
	
	
	WebDriver driver;
	
	public CheckoutInfoPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
     	
	@FindBy(id="first-name")
	WebElement firstName;
	
	@FindBy(id="last-name")
	WebElement lastName;
	
	@FindBy(id="postal-code")
	WebElement postalCode;
	
	@FindBy(id="continue")
	WebElement continueBtn;
	
	
	public void enterUserDetails(String fname, String lname, String postcoade)
	{
		firstName.sendKeys(fname);
		lastName.sendKeys(lname);
		postalCode.sendKeys(postcoade);
		continueBtn.click();
	}
}
