Feature: To verify all flight booking

Scenario: Verify user can book one way flight
Given User close the popup if overlays
And User select one way button
Then User verify "oneway" trip is selected

When User click on from city 
And User enter "Mumbai" in departure city
Then User verify departure city is "Mumbai"

And User click on To city
And User enter "Bengaluru" in arrival city
Then User verify arrival city is "Bengaluru"

And User select the travel date "19"
Then User verify departure date is displayed

And User select the number of travellers click apply button
Then User verify traveller count is updated

And User click the search button
Then User verify flight search results are displayed

And User click on Okay,Got IT! button
And User scroll up the page

And User select airline from popular filter
Then User verify airline filter is applied

And User click on view fare button on any one of the flight
Then User verify fare options are displayed

Then User click on book now button on any one of the fare option
And User verify flight details on review page