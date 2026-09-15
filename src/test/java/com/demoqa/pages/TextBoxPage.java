package com.demoqa.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class TextBoxPage {
	
	public String URL = "https://demoqa.com/text-box";
	WebDriver driver;
	
	public static final String fullName_Xpath = "//*[@id='userName']";
	public static final String email_Xpath = "//*[@id='userEmail']";
	public static final String currentAddress_Xpath = "//*[@id='currentAddress']";
	public static final String permanentAddress_Xpath = "//*[@id='permanentAddress']";
	public static final String submitBtn_Xpath = "//*[@id='submit']";
	public static final String outPutList_Xpath = "//*[@id='output']/div/p";
	

	public TextBoxPage(WebDriver driver) {
		this.driver = driver;		
		driver.get(URL);
	}
	
	By userName = By.xpath(fullName_Xpath);
	By email = By.xpath(email_Xpath);
	By currentAddress = By.xpath(currentAddress_Xpath);
	By permanentAddress = By.xpath(permanentAddress_Xpath);
	By submitBtn = By.xpath(submitBtn_Xpath);
	By listOfFieldsOutPut = By.xpath(outPutList_Xpath);
	

	public WebElement fullNameField() {
		return driver.findElement(userName);
	}
	
	public WebElement emailField() {
		return driver.findElement(email);
	}
	
	public WebElement currentAddressField() {
		return driver.findElement(currentAddress);
	}
	
	public WebElement permanentAddressField() {
		return driver.findElement(permanentAddress);
	}
	
	public WebElement submitBtn() {
		return driver.findElement(submitBtn);
	}
	
	public boolean checkFullNameField() {
		return fullNameField().isDisplayed();
	}
	
	public boolean checkEmailField() {
		return driver.findElement(email).isDisplayed();
	}
	
	public boolean checkCurrentAddressField() {
		return currentAddressField().isDisplayed();
	}
	
	public boolean checkPermanentAddressField() {
		return permanentAddressField().isDisplayed();
	}
	
	public boolean checkSubmitBtn() {
		return submitBtn().isDisplayed();
	}
	
	public void enterFields() {
		fullNameField().sendKeys("Chandra Narayana");
		emailField().sendKeys("abcde@efg.com");
		currentAddressField().sendKeys("Banglore");
		permanentAddressField().sendKeys("Hyderabad");
		submitBtn().click();
	}
	
	public void validateSubmitMsg() {
		List<WebElement> listOfOutPut = driver.findElements(listOfFieldsOutPut);
		listOfOutPut.stream().forEach(e -> System.out.println(e.getText()));
	}
}
