package com.parabank.testcases;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.parabank.base.BaseClass;
import com.parabank.pageobjects.RegisterPage;

public class RegisterTest extends BaseClass{
	@BeforeMethod
	public void setup(){
		launchApp();
		
	}
	@AfterMethod
	public void tearDown() {
		driver.close();
	}
	@Test
	public void verify_Register() {
		RegisterPage rp=new RegisterPage(driver);
		rp.rigisterClick();
		String actual=rp.rigisterPageValidation();
		String expected="Signing up is easy!";
		System.out.println("actual text is: " +actual);
		System.out.println("Expected text is: " +expected);
		if(actual.trim().equals(expected.trim())) {
			System.out.println("Text Matched");
		}else {
			System.out.println("Text not Matched");
		}
		Assert.assertEquals(actual.trim(),expected.trim(),"Text not Matched");
		rp.FirstName("Reddappa");
		rp.LastName("Reddy");
		rp.address("Bangalore");
		rp.city("Bangalore");
		rp.state("Karnataka");
		rp.zipCode("678789");
		rp.phone("8765676567876");
		rp.ssn("544567");
		rp.userName("Reddappa Reddy");
		rp.password("Ntreddy@1996");
		rp.cPassword("Ntreddy@1996");
		rp.rigisterClicking();
	}
	
	
}
	
