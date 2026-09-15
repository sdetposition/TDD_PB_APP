package com.demoqa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RadioButtonPage {
	WebDriver driver;

	public static String yesRadioBtn_Xpath = "//*[@id='yesRadio']";
	public static String impressiveRadioBtn_Xpath = "//*[@id='impressiveRadio']";
	public static String noRadioBtn_Xpath = "//*[@id='noRadio']";
	
	public static String radioBtnMsg_Xpath = "(//*[@class='container-fluid']/parent::div)/p/span";
	
	By yesRadioBtn = By.xpath(yesRadioBtn_Xpath);
	By noRadioBtn = By.xpath(noRadioBtn_Xpath);
	By impressiveRadioBtn = By.xpath(impressiveRadioBtn_Xpath);
	By radioBtnMsg = By.xpath(radioBtnMsg_Xpath);

	public RadioButtonPage(WebDriver driver) {
		this.driver = driver;
		driver.get("https://demoqa.com/radio-button");
	}

	public WebElement yesRadioBtnFeild() {
		return driver.findElement(yesRadioBtn);
	}

	public WebElement impressiveRadioBtnFeild() {
		return driver.findElement(impressiveRadioBtn);
	}

	public WebElement noRadioBtnFeild() {
		return driver.findElement(noRadioBtn);
	}
	
	public boolean checkYesRadioBtn() {
		return yesRadioBtnFeild().isDisplayed();
	}
	
	public boolean checkImpressiveRadioBtn() {
		return impressiveRadioBtnFeild().isDisplayed();
	}
	
	public boolean checkNoRadioBtn() {
		return noRadioBtnFeild().isDisplayed();
	}
	
	public boolean checkYesRadioBtnIsEnabled() {
		return yesRadioBtnFeild().isEnabled();
	}
	
	public boolean checkImpressiveRadioBtnIsEnabled() {
		return impressiveRadioBtnFeild().isEnabled();
	}
	
	public boolean checkNoRadioBtnIsEnabled() {
		return noRadioBtnFeild().isEnabled();
	}
	
	public String getRadioBtnMsg() {
		return driver.findElement(radioBtnMsg).getText();
	}
	
	public String checkYesRadioBtnMsg() {
		yesRadioBtnFeild().click();
		return getRadioBtnMsg();		
	}
	
	public String checkImpressiveRadioBtnMsg() {
		impressiveRadioBtnFeild().click();
		return getRadioBtnMsg();		
	}


}
