package pom;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import driversetup.DriverFactory;

public class HomePage {

	@FindBy (xpath = "//span[@class='logSprite icClose']")
	private WebElement hiddenPopup;
	
	@FindBy(xpath = "//li[@data-cy='oneWayTrip']")
    private WebElement oneWayTrip;
	
	@FindBy(xpath = "//li[@data-cy='mulitiCityTrip']")
    private WebElement multiCity;
	
	@FindBy (xpath = "//li[@data-cy='roundTrip']")
	private WebElement roundTrip;
	
	@FindBy (xpath = "//label[@for='fromCity']")
	private WebElement fromCity;
	
	@FindBy (xpath = "//input[@placeholder='From']")
	private WebElement fromInput;
	
	@FindBy (xpath = "//ul[@role='listbox']//li//span[text()='BOM']")
	private WebElement suggestion;
	
	@FindBy (xpath ="//label[@for='toCity']")
	private WebElement toCity;
	
	@FindBy (xpath = "//input[@id='toCity']")
	private WebElement toInput;
	
	@FindBy (xpath ="(//ul[@role='listbox']//li//p[contains(text(),'Bengaluru')])[1]")
	private WebElement suggestions;
	
	@FindBy (xpath = "//span[text()='Departure']")
	private WebElement departure;
		
	@FindBy (xpath = "//span[@aria-label='Next Month']")
	private WebElement nextMonth;
	
	@FindBy (xpath = "//span[@aria-label='Previous Month']")
	private WebElement previousMonthName;
	
	@FindBy (xpath = "//div[text()='February 2026']")
	private WebElement selectedMonth;
	
	@FindBy (xpath = "//p[@data-cy='departureDate']")
	private WebElement displayDate;
	
	@FindBy (xpath = "//label[@for='travellers']")
	private WebElement traveller;
	
	@FindBy (xpath = "//ul[contains(@class,'guestCounter font12')]//li[@data-cy='adults-2']")
	private WebElement adult;
	
	@FindBy (xpath = "//button[text()='APPLY']")
	private WebElement apply;
	
	@FindBy (xpath = "//a[text()='Search']")
	private WebElement searchBTN;
	
	private WebDriver driver;
	
	private WebDriverWait wait;
	private Actions act;
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		this.wait = new WebDriverWait(driver , Duration.ofSeconds(10));
		this.act = new Actions(driver);
	}
	//OneWayTrip
	//assertion to verify onewaytrip is selected or not
	public void verifyFlightType(String type)
	{
		
			System.out.println("Verifying flight type");
			boolean status=false ;
			if(type.equalsIgnoreCase("oneway"))
			{
				status = oneWayTrip.getAttribute("class").contains("selected");
				
			}
			
			if(type.equalsIgnoreCase("multicity"))
			{
				status = multiCity.getAttribute("class").contains("selected");
				
			}
			
			if(type.equalsIgnoreCase("roundtrip"))
			{
				 status = roundTrip.getAttribute("class").contains("selected");
				
			}
			
			Assert.assertEquals(status, true, "failed to verify " + type +"radio button is selected");
			// or
			//Assert.assertTrue(status);
			
			System.out.println("Verified flight type");
		
		
	}
	
	public void clickOnHiddenPopUp()
	{
		try {
				
			    System.out.println("clicking on hidden pop up");
				wait.until(ExpectedConditions.elementToBeClickable(hiddenPopup)).click();
				//this.hiddenPopup.click();
				System.out.println("clicked on hidden pop up");
		}
		catch(Exception e) 
		{
			System.err.println("failed to click on hidden pop up");
			e.printStackTrace();
			
		}
	}
	
	public void clickOneWayTrip() 
	{
		try
		{
			System.out.println("Clicling on one way trip");	
	        wait.until(ExpectedConditions.elementToBeClickable(oneWayTrip)).click();
	        System.out.println("Clicked on oneway trip");
		}
		catch(Exception e)
		{
			System.err.println("failed to click on oneway trip");
			e.printStackTrace();
		}
    }
	
	public void clickOnRoundTrip()
	{
		try
		{
			 System.out.println("clicking on round trip");	
			 this.roundTrip.click();
			 System.out.println("Clicked on round trip");
		}
	   catch(Exception e)
		{
		   e.printStackTrace();
		}
	}
	
	public void testMethodOnFromCity()
	{
		System.out.println("Hello");
	}
	public void clickOnFromCity()
	{
		try
		{
			
			System.out.println("clicking on from city");
		    wait.until(ExpectedConditions.elementToBeClickable(fromCity)).click();
		    System.out.println("clicked on from city");
		}
		catch(Exception e)
		{
			System.err.println("failed to click from city");
			e.printStackTrace();
		}
	}
	public void enterFromCity(String city) throws InterruptedException 
	{
		try
		{
			System.out.println("Entering from city Mumbai");
			wait.until(ExpectedConditions.visibilityOf(fromInput));
		    fromInput.sendKeys(city);
		
		    // Wait a bit for suggestion to appear
		    Thread.sleep(2000);
		    wait.until(ExpectedConditions.visibilityOf(suggestion));
	
		    // Click the first suggestion
		    suggestion.click();
		    System.out.println("Enetered from city Mumbai");
		}
		catch(Exception e)
		{
			System.out.println("failed to enter city");
			e.printStackTrace();
			
		}
    }
	//assertion to verify fromcity
	public void verifyDepartureCity(String expectedCity) {
		
		
		
        System.out.println("Verifying dearture city");
	    String actualText = fromCity.getText().toUpperCase();

	    if (expectedCity.equalsIgnoreCase("Mumbai")) 
	    {
	        Assert.assertTrue(actualText.contains("BOM"),
	                "Mumbai city not selected");
	    } 
	    else 
	    {
	        Assert.assertTrue(actualText.contains(expectedCity.toUpperCase()));
	    }
	    System.out.println("Departure city verified");
	   
		
	}
	
	public void clickOnToCity()
	{
		try
		{
		  System.out.println("clicking on to city");	
		  toCity.click();
		  System.out.println("Clicked on to city");
		}
		catch(Exception e)
		{
			System.err.println("failed to click to city");
			e.printStackTrace();
		}
	}
	
	public void enterToCity(String city) 
	{
		try
		{
			System.out.println("clicking enter to city Bengaluru");
		    wait.until(ExpectedConditions.visibilityOf(toInput));
		    toInput.sendKeys(city);

		    // Wait until suggestion is visible
		    wait.until(ExpectedConditions.visibilityOf(suggestions));

		    // Click it
		    suggestions.click();
		    System.out.println("clicked enter to city Bengaluru");
		}
		catch(Exception e)
		{
			System.err.println("failed to click to city");
			e.printStackTrace();
		}
    }
	
	public void VerifyArrivalCity(String expectedCity)
	{
		String actualCity = toCity.getText().toUpperCase();
		if(expectedCity.equalsIgnoreCase("Bengaluru"))
		{
			Assert.assertTrue(actualCity.contains("BLR"),"Bengaluru city is not selected");
		}
		else
		{
				Assert.assertTrue(actualCity.contains(expectedCity.toUpperCase()));
		}
			
		
	}
	
    public void clickOnDepartureDate(String departDate)
    {
    	try
    	{
    		System.out.println("clicking on departure date");
	    	wait.until(ExpectedConditions.elementToBeClickable(departure)).click();
	    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'DayPicker-Months')]")));
	    	driver.findElement(By.xpath("(//div[@class='DayPicker-Month'])[1]//p[text()="+departDate+"]")).click();
            System.out.println("clicked on departure date");
    	}
    	catch(Exception e)
    	{
    		System.err.println("failed to click on departure date");
    		e.printStackTrace();
    	}
    } 
    
  
    public void verifyOneWayDate(String departDate)  
	{
    	   
    		   System.out.println("Verifying deaprture date");
		       boolean status = nextMonth.isDisplayed();  
		      // Assert.assertTrue(status);
		        //or
		       Assert.assertTrue(nextMonth.isDisplayed());
		       
		       Assert.assertTrue(previousMonthName.isDisplayed());
		        //assertion to verify selected date eg. 15 Feb'26
		       String month=selectedMonth.getText().substring(0, 2);// February 2026 compare with 15 Feb'26
		       String date =departDate + month + "'"+ "26";//15 Feb'26 
		       Assert.assertEquals(date, displayDate);
		       System.out.println("Verified departure date");
    	  
	 }
	
	public void selectRoundTripDates(String deparDate, String returnDate)
	{
		wait.until(ExpectedConditions.elementToBeClickable(departure));
		this.departure.click();
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'DayPicker-Months')]")));
		this.nextMonth.click();
		driver.findElement(By.xpath("//p[text()='" + deparDate + "']")).click();
        driver.findElement(By.xpath("//p[text()='" + returnDate + "']")).click();
	}
			
	public void clickOnTraveller()
	{
		try
		{
			System.out.println("Clicking on number of travellers");
			wait.until(ExpectedConditions.elementToBeClickable(traveller)).click();
			
			wait.until(ExpectedConditions.visibilityOf(adult));
			act.moveToElement(adult).click().perform();
			this.apply.click();
			System.out.println("Clicked on travellers");
		}
		catch(Exception e)
		{
			System.out.println("failed to click on traveller");
			e.printStackTrace();
		}
		
	
	}
	
			
	public void clickOnSearchBTN()
	{
		try
		{
			System.out.println("Clicking on search button");
			wait.until(ExpectedConditions.elementToBeClickable(searchBTN)).click();
			System.out.println("Clicked on search button");
		//this.searchBTN.click();
		}
		catch(Exception e)
		{
			System.out.println("failed to click on search");
			e.printStackTrace();
		}
	}
	
	
}
