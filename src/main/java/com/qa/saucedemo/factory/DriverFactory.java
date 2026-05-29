package com.qa.saucedemo.factory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.log4testng.Logger;

import com.qa.saucedemo.exceptions.BrowserException;

public class DriverFactory {

	WebDriver driver;
	Properties prop;

	public static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<WebDriver>();
	public static Logger log = Logger.getLogger(DriverFactory.class);

	public WebDriver initDriver(Properties prop) {
		String browserName = prop.getProperty("browser");
		log.info("Browser name is: " + browserName);

		OptionManager op = new OptionManager(prop);

		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			tlDriver.set(new ChromeDriver(op.getChromeOption()));
//			driver = new ChromeDriver(op.getChromeOption());
//			driver = new ChromeDriver();
			break;

		case "firefox":
			tlDriver.set(new FirefoxDriver(op.getFirefoxOption()));
//			driver = new FirefoxDriver(op.getFirefoxOption());
//			driver = new FirefoxDriver();
			break;

		case "edge":
			tlDriver.set(new EdgeDriver(op.getEdgeOption()));
//			driver = new EdgeDriver(op.getEdgeOption());
//			driver = new EdgeDriver();
			break;

		case "safari":
			tlDriver.set(new SafariDriver());
//			driver = new SafariDriver();
			break;

		default:
			log.error("Please pass the right browser name: " + browserName);
			throw new BrowserException("INVALID BROWSER");
		}
		getDriver().get(prop.getProperty("url"));
		getDriver().manage().window().maximize();
		getDriver().manage().deleteAllCookies();
		return getDriver();
	}

	public static WebDriver getDriver() {
		return tlDriver.get();
	}

	public static File getScreeshot() {
		File srcfile = ((TakesScreenshot) getDriver()).getScreenshotAs(OutputType.FILE);
		return srcfile;
	}

	public Properties initProp() {
		prop = new Properties();

		String envName = System.getProperty("env");
		FileInputStream ip = null;
		try {

			if (envName == null) {
				log.warn("Environment is null hence running in the default... QA environment");
				ip = new FileInputStream("./src/test/resources/config/sit.config.properties");
			} else {
				switch (envName.toLowerCase().trim()) {
				case "sit":
					ip = new FileInputStream("./src/test/resources/config/sit.config.properties");
					break;
				case "uat":
					ip = new FileInputStream("./src/test/resources/config/uat.config.properties");
					break;
				case "production":
					ip = new FileInputStream("./src/test/resources/config/production.config.properties");
					break;
				default:
					break;
				}
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		try {
			prop.load(ip);
		} catch (IOException e) {
			e.printStackTrace();
		}
		return prop;
	}
}
