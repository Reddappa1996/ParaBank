package com.parabank.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.parabank.base.BaseClass;
import com.parabank.pageobjects.LoginPage;

public class LoginTest extends BaseClass{
	@BeforeMethod
	public void setup() {
		launchApp();
		
	}
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
	@Test
	public void verify_user() {
		LoginPage lp=new LoginPage(driver);
		lp.userName(prop.getProperty("usernametxt"));
		lp.userPassword(prop.getProperty("passwordtxt"));
		lp.loginButton();
		String actualMessage=lp.userLoginValidate();
		String expectedMessage="Welcome";
		System.out.println("Actual Message: " +actualMessage);
		System.out.println("Expected Message: " +expectedMessage);
		if(actualMessage.trim().equals(expectedMessage.trim())) {
			System.out.println("Message Matched");
		}else {
			System.out.println("Message not Matched");
			
		}
		Assert.assertEquals(actualMessage.trim(), expectedMessage.trim(),"Welcome message mismatch");
		
		
	}

}
