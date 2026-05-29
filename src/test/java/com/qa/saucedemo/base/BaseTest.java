package com.qa.saucedemo.base;

import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.qa.saucedemo.factory.DriverFactory;
import com.qa.saucedemo.pages.LoginPage;

public class BaseTest {

	WebDriver driver;
	protected Properties prop;
	protected DriverFactory df;
	protected LoginPage loginpage;

	@BeforeTest
	public void setUp() {
		df = new DriverFactory();
		prop = df.initProp();
		driver = df.initDriver(prop);
		loginpage = new LoginPage(driver);
	}

	@AfterTest
	public void tearDown() {
		driver.quit();
	}

}
