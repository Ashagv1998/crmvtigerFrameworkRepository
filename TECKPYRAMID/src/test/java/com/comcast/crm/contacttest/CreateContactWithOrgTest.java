package com.comcast.crm.contacttest;

import org.testng.annotations.Test;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

import objectRepository.CreateContactPage;
import objectRepository.CreateContactWithOrg;
import objectRepository.CreateNewOrganizationPage;
import objectRepository.HomePage;
import objectRepository.OrganizationPage;

public class CreateContactWithOrgTest extends BaseClass {
	@Test(groups="Regression Test")
	public void createContactWithOrgTest() throws EncryptedDocumentException, IOException, InterruptedException {
		String lastName = elib.getDataFromExcel("contacts", 1, 1) + jlib.getRandomNumber(3000);
		String orgName=elib.getDataFromExcel("organizations", 4, 1)+jlib.getRandomNumber(3000);
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getOrgLink().click();
		op.getCreateNewOrgBtn().click();
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.createorg(orgName);
		Thread.sleep(2000);
		hp.getContactLink().click();
		CreateContactPage cp = new CreateContactPage(driver);
		cp.getCreateContactLink().click();
		CreateContactWithOrg ccp=new CreateContactWithOrg(driver);
		ccp.createContactOrg(lastName, orgName);
		driver.findElement(By.xpath("//a[@href='javascript:window.close();']")).click();
		ccp.SwitchBack();
	 }

}
