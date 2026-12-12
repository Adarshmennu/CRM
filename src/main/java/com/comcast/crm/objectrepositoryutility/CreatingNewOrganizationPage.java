package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewOrganizationPage {

	WebDriver driver;

	public CreatingNewOrganizationPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="accountname")
	private WebElement orgName;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	@FindBy(name="industry")
	private WebElement industryDeopdown;

	@FindBy(name = "accounttype")
	private WebElement typedrop;
	
	public WebElement getIndustryDeopdown() {
		return industryDeopdown;
	}


	public WebElement getTypedrop() {
		return typedrop;
	}


	public WebElement getSavebtn() {
		return savebtn;
	}


	public void setSavebtn(WebElement savebtn) {
		this.savebtn = savebtn;
	}


	public WebElement getOrgName() {
		return orgName;
	}
	
	
}
