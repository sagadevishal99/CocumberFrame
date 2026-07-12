package pageObjects;
//this is FactoryDesign
//In this class we are creating objects for all page object file
//In factory design we create object for all pages
import org.openqa.selenium.WebDriver;

public class PageObjectManager {
	
	public LandingPage landingPage;
	public OfferPage offerPage;
	public WebDriver driver;
	
	public PageObjectManager(WebDriver driver) {
		this.driver=driver;
	}
	
	public LandingPage getLandingPage() {
		
		landingPage=new LandingPage(driver);
		return landingPage;
	}
	
	public OfferPage offerPage() {
		offerPage=new OfferPage(driver);
		return offerPage;
	}

}
