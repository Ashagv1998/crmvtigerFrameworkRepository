package advanceSeleniumPractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class GetProductInfotrmationTest {
	@Test(dataProvider="getData")
	public void getProductInfotrmationTest(String brandName,String productName) 
	{
		
		
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
		// TO SEARCH FOR THE PRODUCT
		
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
		String price=driver.findElement(By.xpath("//span[text()='"+productName+"']")).getText();
		System.out.println(price);
		//capture product information
		
	}
		//TO CAPTURE PRODUCT INFORMATION
		@DataProvider
		public Object[][] getData()
		{
			Object[][] objArr=new Object[3][2];
			objArr[0][0]="iphone";
			objArr[0][1]="Apple iPhone 15 (128 GB) - Pink";
			objArr[1][0]="iphone";
			objArr[1][1]="Apple iPhone 14 (256 GB) - Starlight";
			objArr[2][0]="iphone";
			objArr[2][1]="Apple iPhone 15 (128 GB) - Blue";
			return objArr;
		}
		
	}


