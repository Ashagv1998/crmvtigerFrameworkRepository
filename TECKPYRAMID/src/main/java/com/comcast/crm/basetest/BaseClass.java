package com.comcast.crm.basetest;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.beust.jcommander.Parameter;
import com.dataBaseUtility.DatabaseUtility;
import com.webDriverUtility.WebDriverUtility;

import objectRepository.HomePage;
import objectRepository.LoginPage;

public class BaseClass {
	public static WebDriver sdriver=null;
	public DatabaseUtility dlib=new DatabaseUtility();
	public PropertiesUtility plib=new PropertiesUtility();
	public ExcelUtility elib=new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public WebDriverUtility wlib=new WebDriverUtility();
	public WebDriver driver=null;
	@BeforeSuite(groups= "Smoke Test")
	public void configBS() 
	{
		System.out.println("connection to DB,Report configuration");
		dlib.getDbConnection("jdbc:mysql://49.249.28.218:3307/Ninza_HRM", "root", "root");
	}
	
	@BeforeClass(groups= {"Smoke Test","Regression Test"})
	public void configBC() throws IOException 
	{
		sdriver=driver;
		System.out.println("Launch the browser");
		String Browser=plib.getDataFromPropertiesFile("Browser");
	 if(Browser.equals("chrome")) 
	{
		driver=new ChromeDriver();
	}
	else if(Browser.equals("Firefox")) 
	{
		driver=new FirefoxDriver();
	}
	else 
	{
		driver=new ChromeDriver();
	}
  }
	//@Parameter({"browser","url"})
	@BeforeMethod(groups= "Smoke Test")
	public void configBM() throws IOException {
	
		System.out.println("Login");
		String URL=plib.getDataFromPropertiesFile("url");
		String username=plib.getDataFromPropertiesFile("UN");
		String password=plib.getDataFromPropertiesFile("PWD");
		LoginPage lp=new LoginPage(driver);
		lp.loginToApp(URL,username,password);
	}
  @AfterMethod(groups= "Smoke Test")
  public void configAM() throws InterruptedException 
  {
	  System.out.println("logout");
	  HomePage hp=new HomePage(driver);
	  hp.logout();
  }
  @AfterClass(groups= "Smoke Test")
  public void configAC() 
  {
	  System.out.println("close the browser");
	  driver.quit();
  }
  @AfterSuite(groups= "Smoke Test")
  public void configAS()
  {
	  System.out.println("close db,Report backup");
	  dlib.closeDbConnection();
  }	  
}
