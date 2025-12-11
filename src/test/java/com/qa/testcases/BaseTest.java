package com.qa.testcases;

import java.util.Properties;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.microsoft.playwright.Page;
import com.qa.factory.PlaywrightFactory;
import com.qa.pages.HomePage;
import com.qa.pages.LoginPage;

public class BaseTest {

	protected LoginPage lp;
	protected HomePage hp;
	Page page;
	protected Properties prop;
	PlaywrightFactory pf;

	@BeforeClass
	@Parameters({ "appURL", "browserType" })
	public void setUp(String appURL, String browserType) {
		pf = new PlaywrightFactory();
		page = pf.initBrowser(appURL, browserType);
		prop = pf.initProp();
		lp=new LoginPage(page);
	}

	@BeforeMethod
	@Parameters({ "appURL" })
	public void setUpBM(String appURL) {
		if (!page.url().equalsIgnoreCase(appURL)) {
			page.navigate(appURL);
		}
	}
	
	@AfterMethod
	@Parameters({"appURL"})
	public HomePage navigateToHome(String appURL) {
		page.navigate(appURL);
		return new HomePage(page);
	}
	
	@AfterClass
	public void tearDown() {
		page.context().browser().close();
	}

}
