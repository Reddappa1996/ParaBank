package com.parabank.pageobjects;

import org.openqa.selenium.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.parabank.base.BaseClass;

public class LoginPage{
	WebDriver driver;
	public LoginPage(WebDriver driver) {	
		this.driver=driver;
		PageFactory.initElements(driver, this);
}
	@FindBy(xpath="//input[@name='username']")
	WebElement txtUserName;
	@FindBy(xpath="//input[@name='password']")
	WebElement txtPassword;
	@FindBy(xpath="//input[@value='Log In']")
	WebElement loginBtn;
	@FindBy(xpath="//b[normalize-space()='Welcome']")
	WebElement validateUser;
	public void userName(String user) {
	txtUserName.sendKeys(user);
	}
	public void userPassword(String pswrd) {
		txtPassword.sendKeys(pswrd);
	}
	public void loginButton() {
		loginBtn.click();
	}
	public String userLoginValidate() {
		try {
		return validateUser.getText();
		}catch(NoSuchElementException e) {
			 try {
				 WebElement errorMsg = driver.findElement(By.xpath("//p[@class='error']"));
		            return errorMsg.getText();
		        } catch (org.openqa.selenium.NoSuchElementException ex) {
		            return "No message found";
		        }
		}
	}
}