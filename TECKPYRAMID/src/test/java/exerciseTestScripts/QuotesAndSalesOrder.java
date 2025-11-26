package exerciseTestScripts;

import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class QuotesAndSalesOrder {

	public static void main(String[] args) throws IOException, InterruptedException {
		PropertiesUtility plib = new PropertiesUtility();
		String Browser = plib.getDataFromPropertiesFile("Browser");
		String URL = plib.getDataFromPropertiesFile("url");
		String username = plib.getDataFromPropertiesFile("UN");
		String password = plib.getDataFromPropertiesFile("PWD");
		JavaUtility jlib = new JavaUtility();
		int randomInt=jlib.getRandomNumber(2000); 
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.implicitWait(driver, 20);
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		WebElement moreoption = driver.findElement(By.xpath("//a[text()='More']"));
		ExcelUtility elib1 = new ExcelUtility();
		String orgName = elib1.getDataFromExcel("organizations", 4, 1)+randomInt;
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@name='ownership']")).sendKeys("private");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		WebElement moreoption1=driver.findElement(By.xpath("//a[text()='More']"));
		Actions a = new Actions(driver);
		a.moveToElement(moreoption1).perform();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@name='Quotes']")).click();
		driver.findElement(By.xpath("//img[@src='themes/softed/images/btnL3Add.gif']")).click();
		ExcelUtility elib = new ExcelUtility();
		String subject = elib.getDataFromExcel("quotes", 1, 1);
		String billingAddress = elib.getDataFromExcel("quotes", 1, 2);
		String shippingAddress = elib.getDataFromExcel("quotes", 1,3);
		driver.findElement(By.xpath("//input[@name='subject']")).sendKeys(subject);
		driver.findElement(By.name("bill_street")).sendKeys(billingAddress);
		driver.findElement(By.name("ship_street")).sendKeys(shippingAddress);
		WebElement quotestage=driver.findElement(By.name("quotestage"));
		Select sel=new Select(quotestage);
		sel.selectByValue("Created");
		driver.findElement(By.xpath("(//input[@name='assigntype'])[2]")).click();
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[3]")).click();
		wlib.switchToNewTabOnURL(driver,"Vendors&action");
		driver.findElement(By.name("search_text")).sendKeys(orgName);
		driver.findElement(By.name("search")).click();
		Alert ale=driver.switchTo().alert();
		ale.accept();
		driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
		
		

	}

}
