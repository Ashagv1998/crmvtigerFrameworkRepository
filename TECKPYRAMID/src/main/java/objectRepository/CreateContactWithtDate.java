package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreateContactWithtDate {
	
	WebDriver driver;
	public CreateContactWithtDate(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(linkText="Contacts")
	private WebElement contactLink;
	
	@FindBy(xpath="//img[@alt='Create Contact...']")
	private WebElement createContactLink;
	
	@FindBy(name="lastname")
	private WebElement lastNameField;
	
	@FindBy(id="mobile")
	private WebElement mobileTxtField;
	
	@FindBy(name="support_start_date")
	private WebElement support_startdate;
	
	@FindBy(name="support_end_date")
	private WebElement support_enddate;
	
	@FindBy(xpath="//input[@type=\"submit\"]")
	private WebElement saveBtn;
	
	

	public WebElement getCreateContactLink() {
		return createContactLink;
	}
    public WebElement getLastNameField() {
		return lastNameField;
	}

	public WebElement getMobileTxtField() {
		return mobileTxtField;
	}

	public WebElement getSupport_startdate() {
		return support_startdate;
	}

	public WebElement getSupport_enddate() {
		return support_enddate;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public void createcontact(String lastName) 
	{
		lastNameField.sendKeys(lastName);
		saveBtn.click();
	}
	public void createcontact(String lastName,String startDate,String endDate) 
	{
		lastNameField.sendKeys(lastName);
		support_startdate.clear();
		support_startdate.sendKeys(startDate);
		support_enddate.clear();
		support_enddate.sendKeys(endDate);
		saveBtn.click();
	 }

}
