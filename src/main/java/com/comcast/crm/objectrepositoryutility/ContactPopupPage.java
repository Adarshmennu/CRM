package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactPopupPage {

	WebDriver driver;

	public ContactPopupPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(name =  "search_text")
	private WebElement searchField;

	@FindBy(name = "search")
	private WebElement searchBtn;
	
	@FindBy(name = "search_field")
	WebElement selectSearch;

	public WebElement getSelectSearch() {
		return selectSearch;
	}

	public WebElement getSearchField() {
		return searchField;
	}

	public WebElement getSearchBtn() {
		return searchBtn;
	}

	 
	
	 
}
