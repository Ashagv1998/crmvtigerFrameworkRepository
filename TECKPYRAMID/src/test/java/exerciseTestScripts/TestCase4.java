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
import org.openqa.selenium.chrome.ChromeDriver;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class TestCase4 {

	public static void main(String[] args) throws IOException, InterruptedException {
		PropertiesUtility plib = new PropertiesUtility();
		String Browser = plib.getDataFromPropertiesFile("Browser");
		String URL = plib.getDataFromPropertiesFile("url");
		String username = plib.getDataFromPropertiesFile("UN");
		String password = plib.getDataFromPropertiesFile("PWD");
		JavaUtility jlib = new JavaUtility();
		int randomInt=jlib.getRandomNumber(2000); 
		ExcelUtility elib = new ExcelUtility();
		String orgName = elib.getDataFromExcel("organizations", 4, 1)+randomInt;
		String productname=elib.getDataFromExcel("organizations", 1, 4);
		System.out.println("P:"+productname);
		
		WebDriver driver=new ChromeDriver();
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.implicitWait(driver, 20);
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();	
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@name='ownership']")).sendKeys("private");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@href='index.php?module=Products&action=index']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Product...']")).click();
		driver.findElement(By.name("productname")).sendKeys(productname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		driver.findElement(By.xpath("//a[text()='Create Quote']")).click();
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[3]")).click();
		Set<String>set=driver.getWindowHandles();
		Iterator<String>it=set.iterator();
		while(it.hasNext()) 
		{
			String windowID=it.next();
			driver.switchTo().window(windowID);
			String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("Accounts&action")) 
			{
				break;
			}
		}	
		driver.findElement(By.id("search_txt")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@name='search']")).click();
		//driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
		Set<String>set1=driver.getWindowHandles();
		Iterator<String>it1=set1.iterator();
		while(it1.hasNext()) 
		{
			String windowID=it1.next();
			driver.switchTo().window(windowID);
			String actualurl1=driver.getCurrentUrl();
			if(actualurl1.contains("http://49.249.28.218:8888/index")) 
			{
				break;
			}
		
	    }

	}

}
