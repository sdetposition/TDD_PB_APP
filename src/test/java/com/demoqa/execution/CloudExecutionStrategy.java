package com.demoqa.execution;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.demoqa.enums.BrowserType;

public class CloudExecutionStrategy implements ExecutionStrategy {

	public WebDriver driver;
	// public String browser;

	public static ChromeOptions getChromeOptions() {

		Map<String, Object> prefs = new HashMap<>();
		prefs.put("autofill.profile_enabled", false);
		prefs.put("autofill.credit_card_enabled", false);
		prefs.put("credentials_enable_service", false);
		prefs.put("profile.password_manager_enabled", false);

		ChromeOptions options = new ChromeOptions();
		// options.addArguments("--headless=new");
		// options.addArguments("--window-size=1920,1080");
		// options.addArguments("--disable-gpu");

		options.setExperimentalOption("prefs", prefs);
		return options;
	}

	public static FirefoxOptions getFirefoxOptions() {

		FirefoxOptions options = new FirefoxOptions();
		// options.addArguments("-headless"); // Run in headless mode
		options.addPreference("signon.rememberSignons", false); // Disable password manager
		options.addPreference("browser.formfill.enable", false); // Disable form autofill
		options.addPreference("extensions.formautofill.addresses.enabled", false); // Disable address autofill
		options.addPreference("extensions.formautofill.creditCards.enabled", false); // Disable credit card autofill
		options.addPreference("dom.webnotifications.enabled", false); // Disable notifications
		options.addPreference("geo.enabled", false); // Disable geolocation popup
		options.setAcceptInsecureCerts(true); // Accept insecure certificates (useful in test environments)
		options.addPreference("signon.autofillForms", false);

		return options;
	}

	public WebDriver getBrowserstackConfig(BrowserType browser) throws MalformedURLException {

		String username = "srsdetrole_wfpsYR";
		String accessKey = "fo1dquJCZzfxTtF3h2Eg";

		MutableCapabilities capabilities = new MutableCapabilities();
		capabilities.setCapability("browserName", browser.toString());
		capabilities.setCapability("browserVersion", "latest");

		HashMap<String, Object> bstackOptions = new HashMap<>();
		bstackOptions.put("userName", username);
		bstackOptions.put("accessKey", accessKey);
		bstackOptions.put("os", "Windows");
		bstackOptions.put("osVersion", "11");
		bstackOptions.put("projectName", "BDD_PB_APP");
		bstackOptions.put("buildName", "Local BrowserStack Build");
		bstackOptions.put("sessionName", "Chrome Local Test");

		bstackOptions.put("local", "false");
		bstackOptions.put("debug", "true");
		bstackOptions.put("networkLogs", "true");
		bstackOptions.put("consoleLogs", "info");

		capabilities.setCapability("bstack:options", bstackOptions);

		switch (browser) {
		case CHROME:
			capabilities.merge(getChromeOptions());
			break;
		case FIREFOX:
			capabilities.merge(getFirefoxOptions());
			break;

		default: System.out.println("Option Not Found..!");
		}

		System.out.println("Driver Infop : ");

		driver = new RemoteWebDriver(new URL("https://hub-cloud.browserstack.com/wd/hub"), capabilities);
		System.out.println("Driver Is :" + driver);

		return driver;
	}

	public WebDriver getDriver(BrowserType browser)  {

		try {
			getBrowserstackConfig(browser);
		} catch (MalformedURLException e) {
			e.printStackTrace();
		}
		return driver;
	}

	@SuppressWarnings("static-access")
	@Override
	public WebDriver getDriverManager(BrowserType browser) {
		return getDriver(browser);
	}

}
