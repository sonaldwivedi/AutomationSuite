package com.qa.pages;

import com.microsoft.playwright.Page;

public class HomePage {

	private Page page;

	// Locators
	private String logo = "";

	// Methods
	public void logoIsDisplayed() {
		page.locator(logo).isVisible();
	}

	// Constructor
	public HomePage(Page page) {
		this.page=page;
	}

}
