package advanceSeleniumPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class CommandLine_RunTimeParameter {
	@Test
	public void createOrganization() throws EncryptedDocumentException, IOException, InterruptedException 
	{
		String Browser=System.getProperty("browser");
		String URL=System.getProperty("url");
		String UserName=System.getProperty("username");
		String Password=System.getProperty("password");
		Random random=new Random();
		int randomInt=random.nextInt(1000);
		FileInputStream fis=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\Vtiger.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("organizations");
		Row r=sh.getRow(4);
		String orgname=r.getCell(1).toString()+randomInt;
		WebDriver driver=new ChromeDriver();
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(UserName);
		driver.findElement(By.name("user_password")).sendKeys(Password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		driver.findElement(By.xpath("//input[@name='ownership']")).sendKeys("private");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		WebElement admin=driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions a=new Actions(driver);
		a.moveToElement(admin).perform();
		Thread.sleep(2000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement ele=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='index.php?module=Users&action=Logout']")));
		ele.click();
		
		
	}
	

}
