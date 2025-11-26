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
import org.openqa.selenium.support.ui.Select;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class TestCase2 {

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
		FileInputStream fis1=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\Vtiger.xlsx");
		ExcelUtility elib = new ExcelUtility();
		String opportunityname=elib.getDataFromExcel("Leads", 1, 5);
		ExcelUtility elib1 = new ExcelUtility();
		String lastname = elib1.getDataFromExcel("contacts", 1, 1);
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String contact=driver.findElement(By.xpath("//span[@id='dtlview_Last Name']")).getText();
		//String opportunityname=elib.getDataFromExcel("Leads", 1, 5);
		driver.findElement(By.xpath("//td[@class='tabUnSelected']/a[text()='Opportunities']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Opportunity...']")).click();
		driver.findElement(By.xpath("//input[@name='potentialname']")).sendKeys(opportunityname);
		WebElement contactdropdown=driver.findElement(By.xpath("//select[@id='related_to_type']"));
		Select sel=new Select(contactdropdown);
		sel.selectByValue("Contacts");
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[1]")).click();
		Set<String>set1=driver.getWindowHandles();
		Iterator<String>it1=set1.iterator();
		while(it1.hasNext()) 
		{
			String windowID=it1.next();
			driver.switchTo().window(windowID);
			String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("Contacts&action")) 
			{
				break;
			}
		
	    }
		
		driver.findElement(By.xpath("//input[@name='search_text']")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@name='search']")).click();
		driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
		driver.quit();

	}

}
