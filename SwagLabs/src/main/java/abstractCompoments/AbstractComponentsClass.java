package abstractCompoments;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AbstractComponentsClass {

	WebDriver driver;
	
	public AbstractComponentsClass(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void scrollToElement(WebElement element) throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		js.executeScript("arguments[0].scrollIntoView();", element);
		
	    Thread.sleep(2000);
	}
	
	// capture screenshot
	public void captureScreenshot() throws IOException
	{
		File srcFile =((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	    FileUtils.copyFile(srcFile, new File(System.getProperty("user.dir")+"//screenshots//OrderPlaced.jpg")); 
	}
}














