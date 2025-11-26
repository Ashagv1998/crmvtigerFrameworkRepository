package com.comcast.crm.contacttest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

import objectRepository.CreateContactWithtDate;
import objectRepository.HomePage;

public class CreateContactWithSupportDate extends BaseClass {
	@Test(groups="Regression Test")
	public void CreateContactWithSupportDate() throws EncryptedDocumentException, IOException, InterruptedException {
		String lastName = elib.getDataFromExcel("contacts", 1, 1) + jlib.getRandomNumber(3000);
		String startDate=jlib.getSystemDate();
		String endDate=jlib.getRequiredDate(30);
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();
		CreateContactWithtDate ccd = new CreateContactWithtDate(driver);
		ccd.getCreateContactLink().click();
		ccd.createcontact(lastName, startDate, endDate);
		String actualStartDate=driver.findElement(By.id("dtlview_Support Start Date")).getText();
		if(actualStartDate.equals(startDate)) 
		{
			System.out.println(startDate +"information is verified==PASS");
		}
		else 
		{
			System.out.println(startDate +"information is not verified==FAIL");

		}
		String actualEndDate=driver.findElement(By.id("dtlview_Support End Date")).getText();
		if(actualEndDate.equals(endDate)) 
		{
			System.out.println(endDate +"information is verified==PASS");
		}
		else 
		{
			System.out.println(endDate +"information is not verified==FAIL");

		}
		
		
	}	

}
