package com.qa.factory;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Parameters;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class PlaywrightFactory {

	Playwright play;
	Browser browser;
	BrowserContext browserContext;
	Page page;
	Properties prop;

	Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
	int width = (int) screenSize.getWidth();
	int height = (int) screenSize.getHeight();

	@Parameters({ "appURL", "browser" })
	public Page initBrowser(String appURL, String browserType) {
		play = Playwright.create();
		switch (browserType) {
		case "chrome":
			browser = play.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
			break;
		case "firefox":
			browser = play.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
		default:
			break;
		}
		browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(width, height));
		page=browserContext.newPage();
		page.navigate(appURL);
		return page;
	}
	
	public Properties initProp() {
		try {
			FileInputStream ip=new FileInputStream("");
			prop=new Properties();
			prop.load(ip);
		}catch (FileNotFoundException e) {
			e.printStackTrace();
		}catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}
}
