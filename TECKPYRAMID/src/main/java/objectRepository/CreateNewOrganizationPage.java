package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CreateNewOrganizationPage {
	
	WebDriver driver;
	public CreateNewOrganizationPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(name="accountname")
	private WebElement orgnameTxt;
	
	@FindBy(name="phone")
	private WebElement phoneTxt;
	
	@FindBy(name="industry")
	private WebElement industrydropdown;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveBtn;
	
	public WebElement getOrgnameTxt() 
	{
		return orgnameTxt;
	}
	public WebElement getPhoneTxt() 
	{
		return phoneTxt;
	}
	public WebElement getIndustrydropdown() 
	{
		return industrydropdown;
	}
	public WebElement getSaveBtn() 
	{
		return saveBtn;
	}
	public void createorg(String orgName) 
	{
		orgnameTxt.sendKeys(orgName);
		saveBtn.click();
	}
	public void createorg(String orgName,String industry) 
	{
		orgnameTxt.sendKeys(orgName);
		Select sel=new Select(industrydropdown);
		sel.selectByVisibleText(industry);
		saveBtn.click();
	}
	public void createorgn(String orgName,String phoneNo) 
	{
		orgnameTxt.sendKeys(orgName);
		phoneTxt.sendKeys(phoneNo);
		saveBtn.click();
	}	

}
