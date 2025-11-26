package workingWithContactModule;

import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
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

public class CreateContactWithSupportDate {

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
		Sheet sh=wb.getSheet("contacts");
		Row r=sh.getRow(4);
		Row r1=sh.getRow(1);
		String lastname=r1.getCell(1).getStringCellValue();
		String supportstartdate=r.getCell(3).getStringCellValue();
		String supportenddate=r.getCell(4).getStringCellValue();
		
	    System.out.println(supportstartdate);
		wb.close();
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(URL);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Contacts']")).click();
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		Date dateobj=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("YYYY-MM-dd");
		String startDate=sdf.format(dateobj);
		Calendar cal=sdf.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String endDate=sdf.format(cal.getTime());
		driver.findElement(By.name("support_start_date")).clear();
		driver.findElement(By.name("support_start_date")).sendKeys(startDate);
		WebElement endDateele=driver.findElement(By.name("support_end_date"));
		endDateele.clear();
		endDateele.sendKeys(endDate);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		String actualStartDate=driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if(actualStartDate.equals(startDate)) 
		{
			System.out.println(startDate +"information is verified==PASS");
		}
		else 
		{
			System.out.println(startDate +"information is not verified==FAIL");

		}
		String actualEndDate=driver.findElement(By.id("dtlview_Support End Date")).getText();
		if(actualEndDate.equals(endDate)) 
		{
			System.out.println(endDate +"information is verified==PASS");
		}
		else 
		{
			System.out.println(endDate +"information is not verified==FAIL");

		}
	}

}
