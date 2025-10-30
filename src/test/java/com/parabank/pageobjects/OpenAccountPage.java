package com.parabank.pageobjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.parabank.base.BaseClass;

public class OpenAccountPage extends BaseClass {
	WebDriver driver;
	public OpenAccountPage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[@id='leftPanel']//a[text()='Open New Account']")
	WebElement openNewAccount;
	@FindBy(xpath="//select[@id='type']")
	WebElement clickTypeAccount;
	@FindBy(xpath="//input[@value='Open New Account']")
	WebElement submitOpenAccount;
	@FindBy(xpath="//p[normalize-space()='Congratulations, your account is now open.']")
	WebElement sucessMessage;
	@FindBy(xpath="//a[@id='newAccountId']")
	WebElement newAccountNumber;
	
	public void clickOpenAccount() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.elementToBeClickable(openNewAccount)).click();
	}
	public void selectAccountType(String accountType) {
		Select select= new Select(clickTypeAccount);
		select.selectByVisibleText(accountType);
				
	}
	public List<String> getAllAccountType(){
		Select select= new Select(clickTypeAccount);
		List<String> at=new ArrayList<>();
		for(WebElement option:select.getOptions()) {
			at.add(option.getText());
		}
		return at;
	}
	public void openAccountSubmit() {
		submitOpenAccount.click();
	}
	public String afterAccountCreate() {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.visibilityOf(sucessMessage));
	    return sucessMessage.getText();		
	}

	public void OpenNewAccountNumber() {
		newAccountNumber.click();
	}
}
