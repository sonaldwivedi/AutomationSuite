package com.qa.pages;

import com.microsoft.playwright.Page;

public class LoginPage {
	
	private Page page;
	
	//Locators
	private String username="input[name='username']";
	private String password="input[name='password']";
	private String loginBtn= "button[type='submit']";
	
	//Methods
	public void login(String userName, String pass) {
		page.locator(username).fill(userName);
		page.locator(password).fill(pass);
		page.click(loginBtn);		
	}
	
	//Constructor
	public LoginPage(Page page) {
		this.page=page;
	}
	

}
