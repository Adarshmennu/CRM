package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class ContactPage {

	
	WebDriver driver;

	public ContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "dtlview_Last Name")
	WebElement expectedOrName;

	public WebElement getExpectedOrName() {
		return expectedOrName;
	}

	@FindBy(xpath = "//img[@title='Create Contact...']")
	private WebElement createNewContactBtn;

    @FindBy(xpath = "//span[@class='dvHeaderText']")
    WebElement autualHeader;

	public WebElement getAutualHeader() {
		return autualHeader;
	}


	public WebElement getCreateNewContactBtn() {
		return createNewContactBtn;
	}

	
	@FindBy(name="search_text")
	private WebElement searchBar;


	@FindBy(name="search_field")
    private WebElement searchDD;
	
	@FindBy(name="submit")
	private WebElement searchNowBtn;

	public WebElement getSearchNowBtn() {
		return searchNowBtn;
	}


	public WebElement getSearchBar() {
		return searchBar;
	}


	public WebElement getSearchDD() {
		return searchDD;
	}

	public void searchIN() {
		WebElement dd=getSearchDD();
		Select s=new Select(dd);
		s.selectByVisibleText(null);
		
	}
}
