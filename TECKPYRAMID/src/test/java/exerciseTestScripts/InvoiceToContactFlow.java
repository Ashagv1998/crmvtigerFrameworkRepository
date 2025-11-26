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

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class InvoiceToContactFlow {
	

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
		Thread.sleep(2000);
		ExcelUtility elib1 = new ExcelUtility();
		String lastname = elib1.getDataFromExcel("contacts", 1, 1)+randomInt;
		System.out.println(lastname);
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		WebElement moreoption1=driver.findElement(By.xpath("//a[text()='More']"));
		Actions a = new Actions(driver);
		a.moveToElement(moreoption1).perform();
		Thread.sleep(2000);
		driver.findElement(By.name("Invoice")).click();
		driver.findElement(By.xpath("//img[@title='Create Invoice...']")).click();
		driver.findElement(By.xpath("(//img[@src='themes/softed/images/select.gif'])[2]")).click();
		/*to switch to child window and search for contact
		 * 
		 */
		wlib.switchToNewTabOnURL(driver,"Vendors&action");
		
		System.out.println(lastname);
		driver.findElement(By.name("search_text")).sendKeys(lastname);
		driver.findElement(By.name("search")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
		Alert ale=driver.switchTo().alert();
		ale.accept();
		wlib.switchToNewTabOnURL(driver,"Invoice&action");
		
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']"));
		

}
}	
