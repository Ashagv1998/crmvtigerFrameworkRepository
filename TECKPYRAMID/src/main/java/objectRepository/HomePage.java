package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.webDriverUtility.WebDriverUtility;

public class HomePage {
	WebDriverUtility wlib=new WebDriverUtility(); 
	WebDriver driver;
	public HomePage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(linkText="Organizations")
	private WebElement orgLink;
	
	@FindBy(linkText="Contacts")
	private WebElement contactLink;
	
	@FindBy(linkText="Campaigns")
	private WebElement campaignLink;
	
	@FindBy(linkText="More")
	private WebElement moreLink;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement adminImg;
	
	@FindBy(xpath="//a[text()='Sign Out']")
	private WebElement signOutLnk;
	

	public WebElement getOrgLink() 
	{
		return orgLink;
	}

	public WebElement getContactLink() 
	{
		return contactLink;
	}

	public WebElement getCampaignLink()
	{
		return campaignLink;
	}

	public WebElement getMoreLink() 
	{
		return moreLink;
	}

	public WebElement getAdminImg() 
	{
		return adminImg;
	}

	public WebElement getSignOutLnk()
	{
		return signOutLnk;
	}

	@FindBy(xpath="//input[@name='Duplicate']")
	 private WebElement duplicateBtn;

	public WebElement getDuplicateBtn()
	{
		return duplicateBtn;
	}
	public void logout() throws InterruptedException 
	{
		wlib.explicitWait(driver, duplicateBtn, 20);
		//Thread.sleep(2000);
		adminImg.click();
		
		/*Actions a=new Actions(driver);
		//a.moveToElement(adminImg).perform();
	    //wlib.explicitWait(driver, signOutLnk, 30);*/
		signOutLnk.click();
		
	}
}
