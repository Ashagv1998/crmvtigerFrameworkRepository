package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.webDriverUtility.WebDriverUtility;

public class LoginPage extends WebDriverUtility{
	WebDriver driver;
	public LoginPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(name="user_name")
	private WebElement usernameEdt;
	
	@FindBy(name="user_password")
	private WebElement passwordEdt ;
	
	@FindBy(id="submitButton")
	private WebElement loginBtn;
	

	public WebElement getUsername() 
	{
		return usernameEdt;
	}

	public WebElement getPassword()
	{
		return passwordEdt;
	}

	public WebElement getLoginBtn() 
	{
		return loginBtn;
	}
	/* TO PROVIDE ACTION
	 * 
	 */
	
	public void loginToApp(String username,String password) 
	{
		implicitWait(driver,20);
		driver.manage().window().maximize();
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginBtn.click();
	}
	public void loginToApp(String url,String username,String password) 
	{
		implicitWait(driver,20);
		driver.get(url);
		driver.manage().window().maximize();
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginBtn.click();
	}
}
