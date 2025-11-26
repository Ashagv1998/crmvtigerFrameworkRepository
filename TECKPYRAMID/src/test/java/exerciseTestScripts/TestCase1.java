package exerciseTestScripts;

import java.io.FileInputStream;
import java.io.IOException;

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

public class TestCase1 {

	public static void main(String[] args) throws IOException {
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
		driver.findElement(By.xpath("//a[@href='index.php?module=Leads&action=index']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Lead...']")).click();
		ExcelUtility elib = new ExcelUtility();
		String lastname = elib.getDataFromExcel("Leads", 1, 2);
		String company = elib.getDataFromExcel("Leads", 1, 3);
		String vendorname = elib.getDataFromExcel("Leads", 1, 4);
		
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.name("company")).sendKeys(company);
		driver.findElement(By.xpath("(//input[@type='radio'])[2]")).click();
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String actleadsname = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if (actleadsname.contains(lastname)) {
			System.out.println(lastname + "header verified==pass");
		} else {
			System.out.println(lastname + "header not verified==fail");
		}
		WebElement moreoption = driver.findElement(By.xpath("//a[text()='More']"));
		Actions a = new Actions(driver);
		a.moveToElement(moreoption).perform();
		driver.findElement(By.name("Vendors")).click();
		driver.findElement(By.xpath("//img[@title='Create Vendor...']")).click();
		driver.findElement(By.name("vendorname")).sendKeys(vendorname);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String actvendor = driver.findElement(By.xpath("//span[@class='lvtHeaderText']")).getText();
		if (actvendor.contains(vendorname)) {
			System.out.println(vendorname + "header verified==pass");
		} else {
			System.out.println(vendorname + "header not verified==fail");
		}

	}

}
