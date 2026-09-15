package com.demoqa.execution;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.demoqa.enums.BrowserType;

public class GridExecutionStrategy implements ExecutionStrategy {

	public WebDriver driver;

	public WebDriver getDriver(BrowserType browser) {
		String GRID_URL = "";
		
		
		URL url = null;
		try {
			url = new URL(GRID_URL);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		
		switch (browser) {
			case CHROME: 
				ChromeOptions chrome_options = new ChromeOptions();			
				driver = new RemoteWebDriver(url, chrome_options);			
			break;
			
			case FIREFOX:
				FirefoxOptions ff_options = new FirefoxOptions();
				driver = new RemoteWebDriver(url, ff_options);				
			break;
			
			case EDGE:
				EdgeOptions edge_Options = new EdgeOptions();
				driver = new RemoteWebDriver(url, edge_Options);	
			break;

		default: System.out.println("Option Not Found..!");
			break;
		}
		System.out.println("SELENIUM GRID");
		return driver;
		
	}

	@SuppressWarnings("static-access")
	@Override
	public WebDriver getDriverManager(BrowserType browser) {
		return getDriver(browser);
	}

}
