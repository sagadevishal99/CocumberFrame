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

public class OriginalStepDefination2 {
	
	public WebDriver driver;  //to make driver accessible in all test case, define it publicly
	public String landingPageproName;
	public String offerPageProductName;
	 @Given("^User is on greenCart landing page$")
	    public void user_is_on_greencart_landing_page() throws Throwable {
	        System.setProperty("webdriver.driver.chrome", "D:\\Udemy\\Selenium Udemy\\Driver\\Chrome\\chromedriver.exe");
	        WebDriver driver=new ChromeDriver();
	        driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
	    }

	    @When("^User searched with shortname \"([^\"]*)\" and extracted actual name of product$")
	    public void user_searched_with_shortname_something_and_extracted_actual_name_of_product(String shortName) throws Throwable {
	        
	    	driver.findElement(By.cssSelector(".search-keyword")).sendKeys(shortName);
	    	Thread.sleep(2000);
	    	String landingPageproName=driver.findElement(By.cssSelector("h4.product-name")).getText().split("-")[0].trim();
	    	System.out.println(landingPageproName +"is a extracted text");
	    }

	    @Then("^user searched for \"Tom\" same shortname in offers page$")
	    public void user_searched_for_same_shortname_in_offers_page_to_check_if_product_exist(String shortName) throws Throwable {
	       
	    	driver.findElement(By.xpath("//a[@class='cart-header-navlink'][1]")).click();
	    	Set<String> windows=driver.getWindowHandles();
	    	Iterator<String> it=windows.iterator();
	    	String parentID=it.next();
	    	String childID=it.next();
	    	driver.switchTo().window(childID);
	    	driver.findElement(By.id("search-field")).sendKeys(shortName);
	    	Thread.sleep(2000);
	    	String offerPageProductName=driver.findElement(By.cssSelector("tr td:nth-child(1)")).getText();
	    }
	    @Then("^validate product name in offers page matches with landing page$")
	    public void validate_product_name_in_offer_page() {
	    	
	    	Assert.assertEquals(offerPageProductName, landingPageproName);
	    }

}
