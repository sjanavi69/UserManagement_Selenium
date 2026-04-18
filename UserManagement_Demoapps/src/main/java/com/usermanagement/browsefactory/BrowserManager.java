package com.usermanagement.browsefactory;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import org.testng.Reporter;

public class BrowserManager {
	private WebDriver driver;
	public WebDriver initializeDriver(String BrowserName) {
		switch(BrowserName) {
		case "chrome": driver= new ChromeDriver();
		               break;
		case "Firefox": driver= new FirefoxDriver();
        break;
		case "Edge": driver= new EdgeDriver();
        break;
        default :
        	Reporter.log("===invalid browser passed===");
		}
		return driver;
	}

}
