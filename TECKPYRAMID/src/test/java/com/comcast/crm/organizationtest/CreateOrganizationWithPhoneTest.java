package com.comcast.crm.organizationtest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

import objectRepository.CreateNewOrganizationPage;
import objectRepository.HomePage;
import objectRepository.OrganizationPage;

public class CreateOrganizationWithPhoneTest extends BaseClass{
	@Parameters("region")
	@Test(groups="Regression Test")
	public void createOrganizationTest() throws EncryptedDocumentException, IOException, InterruptedException 
	{
		String orgName=elib.getDataFromExcel("organizations", 4, 1)+jlib.getRandomNumber(1000);
		String phoneNo=elib.getDataFromExcel("organizations", 1, 3);
		HomePage hp = new HomePage(driver);
		hp.getOrgLink().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getCreateNewOrgBtn().click();
		CreateNewOrganizationPage cnop=new CreateNewOrganizationPage(driver);
		cnop.createorgn(orgName,phoneNo);
		
	}

}
