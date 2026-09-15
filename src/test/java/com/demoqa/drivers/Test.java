package com.demoqa.drivers;

import org.openqa.selenium.WebDriver;

import com.demoqa.enums.BrowserType;

public class Test {
	
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = DriverManagerFactory.getDriverManager(BrowserType.EDGE).getDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/");
		
		
		Thread.sleep(1000);
		
		driver.close();
	}

}
