package advanceSeleniumPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCaseLogin {
	public static void main(String[] args) throws IOException, InterruptedException {
		FileInputStream fis=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\commondata.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		String Browser=pobj.getProperty("Browser");
		String Url=pobj.getProperty("url");
		String username=pobj.getProperty("UN");
		String password=pobj.getProperty("PWD");
		WebDriver driver=new ChromeDriver();
		driver.get(Url);
		driver.findElement(By.name("user_name")).sendKeys(username);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@id='submitButton']")).click();
		driver.manage().window().maximize();
		driver.findElement(By.xpath("(//a[text()='Organizations'])[1]")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys("JICE20");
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
