package utils;

import org.openqa.selenium.WebDriver;

import pageObjects.PageObjectManager;

public class TestContextSetup {
	
	public WebDriver driver;  //to make driver accessible in all test case, define it publicly
	public String landingPageproName;
	public PageObjectManager pageObjectManager;
	
	public TestContextSetup() {
		pageObjectManager=new PageObjectManager(driver);
	}

}
