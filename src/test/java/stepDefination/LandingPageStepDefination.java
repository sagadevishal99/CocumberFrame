package stepDefination;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LandingPage;
import utils.TestContextSetup;

public class LandingPageStepDefination {
	
	public WebDriver driver;  //to make driver accessible in all test case, define it publicly
	public String landingPageproName;
	public String offerPageProductName;
	TestContextSetup textcontextSetup; //2 It has no idea of driver it's linked through this.textCSp to driver
	
	public LandingPageStepDefination(TestContextSetup textcontextSetup) {  //1. In constructor we are declaring textContSetUp, this is a 1st one
		
		this.textcontextSetup=textcontextSetup;  // both 1st & 2nd contextSetup linked through this
		
	}
	 @Given("^User is on greenCart landing page$")
	    public void user_is_on_greencart_landing_page() throws Throwable {
	        System.setProperty("webdriver.driver.chrome", "D:\\Udemy\\Selenium Udemy\\Driver\\Chrome\\chromedriver.exe");
	        textcontextSetup.driver=new ChromeDriver();
	        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	    }

	    @When("^User searched with shortname \"([^\"]*)\" and extracted actual name of product$")
	    public void user_searched_with_shortname_something_and_extracted_actual_name_of_product(String shortName) throws Throwable {
	        
	    	LandingPage landingPage=new LandingPage(driver);
	    	landingPage.searchItem(shortName);
	    	
	    	textcontextSetup.driver.findElement(By.cssSelector(".search-keyword")).sendKeys(shortName);
	    	Thread.sleep(2000);
	        textcontextSetup.landingPageproName=textcontextSetup.driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
	    	System.out.println(landingPageproName +"is a extracted text");
	    }

	 
	   

}
