package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatNewContactPage {

	
	WebDriver driver;

	public CreatNewContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(name="lastname")
	private WebElement lastName;

	@FindBy(xpath = "//input[@title='Save [Alt+S]']")
	private WebElement savebtn;
	
	@FindBy(xpath = "//input[@name='account_name']/following-sibling::img" )
	WebElement selectOrg;
	
	@FindBy(name = "support_start_date" )
	WebElement startDate;
	
	@FindBy(name = "support_end_date" )
	WebElement endDate;
	
	public WebElement getStartDate() {
		return startDate;
	}


	public WebElement getEndDate() {
		return endDate;
	}
	
	public WebElement getSelectOrg() {
		return selectOrg;
	}


	public WebElement getSavebtn() {
		return savebtn;
	}


	public void setSavebtn(WebElement savebtn) {
		this.savebtn = savebtn;
	}


	public WebElement getLastName() {
		return lastName;
	}


	 
	
}
