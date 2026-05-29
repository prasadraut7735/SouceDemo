package com.qa.saucedemo.tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import static com.qa.saucedemo.constants.AppConstants.*;

import com.qa.saucedemo.base.BaseTest;

public class LoginTest extends BaseTest {

	@Test
	public void loginPageTitleTest() {
		String actTitle = loginpage.getLoginPageTitle();
		Assert.assertEquals(actTitle, "Swag Labs");
	}

	@Test
	public void loginPageUrlTest() {
		String actUrl = loginpage.getLoginPageUrl();
		Assert.assertTrue(actUrl.contains("saucedemo.com"));
	}

	@Test
	public void verifyTestUser() {
		List<String> actTestUser = loginpage.getAllTestUsername();
		Assert.assertEquals(actTestUser, EXPECTED_TEST_USERNAME);
	}

	@Test
	public void verifyTestPass() {
		List<String> actPassword = loginpage.getAllTestPasswords();
		Assert.assertEquals(actPassword, EXPECTED_TEST_PASSWORD);
	}

	@DataProvider
	public Object[][] testUserData() {
		return new Object[][] { 
			{"standard_user","secret_sauce", true}, 
			{"locked_out_user","secret_sauce", false},
			{"problem_user","secret_sauce", true},
			{"performance_glitch_user","secret_sauce", true},
			{"error_user","secret_sauce", true},
			{"visual_user","secret_sauce", true},
		};
	}

	@Test(priority = Short.MAX_VALUE, dataProvider = "testUserData")
	public void loginTest(String users, String pwd, boolean isLoginExpected) {
		boolean actLoginStatus = loginpage.doLoginUserTest(users, pwd);
		SoftAssert softAssert = new SoftAssert();
		System.out.println("Login User: "+ users);
		softAssert.assertEquals(actLoginStatus, isLoginExpected);
	}
}
