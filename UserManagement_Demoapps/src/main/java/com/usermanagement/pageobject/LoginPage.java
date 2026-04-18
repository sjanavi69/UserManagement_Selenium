package com.usermanagement.pageobject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Reporter;

public class LoginPage {
    private WebDriver driver;
    final private By usntf= By.id("username");
    final private By pwdtf= By.id("password");
    final private By lgbtn= By.id("button-login-submit");
    final private By createlink= By.id("link-login-to-register");
    
   
    public LoginPage(WebDriver driver2) {
    	this.driver=driver2;
		// TODO Auto-generated constructor stub
	}
	public void checkCreatelink() {
    	if(driver.findElement(createlink).isDisplayed()) {
    		Reporter.log("Create account link is displayed",true);
    	}else {
    		Reporter.log("Create account link is not displayed",true);
    	}
    }
    
    public boolean checkUsn() {
    	return driver.findElement(usntf).isDisplayed();
    }
    
    public boolean checkpwd() {
    	return driver.findElement(pwdtf).isDisplayed();
    }
    
    public boolean checklgbtn() {
    	return driver.findElement(lgbtn).isDisplayed();
    }
    
    
}
