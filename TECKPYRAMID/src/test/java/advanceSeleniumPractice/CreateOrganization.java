package advanceSeleniumPractice;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class CreateOrganization  {
	@Test
	public void createOrgtest() throws FileNotFoundException, IOException, ParseException 
	{
		JSONParser parser=new JSONParser();
		Object obj=parser.parse(new FileReader("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\JSON.txt"));
		JSONObject map=(JSONObject)obj;
		String URL=map.get("url").toString();
		String browser=map.get("browser").toString();
		String username=map.get("UN").toString();
		String password=map.get("PWD").toString();
		Random ra=new Random();
		int randomInt=ra.nextInt(1000);
		FileInputStream fis=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\Vtiger.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("organizations");
		Row r1=sh.getRow(4);
		String orgname=r1.getCell(1).toString()+randomInt;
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
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		driver.findElement(By.xpath("//input[@name='ownership']")).sendKeys("private");
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		WebElement admin=driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
		Actions a=new Actions(driver);
		a.moveToElement(admin).perform();
		//Thread.sleep(2000);
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		WebElement ele=wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@href='index.php?module=Users&action=Logout']")));
		ele.click();
		
		
	}

}
