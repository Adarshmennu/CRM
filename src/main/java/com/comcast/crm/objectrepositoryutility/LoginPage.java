package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genaricWebDriverUtility.WebDriverUtility;

public class LoginPage extends WebDriverUtility {
	// object creation

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "user_name")
	private WebElement username;

	@FindBy(name = "user_password")
	private WebElement password;

	@FindBy(id = "submitButton")
	private WebElement loginBTn;

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getLoginBTn() {
		return loginBTn;
	}

	public void loginTo(String url, String username, String password) {
		implicitWait(driver);
		maximizeTheBrowser(driver);
		driver.get(url);
		getUsername().sendKeys(username);
		getPassword().sendKeys(password);
		getLoginBTn().click();
	}

}
