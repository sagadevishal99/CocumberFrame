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
import pageObjects.OfferPage;
import pageObjects.PageObjectManager;
import utils.TestContextSetup;

public class OfferPageStepDefination {
	
	public WebDriver driver;  //to make driver accessible in all test case, define it publicly
	TestContextSetup textcontextSetup;
	public String offerPageProductName;
	PageObjectManager pageObjectManager;
	
	
	//Single responsibility principle
	//Loosely coupled
	//Factory design
	public OfferPageStepDefination(TestContextSetup textcontextSetup) {  //1. In constructor we are declaring textContSetUp, this is a 1st one
		
		this.textcontextSetup=textcontextSetup;  // both 1st & 2nd contextSetup linked through this	
	}
	    @Then("^user searched for \"Tom\" same shortname in offers page$")
	    public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws Throwable {
	       
	    	switchToOfferPage();
	    
	    	
	    	OfferPage offerPage=new OfferPage(textcontextSetup.driver);
	    	offerPage.searchItem(shortName);
	    	Thread.sleep(2000);
	    	String offerPageProductName=textcontextSetup.driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
	    }
	    
	    public void switchToOfferPage() {
	    	
	    	//If switched to offer page skip below part
	    	//if(textcontextSetup.driver.getCurrentUrl().equalsIgnoreCase("https://rahulshettyacademy.com/seleniumPractise/#/offers"))
	    	//pageObjectManager=new PageObjectManager(textcontextSetup.driver);
	    	LandingPage landingPage=textcontextSetup.pageObjectManager.getLandingPage();
	    	
	    	//textcontextSetup.driver.findElement(By.xpath("//a[@class='cart-header-navlink'][1]")).click();
	    	Set<String> windows=textcontextSetup.driver.getWindowHandles();
	    	Iterator<String> it=windows.iterator();
	    	String parentID=it.next();
	    	String childID=it.next();
	    	textcontextSetup.driver.switchTo().window(childID);

	    }
	    @Then("^validate product name in offers page matches with landing page$")
	    public void validate_product_name_in_offer_page() {
	    	
	    	Assert.assertEquals(offerPageProductName, textcontextSetup.landingPageproName);
	    }

}
