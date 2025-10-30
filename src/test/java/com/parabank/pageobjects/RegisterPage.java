package com.parabank.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.parabank.base.BaseClass;

public class RegisterPage extends BaseClass {
	WebDriver driver;
	public RegisterPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement btnRegister;
	@FindBy(xpath="//h1[normalize-space()='Signing up is easy!']")
	WebElement validateRegister;
	@FindBy(xpath="//input[@id='customer.firstName']")
	WebElement txtFirstName;
	@FindBy(xpath="//input[@id='customer.lastName']")
	WebElement txtLastName;
	@FindBy(xpath="//input[@id='customer.address.street']")
	WebElement txtAdress;
	@FindBy(xpath="//input[@id='customer.address.city']")
	WebElement txtCity;
	@FindBy(xpath="//input[@id='customer.address.state']")
	WebElement txtState;
	@FindBy(xpath="//input[@id='customer.address.zipCode']")
	WebElement txtZipCode;
	@FindBy(xpath="//input[@id='customer.phoneNumber']")
	WebElement txtPhone;
	@FindBy(xpath="//input[@id='customer.ssn']")
	WebElement txtSSN;
	@FindBy(xpath="//input[@id='customer.username']")
	WebElement txtUserName;
	@FindBy(xpath="//input[@id='customer.password']")
	WebElement txtPassword;
	@FindBy(xpath="//input[@id='repeatedPassword']")
	WebElement txtConfirmPassword;
	@FindBy(xpath="//input[@value='Register']")
	WebElement submitRigister;
	public void rigisterClick() {
		btnRegister.click();
	}
	public String rigisterPageValidation() {
		return validateRegister.getText();
	}
	public void FirstName(String fName) {
		txtFirstName.sendKeys(fName);
	}
	public void LastName(String lName) {
		txtLastName.sendKeys(lName);
	}
	public void address(String userAddres) {
		txtAdress.sendKeys(userAddres);
	}
	public void city(String cityName) {
		txtCity.sendKeys(cityName);
		
	}
	public void state(String userState) {
		txtState.sendKeys(userState);
	}
	
	public void zipCode(String zCode) {
		txtZipCode.sendKeys(zCode);
	}
	public void phone(String pNumber) {
		txtPhone.sendKeys(pNumber);
	}
	public void ssn(String userSSN) {
		txtSSN.sendKeys(userSSN);
	}
	public void userName(String uName) {
		txtUserName.sendKeys(uName);
	}
	public void password(String pwd) {
		txtPassword.sendKeys(pwd);
		
	}
	public void cPassword(String cpwd) {
		txtConfirmPassword.sendKeys(cpwd);
	}
	public void rigisterClicking() {
		submitRigister.click();
	}	
}
