package com.demoqa.drivers;

import com.demoqa.enums.BrowserType;

public class DriverManagerFactory {

	public static DriverManager drivermanager;

	public static DriverManager getDriverManager(BrowserType browser) {

		switch (browser) {
		case CHROME:
				drivermanager = new ChromeDriverManager();
			break;

		case FIREFOX:
				drivermanager = new FirefoxDriverManager();
			break;
			
		case EDGE:
			drivermanager = new EdgeDriverManager();
		break;

		default: System.out.println("No Matched driver Found..!");
			break;
		}

		return drivermanager;
	}

}
