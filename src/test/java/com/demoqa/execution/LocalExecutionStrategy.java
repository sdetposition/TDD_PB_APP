package com.demoqa.execution;

import org.openqa.selenium.WebDriver;

import com.demoqa.drivers.DriverManagerFactory;
import com.demoqa.enums.BrowserType;

public class LocalExecutionStrategy implements ExecutionStrategy {

	@SuppressWarnings("static-access")
	@Override
	public WebDriver getDriverManager(BrowserType browser) {
		System.out.println("LOCAL");
		return new DriverManagerFactory().getDriverManager(browser).getDriver();
	}
}
