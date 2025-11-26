package com.comcast.crm.contacttest;

import org.testng.annotations.Test;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;

import objectRepository.CreateContactPage;
import objectRepository.HomePage;

public class CreateContactTest extends BaseClass {
	@Test(groups="smoke Test")
	public void createContactTest() throws EncryptedDocumentException, IOException {
		String lastName = elib.getDataFromExcel("contacts", 1, 1) + jlib.getRandomNumber(3000);
		HomePage hp = new HomePage(driver);
		hp.getContactLink().click();
		CreateContactPage cp = new CreateContactPage(driver);
		cp.getCreateContactLink().click();
		cp.createcontact(lastName);
		String actual_lastname = driver.findElement(By.id("dtlview_Last Name")).getText();
		if (actual_lastname.equals(lastName)) {
			System.out.println(lastName + "information is verified==PASS");
		} else {
			System.out.println(lastName + "information is not verified==FAIL");
		}

	}

}
