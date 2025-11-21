package webPageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage {
	
	WebDriver driver;
	
	// constructor
	public LandingPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);				
	}
	
	@FindBy(xpath="//input[@id='user-name']")
	WebElement userName;
	
	@FindBy(xpath="//input[@id='password']")
	WebElement userPassword;
	
	@FindBy(xpath="//input[@id='login-button']") 
	WebElement loginBtn;
	
	@FindBy(xpath="//h3[@data-test='error']")
	WebElement loginerror;
	
	@FindBy(xpath="//div[@class='bm-burger-button']")
	WebElement menu;
	
	@FindBy(id="logout_sidebar_link")
	WebElement logoutBtn;
	
	@FindBy(xpath="//div[@class='login_logo']")
    WebElement loginLogo;
	
	@FindBy(xpath="(//div[@class='inventory_item_name '])[1]")
	WebElement clickItem;
	
	@FindBy(xpath ="//div[@data-test='inventory-item-desc']")
	WebElement itemDetails;
	
	public void login(String uName, String uPassword)
	{
		userName.sendKeys(uName);
		userPassword.sendKeys(uPassword);
		loginBtn.click();
	}
	
	public String getError()
	{
		return loginerror.getText();
	}
    
	public void menuBar() throws InterruptedException
	{
		Thread.sleep(2000);
		menu.click();
		logoutBtn.click();
	}
	
    public String getLogoTxt()
    {
    	return loginLogo.getText();
    }
	
    public void clickItem()
    {
    	clickItem.click();
    }
    
    public String getItemDetails()
    {
    	return itemDetails.getText();
    }
    
    
    
    
	
}
