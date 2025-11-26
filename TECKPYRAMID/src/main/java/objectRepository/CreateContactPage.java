package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactPage {
	WebDriver driver;
	public CreateContactPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement createContactLink;
	
	@FindBy(name="lastname")
	private WebElement lastNameField;
	
	@FindBy(id="mobile")
	private WebElement mobileTxtField;
	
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

	public WebElement getMobileTxtField()
	{
		return mobileTxtField;
	}

	public WebElement getSaveBtn() 
	{
		return saveBtn;
	}

	public void createcontact(String lastName) 
	{
		lastNameField.sendKeys(lastName);
		saveBtn.click();
	}
	
	public void createcontact(String lastName,String mobileNo) 
	{
		lastNameField.sendKeys(lastName);
		mobileTxtField.sendKeys(mobileNo);
		saveBtn.click();
	}
	
	
	
}
