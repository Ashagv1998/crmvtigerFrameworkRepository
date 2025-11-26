package exerciseTestScripts;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.FileUtility.ExcelUtility;
import com.FileUtility.PropertiesUtility;
import com.JavaUtility.JavaUtility;
import com.webDriverUtility.WebDriverUtility;

import objectRepository.CreateNewOrganizationPage;
import objectRepository.HomePage;
import objectRepository.LoginPage;
import objectRepository.OrganizationInfoPage;
import objectRepository.OrganizationPage;

public class CreateOrganizationTest {
    @Test
	public void createOrg() throws IOException, InterruptedException{
		PropertiesUtility plib = new PropertiesUtility();
		String Browser = plib.getDataFromPropertiesFile("Browser");
		String URL = plib.getDataFromPropertiesFile("url");
		String username = plib.getDataFromPropertiesFile("UN");
		String password = plib.getDataFromPropertiesFile("PWD");
		JavaUtility jlib = new JavaUtility();
		int randomInt=jlib.getRandomNumber(3000); 
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		WebDriverUtility wlib = new WebDriverUtility();
		wlib.implicitWait(driver, 20);
		driver.get(URL);
		ExcelUtility elib=new ExcelUtility();
		String orgName=elib.getDataFromExcel("organizations",4,1)+randomInt;
		String industry=elib.getDataFromExcel("organizations",4,3);
		LoginPage lp=new LoginPage(driver);
		lp.loginToApp("admin","admin");
		HomePage hp=new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage cnp=new OrganizationPage(driver);
		cnp.getCreateNewOrgBtn().click();
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		//cnop.createorg(orgName);
		cnop.createorg(orgName,industry);
		OrganizationInfoPage oip=new OrganizationInfoPage(driver);
		String actorgName=oip.getHeaderMsg().getText();
		if(actorgName.contains(orgName)) 
		{
			System.out.println(orgName+"name is verified==PASS");
		}
		else
		{
			System.out.println(orgName+"name is not verified==FAIL");
			
		}
		hp.logout();
		driver.quit();

	}

}
