package com.comcast.crm.organizationtest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

import objectRepository.CreateNewOrganizationPage;
import objectRepository.HomePage;
import objectRepository.OrganizationPage;

public class CreateOrganizationTest extends BaseClass {
	@Parameters("region")
	@Test(groups="SmokeTesting")
	public void createOrganizationTest() throws EncryptedDocumentException, IOException 
	{
		String orgName=elib.getDataFromExcel("organizations", 4, 1)+jlib.getRandomNumber(3000);
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getOrgLink().click();
		op.getCreateNewOrgBtn().click();
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.createorg(orgName);
	}

}
