package workingWithorganizationModule;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateOrganization {

	public static void main(String[] args) throws IOException {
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
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String headerinfo=driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
		if(headerinfo.contains(orgName)) 
		{
			System.out.println(orgName+ "header verified==pass");
		}
		else 
		{
			System.out.println(orgName+ "header not verified==fail");
		}
		
		
	}

}
