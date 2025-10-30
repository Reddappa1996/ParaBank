package com.parabank.testcases;

import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.parabank.base.BaseClass;
import com.parabank.pageobjects.LoginPage;
import com.parabank.pageobjects.OpenAccountPage;

public class OpenAccountTest extends BaseClass {
	@BeforeMethod
	public void setup() {
		launchApp();

		/*
		 * @AfterMethod public void tearDown() { driver.close(); }
		 */
		LoginPage lp = new LoginPage(driver);
		lp.userName(prop.getProperty("usernametxt"));
		lp.userPassword(prop.getProperty("passwordtxt"));
		lp.loginButton();
	}

	@Test
	public void openAccount() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		OpenAccountPage account = new OpenAccountPage(driver);
		account.clickOpenAccount();
		account.selectAccountType("SAVINGS");
		account.getAllAccountType();
		account.openAccountSubmit();
		String actualMessage = account.afterAccountCreate();
		String expectedMessage = "Congratulations, your account is now open.";
		System.out.println("actual message: " + actualMessage);
		System.out.println("expected message: " + expectedMessage);
		Assert.assertEquals(actualMessage.trim(), expectedMessage.trim()," Congratulations, your account is now open message mismatch");
		account.OpenNewAccountNumber();


	}
}
