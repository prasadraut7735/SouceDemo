package com.qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.qa.saucedemo.utils.ElementUtil;

public class ProductsPage {

	private WebDriver driver;
	private ElementUtil eleUtil;
	private By filter = By.className("product_sort_container");
	private By productCount = By.className("inventory_item");

	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		eleUtil = new ElementUtil(driver);
	}

	public boolean selectProductFilter(String typeOfFilter) {
		return eleUtil.doSelectByValue(filter, typeOfFilter);
	}

	public int getProductCount() {
		return eleUtil.getElementsCount(productCount);
	}
}
