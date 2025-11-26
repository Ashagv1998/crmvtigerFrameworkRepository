package exerciseTestScripts;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

public class CampaignToProductsModule {
	@FindBy(name="user_name")
	private WebElement username;
	
	@FindBy(name="user_password")
	private WebElement password;
	
	@FindBy(xpath="//input[@id='submitButton']")
	private WebElement logiBtn;
	public static void main(String[] args) throws IOException, InterruptedException {

		PropertiesUtility plib = new PropertiesUtility();
		String Browser = plib.getDataFromPropertiesFile("Browser");
		String URL = plib.getDataFromPropertiesFile("url");
		String username = plib.getDataFromPropertiesFile("UN");
		String password = plib.getDataFromPropertiesFile("PWD");
		JavaUtility jlib = new JavaUtility();
		int randomInt=jlib.getRandomNumber(2000); 
		WebDriver driver = new ChromeDriver();
		ExcelUtility elib = new ExcelUtility();
		String campaignname = elib.getDataFromExcel("quotes", 4, 1)+randomInt;
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.implicitWait(driver, 20);
		driver.get(URL);
		driver.manage().window().maximize();
		CampaignToProductsModule cp=PageFactory.initElements(driver, CampaignToProductsModule.class);
		cp.username.sendKeys(username);
		cp.password.sendKeys(password);
		cp.logiBtn.click();
		driver.findElement(By.xpath("//a[text()='Products']")).click();
		driver.findElement(By.xpath("//img[@alt='Create Product...']")).click();
		String product=elib.getDataFromExcel("organizations",1,4);
		driver.findElement(By.name("productname")).sendKeys(product);
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		WebElement moreoption1=driver.findElement(By.xpath("//a[text()='More']"));
		Actions a = new Actions(driver);
		a.moveToElement(moreoption1).perform();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Campaigns")).click();
		driver.findElement(By.xpath("//img[@alt='Create Campaign...']")).click();
		driver.findElement(By.name("campaignname")).sendKeys(campaignname);
		driver.findElement(By.xpath("//img[@src='themes/softed/images/select.gif']")).click();	
		wlib.switchToNewTabOnURL(driver,"Products&action");
		driver.findElement(By.id("search_txt")).sendKeys(product);
		driver.findElement(By.xpath("//input[@type='button']")).click();
		//Thread.sleep(2000);
		driver.findElement(By.xpath("(//a[@href='javascript:window.close();'])[1]")).click();
		wlib.switchToNewTabOnURL(driver,"Campaigns&action");
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
	}
}
