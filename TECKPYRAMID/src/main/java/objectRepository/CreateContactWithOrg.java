package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.webDriverUtility.WebDriverUtility;

public class CreateContactWithOrg {
	
	    WebDriver driver;
	    WebDriverUtility wlib=new WebDriverUtility();
		public  CreateContactWithOrg(WebDriver driver) 
		{
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		@FindBy(xpath="//img[@alt='Create Contact...']")
		private WebElement createContactLink;
		
		@FindBy(name="lastname")
		private WebElement lastNameField;
		
		@FindBy(xpath="(//img[@src=\"themes/softed/images/select.gif\"])[1]")
		private WebElement newOrgIcon;
		
		@FindBy(name="search_text")
		private WebElement searchField;
		
		@FindBy(name="search")
		private WebElement searchBtn;
		
		@FindBy(xpath="//input[@type=\"submit\"]")
		private WebElement saveBtn;
		
		
		public WebElement getCreateContactLink() 
		{
			return createContactLink;
		}

		public WebElement getLastNameField() 
		{
			return lastNameField;
		}

		public WebElement getNewOrgIcon() 
		{
			return newOrgIcon;
			
		}
		
		public WebElement getSearchField() 
		{
			return searchField;
		}
		
		public WebElement getSearchBtn() 
		{
			return searchBtn;
		}
		
		public WebElement getSaveBtn() 
		{
			return saveBtn;
		}
		public void createContactOrg(String lastname,String orgName) {
			
			lastNameField.sendKeys(lastname);
			newOrgIcon.click();
			wlib.switchToNewTabOnURL(driver,"Accounts&action");
			searchField.sendKeys(orgName);
			searchBtn.click();
		}
		public void SwitchBack() 
		{
			wlib.switchToNewTabOnTitle(driver,"Contacts&action");
			saveBtn.click();
		}
		
		
	}


