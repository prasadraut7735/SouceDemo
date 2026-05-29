package com.qa.saucedemo.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.log4testng.Logger;

import com.qa.saucedemo.utils.ElementUtil;

public class LoginPage {
	public static Logger log = Logger.getLogger(LoginPage.class);

	private WebDriver driver;
	private By email = By.id("user-name");
	private By pwd = By.id("password");
	private By lgnBtn = By.id("login-button");
	private By allUsernames = By.id("login_credentials");
	private By allPwd = By.className("login_password");
	private By menuBtn = By.className("bm-burger-button");
	private By logoutBtn = By.id("logout_sidebar_link");
	private ElementUtil eleUtil;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	public String getLoginPageTitle() {
		String title = eleUtil.getTitleIs("Swag Labs", 10);
		log.info("Login Page Title is: " + title);
//		System.out.println("Login Page Title is: " + title);
		return title;
	}

	public String getLoginPageUrl() {
		String url = eleUtil.getUrl("www.saucedemo.com", 10);
		log.info("Login Page Title is: " + url);
//		System.out.println("Login Page Title is: " + url);
		return url;
	}

	public List<String> getAllTestUsername() {
		List<String> usernames = eleUtil.getElementTextList1(allUsernames);
		System.out.println("All Test Users are: " + usernames);
		return usernames;
	}

	public List<String> getAllTestPasswords() {
		List<String> passwords = eleUtil.getElementTextList1(allPwd);
		System.out.println("All Test Users are: " + passwords);
		return passwords;
	}

	public boolean isElementDisplayed(By locator) {
		List<WebElement> element = driver.findElements(locator);
		if (element.size() > 0) {
			return element.get(0).isDisplayed();
		} else {
			System.out.println(locator + ": Not found");
			return false;
		}
	}

	public boolean doLoginUserTest(String username, String password) {
		eleUtil.waitForElementVisible(email, 10);
		eleUtil.doClear(email);
		eleUtil.doSendkeys(email, username);
		eleUtil.doClear(pwd);
		eleUtil.doSendkeys(pwd, password);
		eleUtil.doClickElement(lgnBtn);

		boolean actLoginStatus = isElementDisplayed(menuBtn);
		if (actLoginStatus) {
			eleUtil.waitForElementVisible(menuBtn, 10);
			eleUtil.doClickElement(menuBtn);
			eleUtil.waitForElementVisible(logoutBtn, 10);
			eleUtil.doClickElement(logoutBtn);
			return true;
		}
		if (!actLoginStatus) {
			return false;
		}
		return actLoginStatus;
	}

	public ProductsPage doLogin(String username, String password) {
		eleUtil.doSendkeys(email, username);
		eleUtil.doSendkeys(pwd, password);
		eleUtil.doClickElement(lgnBtn);
		return new ProductsPage(driver);
	}
}
