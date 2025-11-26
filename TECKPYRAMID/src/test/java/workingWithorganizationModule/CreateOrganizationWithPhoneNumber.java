package workingWithorganizationModule;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrganizationWithPhoneNumber {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\commondata.properties");
		Properties p=new Properties();
		p.load(fis);
		String Browser=p.getProperty("Browser");
		String URL=p.getProperty("url");
		String username=p.getProperty("UN");
		String password=p.getProperty("PWD");
		Random ra=new Random();
		int randomInt=ra.nextInt(2000);
		FileInputStream fis1=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\Vtiger.xlsx");
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet sh=wb.getSheet("organizations");
		Row r=sh.getRow(1);
		String orgName=r.getCell(1).toString()+randomInt;
		//String industry=r.getCell(3).toString();
	    String phoneno=r.getCell(3).getStringCellValue();
	    System.out.println(phoneno);
		wb.close();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgName);
		driver.findElement(By.xpath("//input[@name='ownership']")).sendKeys("private");
		driver.findElement(By.id("phone")).sendKeys(phoneno);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		
		String actualphoneno=driver.findElement(By.id("dtlview_Phone")).getText();
		System.out.println(actualphoneno);
		if(actualphoneno.equals(phoneno))
	    {
	    	System.out.println(actualphoneno + "information is verified==PASS");
	    }
	    else 
	    {
	    	System.out.println(actualphoneno + "information is not verified==FAIL");
	    }

	}

}
