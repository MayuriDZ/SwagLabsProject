package testsComponent;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import webPageObjects.LandingPage;

public class BaseTest {
	
	protected WebDriver driver;
	
	public LandingPage landingPageObj;
	
	public void initializeDriver() throws Exception
	{
		Properties prop = new Properties();
		
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\src\\test\\java\\resources\\Config.properties");
	
	   prop.load(file);
	   
	   String browserName = prop.getProperty("browser");
	   
	   if(browserName.equalsIgnoreCase("chrome"))
	   {
		   driver = new ChromeDriver();
	   }	   
	   else	if(browserName.equalsIgnoreCase("firefox"))	   
	   {
		  driver = new FirefoxDriver();
	   }
	   
	   String appurl = prop.getProperty("url");
	   
	   driver.get(appurl);
	   
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   
	   driver.manage().window().maximize();
	   	
	}
	
	@BeforeMethod
	public void launchApplication() throws Exception
	{
		initializeDriver();
			
		landingPageObj = new LandingPage(driver);
		
	}
	
//	@AfterMethod
//	public void tearDown()
//	{
//		driver.close();
//	}
	
	
	
	
	
	
	
}
