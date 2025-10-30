package com.parabank.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.parabank.base.BaseClass;
import com.parabank.pageobjects.LoginPage;

public class Valid_Invalid_LoginTest extends BaseClass{
	@BeforeMethod
	public void setup() {
		launchApp();
		
	}
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
	@Test(priority=1,dataProvider="ValidLoginData", dataProviderClass = com.parabank.utilities.DataProviderLogin.class)
	public void validTest(String UserName, String Password) {
		LoginPage lp=new LoginPage(driver);
		lp.userName(UserName);
		lp.userPassword(Password);
		lp.loginButton();
		String actualMessage=lp.userLoginValidate();
		String expectedMessage="Welcome ";
		System.out.println("Actual Message: " +actualMessage);
		System.out.println("Expected Message: " +expectedMessage);
		if(actualMessage.trim().equals(expectedMessage.trim())) {
			System.out.println("Message Matched");
		}else {
			System.out.println("Message not Matched");
			
		}
		Assert.assertEquals(actualMessage.trim(), expectedMessage.trim(),"Welcome message mismatch");
		
		
		
	}
	@Test(priority=2,dataProvider="InvalidLoginData", dataProviderClass = com.parabank.utilities.DataProviderLogin.class)
	public void inValidTest(String UserName, String Password) {
		LoginPage lp=new LoginPage(driver);
		lp.userName(UserName);
		lp.userPassword(Password);
		lp.loginButton();
		String invalidactualMessage=lp.userLoginValidate();
		String invalidexpectedMessage="The username and password could not be verified.";
		System.out.println("Actual Message: " +invalidactualMessage);
		System.out.println("Expected Message: " +invalidexpectedMessage);
		if(invalidactualMessage.trim().equals(invalidexpectedMessage.trim())) {
			System.out.println("Message Matched");
		}else {
			System.out.println("Message not Matched");
			
		}
		Assert.assertEquals(invalidactualMessage.trim(), invalidexpectedMessage.trim(),"Invalid login mismatch ");
}
}