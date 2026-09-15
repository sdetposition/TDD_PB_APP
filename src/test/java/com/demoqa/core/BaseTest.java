package com.demoqa.core;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.demoqa.enums.BrowserType;
import com.demoqa.enums.ExecutionType;
import com.demoqa.execution.ExecutionStrategy;

public class BaseTest {
	
	ThreadLocal<WebDriver> driver = new ThreadLocal<WebDriver>();
	BrowserType browserType;
	
	@Parameters("browser")
	@BeforeClass
	public void initDriver(String browser) {
		ExecutionType executionType = ExecutionType.LOCAL;
		browserType = BrowserType.valueOf(browser.toUpperCase());
		
		ExecutionStrategy execution = ExecutionFactoryManager.getExecutionStrategy(executionType);	
		driver.set(execution.getDriverManager(browserType));
		driver.get().manage().window().maximize();
		
		System.out.println("Browser Started: " + browserType +
	            " | Class: " + getClass().getSimpleName() +
	            " | Thread: " + Thread.currentThread().getId());
	}
	
	public WebDriver getDriver() {
		if(driver.get() == null) {
			initDriver(browserType.toString());
		}
		return driver.get();
		
	}
	
	public void closeDriver() {
		if(driver.get() != null) {
			try {
			driver.get().close();
			driver.get().quit();
			}catch (Exception e) {
				System.out.println("WebDriver Already Cloased");
			}
		}
		driver.remove();
	}

}
