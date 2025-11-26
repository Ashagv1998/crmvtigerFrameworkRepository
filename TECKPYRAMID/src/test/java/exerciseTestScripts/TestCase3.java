package exerciseTestScripts;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class TestCase3 {

	public static void main(String[] args) throws IOException {

		PropertiesUtility plib = new PropertiesUtility();
		String Browser = plib.getDataFromPropertiesFile("Browser");
		String URL = plib.getDataFromPropertiesFile("url");
		String username = plib.getDataFromPropertiesFile("UN");
		String password = plib.getDataFromPropertiesFile("PWD");
		JavaUtility jlib = new JavaUtility();
		int randomInt=jlib.getRandomNumber(2000); 
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.implicitWait(driver, 20);
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		ExcelUtility elib = new ExcelUtility();
		String vendorname = elib.getDataFromExcel("Leads", 1, 4)+randomInt;
		WebElement moreoption=driver.findElement(By.xpath("//a[text()='More']"));
		Actions a=new Actions(driver);
		a.moveToElement(moreoption).perform();
	    driver.findElement(By.name("Vendors")).click();
		driver.findElement(By.xpath("//img[@title='Create Vendor...']")).click();
		driver.findElement(By.name("vendorname")).sendKeys(vendorname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String actvendor=driver.findElement(By.xpath("//span[@class='lvtHeaderText']")).getText();
		if(actvendor.contains(vendorname)) 
		{
			System.out.println(vendorname+ "header verified==pass");
		}
		else 
		{
			System.out.println(vendorname+ "header not verified==fail");
		}
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Product...']")).click();
		driver.findElement(By.xpath("//img[@src='themes/softed/images/select.gif']")).click();
		
		Set<String>set=driver.getWindowHandles();
		Iterator<String>it=set.iterator();
		while(it.hasNext()) 
		{
			String windowID=it.next();
			driver.switchTo().window(windowID);
			String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("Vendors&action")) 
			{
				break;
			}
		}
		driver.findElement(By.id("search_txt")).sendKeys(vendorname);
		driver.findElement(By.xpath("//input[@type='button']")).click();
		driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
		driver.quit();
	}


	}


