package com.usermanagement.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.usermanagement.browsefactory.BrowserManager;
import com.usermanagement.pageobject.LoginPage;

public class BaseTest {
    protected LoginPage lp;
    protected WebDriver driver;
    @BeforeClass
    public void precondition() {
    	BrowserManager m=new BrowserManager();
    	driver = m.initializeDriver("chrome");
    	driver.get("https://demoapps.qspiders.com/user-management/login");
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	lp = new LoginPage(driver);
    }
    @AfterClass
    public void postcondition() {
    	driver.quit();
    }
}