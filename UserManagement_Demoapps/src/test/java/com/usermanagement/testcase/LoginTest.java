package com.usermanagement.testcase;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.usermanagement.base.BaseTest;

public class LoginTest extends BaseTest{
    @Test
    public void validlogin() {
    	lp.checkCreatelink();
    	boolean checkUsn=lp.checkUsn();
    	Assert.assertTrue(checkUsn);
    	Reporter.log("usntf tc is pass",true);
    	boolean checkpw=lp.checkpwd();
    	Assert.assertTrue(checkpw);
    	Reporter.log("pwdtf tc is pass",true);
    	boolean checkbtn=lp.checklgbtn();
    	Assert.assertTrue(checkbtn);
    	Reporter.log("btn tc is pass",true);
    }
}
