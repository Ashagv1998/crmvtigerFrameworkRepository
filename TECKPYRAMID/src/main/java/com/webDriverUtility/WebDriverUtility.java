package com.webDriverUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.io.Files;

public class WebDriverUtility {

	/* switch to tab based on URL
	 * 
	 */
	public void switchToNewTabOnURL(WebDriver driver,String partialurl) 
	{
		Set<String>s=driver.getWindowHandles();
		Iterator<String>it=s.iterator();
		{
			while(it.hasNext()) 
			{
				String windowId=it.next();
				driver.switchTo().window(windowId);
				String actualurl=driver.getCurrentUrl();
				if(actualurl.contains(partialurl)) 
				{
					break;
				}
			}
		}
		
	}
	/* Switch to Tab Based on Title
	 */
	public void switchToNewTabOnTitle(WebDriver driver,String partialTitle) 
	{
		Set<String>s=driver.getWindowHandles();
		Iterator<String>it=s.iterator();
		{
			while(it.hasNext()) 
			{
				String windowId=it.next();
				driver.switchTo().window(windowId);
				String actualurl=driver.getCurrentUrl();
				if(actualurl.contains(partialTitle)) 
				{
					break;
				}
			}
		}
		
	}
	/** This is a generic method to access a web application
	 * 
	 * @param driver
	 * @param URL
	 */
	public void accessToApplication(WebDriver driver,String URL)
	{
		driver.get(URL);
	}
	/**This is a generic method to set implicit wait
	 * 
	 * @param driver
	 * @param maxTime
	 */
	public void implicitWait(WebDriver driver,int maxTime) 
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
	}
	
	/**This is a generic method to set Explicit Wait
	 * 
	 */
	public void explicitWait(WebDriver driver, WebElement element,int maxTime) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTime));
		 wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	public void explicitWaitWithJavaScript(WebDriver driver, WebElement element,int maxTime) 
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxTime));
		 wait.until(webDriver -> ((JavascriptExecutor)webDriver).executeScript("return document.readyState").equals("complete"));
	}
	/** This generic method is to maximize the window
	 * 
	 * @param driver
	 */
	public void maximizeWindow(WebDriver driver) 
	{
		driver.manage().window().maximize();
	}
	///////////////////******Handling dropDowns*****////////////////
	/** This generic method to select an option in a dropDowns using the index value of the option
	 * 
	 * @param dropdownEle
	 * @param index
	 */
	public void selectOptionByIndex(WebElement dropdownEle,int index) 
	{
		Select sel=new Select(dropdownEle);
		sel.selectByIndex(index);
	}
	/** This generic method to select an option in a dropDowns using the value attribute of the option
	 * 
	 * @param dropdownEle
	 * @param valueAttribute
	 */
	public void selectOptionByValue(WebElement dropdownEle,String valueAttribute) 
	{
		Select sel=new Select(dropdownEle);
		sel.selectByValue(valueAttribute);
	}
	/** This generic method to select an option in a dropDowns using the visibleText 
	 * of the option
	 * @param dropdownEle
	 * @param VisibleText
	 */
	public void selectOptionByVisibleText(WebElement dropdownEle,String VisibleText ) 
	{
		Select sel=new Select(dropdownEle);
		sel.selectByVisibleText(VisibleText);
	}
	/** This generic method to deSelect an option in a dropDowns using the visible text of the option
	 * 
	 * @param dropdownEle
	 * @param VisibleText
	 */
	public void deselectOptionByVisibleText(WebElement dropdownEle,String VisibleText ) 
	{
		Select sel=new Select(dropdownEle);
		sel.deselectByVisibleText(VisibleText);
	}
	//////////*******HANDLING ALERT*********//////////////
	/**This is a generic method  to accept Alert popUp
	 * 
	 * @param driver
	 */
   public void acceptAlert(WebDriver driver) 
   {
	   driver.switchTo().alert().accept();
   }
   /** This generic method is to dismiss Alert popUp
    * 
    * @param driver
    */
   public void dismissAlert(WebDriver driver) 
   {
	   driver.switchTo().alert().dismiss();
   }
   /** This generic method is to fetch Alert popUp message
    * 
    * @param driver
    * @return
    */
   public String getAlertMessage(WebDriver driver) 
   {
	   String value=driver.switchTo().alert().getText();
	   return value;
   }
   /** This generic method is to send prompt to Alert popUp
    * 
    * @param driver
    * @param data
    */
   public void sendMessageToAlert(WebDriver driver,String data) 
   {
	   driver.switchTo().alert().sendKeys(data);
   }
   /////////////*****HANDLING MOUSE ACTIONS**********//////////
   /** This generic method is to perform mouse Hovering Action on a WebElement
    * 
    * @param driver
    * @param targetEle
    */
   public void mouseHoveringAction(WebDriver driver,WebElement targetEle) 
   {
	   Actions a=new Actions(driver);
	   a.moveToElement(targetEle).perform();
   }
   /** This method is to perform double click operation on WebElement
    * 
    * @param driver
    * @param targetEle
    */
    
   public void doubleClickOperation(WebDriver driver,WebElement targetEle) 
   {
	   Actions a=new Actions(driver);
	   a.doubleClick(targetEle).perform();
   }
   /** This method is to perform click And Hold operation on WebElement
    * 
    * @param driver
    * @param targetEle
    */
   public void clickAndHold(WebDriver driver,WebElement targetEle) 
   {
	   Actions a=new Actions(driver);
	   a.clickAndHold(targetEle).perform();
   }
   /** This method is to perform drag And Drop operation on WebElement
    * 
    * @param driver
    * @param sourceEle
    * @param targetEle
    */
   public void dragAndDrop(WebDriver driver,WebElement sourceEle,WebElement targetEle) 
   {
	   Actions a=new Actions(driver);
	   a.dragAndDrop(sourceEle, targetEle).perform();
   }
   /** This method is to perform Right click operation on WebElement
    *  
    * @param driver
    * @param targetEle
    */
   public void contextClick(WebDriver driver,WebElement targetEle) 
   {
	   Actions a=new Actions(driver);
	   a.contextClick(targetEle).perform();
   }
   
   //////////////*******Taking screenshot of a WebPage********///////////////
   /** This generic method is to capture the screenshot of the webPage
    * 
    * @param driver
    * @param screenshotName
    * @return
    * @throws IOException
    */
   public String captureWebpageScreenshot(WebDriver driver,String screenshotName) throws IOException 
   {
	   TakesScreenshot ts=( TakesScreenshot)driver;
	   File src=ts.getScreenshotAs(OutputType.FILE);
	   File dest=new File(".\\sceenshort\\"+screenshotName+".png");
	   Files.copy(src, dest);
	   return dest.getAbsolutePath();//used for listeners
	}
	

}
