package com.demoqa.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demoqa.core.BaseTest;
import com.demoqa.pages.TextBoxPage;


public class TextBoxTest extends BaseTest {
	
	public TextBoxPage textBoxPage; 
	
	@BeforeClass
	public void TextBoxTextSetUp() {
		textBoxPage = new TextBoxPage(getDriver());
		
		System.out.println("Running: " + getClass().getSimpleName()
		        + " | Thread: " + Thread.currentThread().getId());
	}

	@Test(priority = 1)
	public void verifyFullNameField() {		
		Assert.assertEquals(textBoxPage.checkFullNameField(), true);
	}

	@Test(priority = 2)
	public void verifyEmailField() {
		Assert.assertEquals(textBoxPage.checkEmailField(), true);
	}

	@Test(priority = 3)
	public void verifyCurrentAddressField() {
		Assert.assertEquals(textBoxPage.checkCurrentAddressField(), true);
	}

	@Test(priority = 4)
	public void verifyPermanentAddressField() {
		Assert.assertEquals(textBoxPage.checkPermanentAddressField(), true);
	}
	
	@Test(priority = 5)
	public void verifySubmitBtnField() {
		Assert.assertEquals(textBoxPage.checkSubmitBtn(), true);
	}

	@Test(priority = 6)
	public void verifySubmittedData() {		
		textBoxPage.enterFields();
		textBoxPage.validateSubmitMsg();
	}
	
	@Test(priority = 7, alwaysRun = true)
	public void closeBrowser() {
		closeDriver();
	}

}
