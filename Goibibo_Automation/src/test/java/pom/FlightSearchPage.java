package pom;
    import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.interactions.Actions;
	import org.openqa.selenium.support.FindBy;
	import org.openqa.selenium.support.PageFactory;
    import org.openqa.selenium.support.ui.ExpectedConditions;
    import org.openqa.selenium.support.ui.WebDriverWait;

import driversetup.DriverFactory;

	public class FlightSearchPage {

	    WebDriver driver;

	    // ===== Locators =====

	    @FindBy(xpath = "//span[contains(@class,'bgProperties overlay')]")
	    WebElement closePopUp;

	    @FindBy(xpath = "(//input[@id='listingFilterCheckbox'])[2]")
	    WebElement stopFilters;

	    @FindBy(css = "div.rangeslider__handle")
	    WebElement priceSlider;

	    @FindBy(xpath = "(//input[@id='listingFilterCheckbox'])[8]")
	    WebElement departureAirports;

	    @FindBy(xpath = "(//input[@id='listingFilterCheckbox'])[9]")
	    WebElement stopFilterReturn;

	    @FindBy(xpath = "(//input[@id='listingFilterCheckbox'])[12]")
	    WebElement arrivalAirport;

	    @FindBy(xpath = "(//input[@id='listingFilterCheckbox'])[16]")
	    WebElement airline;

	    @FindBy(xpath = "(//input[@type='radio'])[2]")
	    WebElement radioBtn1;

	    @FindBy(xpath = "(//input[@type='radio'])[3]")
	    WebElement radioBtn2;

	    @FindBy(xpath = "//button[contains(text(),'Book Now')]")
	    WebElement bookNow1;
	    
	    @FindBy(xpath = "//span[text()='GOT IT']")
	    WebElement gotItPopup;
	    
	    //@FindBy(xpath = "(//label//span[contains(@class,'commonCheckbox')]//input[@id='listingFilterCheckbox'])[3]")
	    //WebElement popularFilter;
	    
	    @FindBy(xpath = "(//span[text()='VIEW FARES'])[1]")
	    WebElement viewFares;
	    
	    @FindBy(xpath = "(//button[contains(text(),'BOOK NOW')])[1]")
	    WebElement bookNow;
	    
	    JavascriptExecutor js;
	    
	    private WebDriverWait wait;
	    private Actions act;

	    // ===== Constructor =====
	    public FlightSearchPage(WebDriver driver) 
	    {
	        this.driver = driver;
	        PageFactory.initElements(driver, this);
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	        this.act = new Actions(driver);
	        this.js = (JavascriptExecutor) driver;
	    }

	    // ===== Actions / Methods =====
	    //oneWayTrip Methods
	    public void closeGotItPopup() 
	    {
	    	try
	    	{
	    		System.out.println("Closing got it pop up");
		        wait.until(ExpectedConditions.elementToBeClickable(gotItPopup)).click();
		        System.out.println("Closed got it pop up");
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("failed to close pop up");
	    		e.printStackTrace();
	    	}
	    }
	    
	    public void scrollUp() 
	    {
	    	try
	    	{
	    		System.out.println("Scrolling up page");
	            js.executeScript("window.scrollBy(0,-500)");
	            System.out.println("Paged scrolled succesfully");
	    	}
	    	catch(Exception e)
	    	{
	    		System.err.println("failed to close pop up");
	    		e.printStackTrace();
	    	}
	    }
	    
	    public void clickOnPopularFilter() 
	    {
	    	try
	    	{
	    		System.out.println("clicking on popular filter");
		    	 By checkbox = By.xpath("(//input[@name='listingFilterCheckbox'])[3]");
	
		    	    WebElement element = wait.until(
		    	        ExpectedConditions.presenceOfElementLocated(checkbox)
	    	    );
		    	  
		    	System.out.println("Slected popular filter");    
	        
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("failed to select popular filter");
	    		e.printStackTrace();
	    	}
	    }
	    
	    public void clickViewFares() 
	    {
	    	try
	    	{
	    	  System.out.println("Clicking on view fare");	
	          wait.until(ExpectedConditions.elementToBeClickable(viewFares)).click();
	          System.out.println("clicked on view fare");
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("failed to click on view fare");
	    		e.printStackTrace();
	    	}
	    }
	    
	    public void clickBookNow() throws InterruptedException 
	    {
	    	try
	    	{
	    	    System.out.println("Clicking on book now button");
		        wait.until(ExpectedConditions.elementToBeClickable(bookNow)).click();
		        Thread.sleep(2000);
		        System.out.println("Clicked on book now button");
	    	}
	    	catch(Exception e)
	    	{
	    		System.out.println("failed to click on book now button");
	    		e.printStackTrace();
	    	}
	    	
	    }
	    
	    //roundTrip methods
	    public void closeOverlayPopUp() 
	    {
	    	 wait.until(ExpectedConditions.visibilityOf(closePopUp)).click();
	    }

	    public void applyStopsFilter() 
	    {
	    	
	        wait.until(ExpectedConditions.elementToBeClickable(stopFilters)).click();
	    }

	    // Slider movement (important fix)
	    public void adjustpriceSlider(int offsetX) 
	    {
	    	wait.until(ExpectedConditions.visibilityOf(priceSlider));
	     
	        act.moveToElement(priceSlider)
	           .clickAndHold()
	           .pause(Duration.ofMillis(300))
	           .moveByOffset(offsetX, 0)
	           .release()
	           .perform();
	    }
	    
	    public void selectDepartureAirport() 
	    {
	        departureAirports.click();
	    }

	    public void selectReturnStop() 
	    {
	    	stopFilterReturn.click();
	    }

	    public void selectArrivalAirport() 
	    {
	        arrivalAirport.click();
	    }

	    public void selectAirline() 
	    {
	        airline.click();
	    }

	    public void clickOnradioBtn1() 
	    {
	        radioBtn1.click();
	    }

	    public void clickOnradioBtn2() 
	    {
	        radioBtn2.click();
	    }

	    public void clickOnbookNow() 
	    {
	        bookNow1.click();
	    }
	    
	}


