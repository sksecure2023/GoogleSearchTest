@Google_test
Feature: To test the google search functionality 
Scenario: To verify the search function is showing expected result

	Given user navigates to the given url
	When user enters the search data
	And user clicked on the search list
	Then user able to see the search result as expected