package workingWithContactModule;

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
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactWithOrganization {

	public static void main(String[] args) throws IOException, InterruptedException {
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
		Row r=sh.getRow(4);
		String orgName=r.getCell(1).toString()+randomInt;
		Sheet sh1=wb.getSheet("contacts");
		Row r1=sh1.getRow(1);
		String lastname=r1.getCell(1).getStringCellValue();
		Row r2=sh1.getRow(4);
		String department=r2.getCell(5).getStringCellValue();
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
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		driver.findElement(By.name("department")).sendKeys(department);
		
		driver.findElement(By.xpath("//input[@name='account_name']/following-sibling::img")).click();
		Set<String>set=driver.getWindowHandles();
		Iterator<String>it=set.iterator();
		while(it.hasNext()) 
		{
			String windowID=it.next();
			driver.switchTo().window(windowID);
			String actualurl=driver.getCurrentUrl();
			if(actualurl.contains("module=Accounts")) 
			{
				break;
			}
		}
		driver.findElement(By.name("search_text")).sendKeys(orgName);	
		driver.findElement(By.name("search")).click();
		driver.findElement(By.xpath("//a[text()='"+orgName+"']")).click();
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
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String actualorgname=driver.findElement(By.id("mouseArea_Organization Name")).getText();
		if(actualorgname.trim().contains(orgName)) 
		{
			System.out.println(orgName+ "header verified==pass");
		}
		else 
		{
			System.out.println(orgName+ "header not verified==fail");
		}
		
	}
}