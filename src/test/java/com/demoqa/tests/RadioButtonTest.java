package com.demoqa.tests;

import static org.testng.Assert.assertEquals;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.demoqa.core.BaseTest;
import com.demoqa.pages.RadioButtonPage;

public class RadioButtonTest extends BaseTest {
	RadioButtonPage radioBtnPage;
	
	@BeforeClass
	public void radioBtnTextInit() {
		radioBtnPage = new RadioButtonPage(getDriver());
		
		System.out.println("Running: " + getClass().getSimpleName()
		        + " | Thread: " + Thread.currentThread().getId());
	}
	
	@Test(priority = 1)
	public void selectYesRadioBtn() {
		String actMsg = radioBtnPage.checkYesRadioBtnMsg();
		Assert.assertEquals(actMsg, "Yes".trim());
	}
	
	@Test(priority = 2)
	public void selectImpressiveRadioBtn() {
		String actMsg = radioBtnPage.checkImpressiveRadioBtnMsg();
		Assert.assertEquals(actMsg, "Impressive".trim());
	}
	
	@Test(priority = 3)
	public void verifyNoRadioBtn() {
		assertEquals(radioBtnPage.checkNoRadioBtnIsEnabled(), false);
	}
	
	@Test(priority = 4, alwaysRun =  true)
	public void closeBrowser() {
		closeDriver();
	}

}
