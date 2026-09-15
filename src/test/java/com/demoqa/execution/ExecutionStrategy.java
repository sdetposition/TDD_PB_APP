package com.demoqa.execution;

import org.openqa.selenium.WebDriver;

import com.demoqa.enums.BrowserType;

public interface ExecutionStrategy {	
	public WebDriver getDriverManager(BrowserType browser);
}
