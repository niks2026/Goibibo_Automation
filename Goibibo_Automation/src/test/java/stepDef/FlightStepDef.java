package stepDef;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import driversetup.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.FlightSearchPage;
import pom.HomePage;

public class FlightStepDef extends DriverFactory {

	private HomePage homepage;
	private FlightSearchPage flightsearchpage;

//OneWayTrip stepDefination
//firstPage-> Home Page		
@Given("User close the popup if overlays")
public void close_the_popup()
{
	
	homepage = new HomePage(driver);
	homepage.clickOnHiddenPopUp();
}

@Given ("User select one way button")
public void click_flight_options()
{
	
	homepage.clickOneWayTrip();
}
//assertion
@Then ("User verify {string} trip is selected")
public void verify_trip_selected(String type)
{
	homepage.verifyFlightType(type);
}

@When ("User click on from city")
public void click_on_from_city()
{
	homepage.clickOnFromCity();
}

@When ("User enter {string} in departure city")
public void enter_departure_city(String city) throws InterruptedException

{
	
	homepage.enterFromCity(city);
}

//assertion
@Then ("User verify departure city is {string}")
public void verify_departure_city(String expectedCity)
{
	homepage.verifyDepartureCity(expectedCity);
}

@When ("User click on To city")
public void click_on_to_city()
{
	homepage.clickOnToCity();
}

@When ("User enter {string} in arrival city")
public void enter_arrival_city(String city)
{
	
	homepage.enterToCity(city);
}

@Then ("User verify arrival city is {string}")
public void verify_arrival_city(String expectedCity)
{
	homepage.VerifyArrivalCity(expectedCity);
}

@When ("User select the travel date {string}")
public void select_travel_date(String departDate) 
{
	
	homepage.clickOnDepartureDate(departDate);
}

@When ("User select the number of travellers click apply button")
public void select_travellers()
{
	homepage.clickOnTraveller();
}

@When ("User click the search button")
public void click_search_button()
{
	homepage.clickOnSearchBTN();
}

//SecondPAge -> FlightSearchPage
@When ("User click on Okay,Got IT! button")
public void closeGotItPopup()
{
	 flightsearchpage =new FlightSearchPage(driver);
	 flightsearchpage.closeGotItPopup();
}

@When ("User scroll up the page")
public void scroll_up_page()
{
	flightsearchpage.scrollUp();
}
@When ("User select airline from popular filter")
public void select_airline()
{
	flightsearchpage.clickOnPopularFilter();
}

@When("User click on view fare button on any one of the flight")
public void click_view_fare()
{
	flightsearchpage.clickViewFares();
}

@Then ("User click on book now button on any one of the fare option")
public void click_bookNow() throws InterruptedException
{
	flightsearchpage.clickBookNow();
}



}
