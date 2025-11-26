package advanceSeleniumPractice;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.FileUtility.ExcelUtility;

public class GetDataFromExcelForProduct {
	@Test(dataProvider="getData")
	public void getDataFromExcelForProduct(String brandName,String productName) {

	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://www.amazon.in/");
	driver.findElement(By.xpath("//button[text()='Continue shopping']")).click();
	// TO SEARCH FOR THE PRODUCT
	
	driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandName,Keys.ENTER);
	String price=driver.findElement(By.xpath("//span[text()='"+productName+"']")).getText();
	System.out.println(price);
	}
	//capture product information
	@DataProvider
	
	public Object[][] getData() throws Throwable, IOException 
	{
		ExcelUtility elib=new ExcelUtility();
		int rowCount=elib.getRowCount("products");
		Object[][] objArr=new Object[rowCount][2];
		for(int i=0;i<rowCount;i++) {
		objArr[0][0]=elib.getDataFromExcel("products",i+1,1);
		objArr[0][1]=elib.getDataFromExcel("products",i+1,2);
		
	}
		return objArr;
		
  }
	
	
}

