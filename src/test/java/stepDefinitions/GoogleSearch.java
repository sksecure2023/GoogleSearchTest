package stepDefinitions;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom_pojo.PageFactory_GoogleSearchPage;
import utils.BaseClass;

public class GoogleSearch extends BaseClass{
	
	PageFactory_GoogleSearchPage factory_GoogleSearchPage;
	
	@Given("user navigates to the given url")
	public void user_navigates_to_the_given_url() {
		factory_GoogleSearchPage = new PageFactory_GoogleSearchPage(driver);
		HooksClass.scenario.log("user navigates to the given url: " +driver.getCurrentUrl());
	}
	@When("user enters the search data")
	public void user_enters_the_search_data() {
		factory_GoogleSearchPage.getSearch_input().sendKeys("selenium java");
		HooksClass.scenario.log("user enters the search data: selenium java");
	}
	@And("user clicked on the search list")
	public void user_clicked_on_the_search_list() throws InterruptedException {
		factory_GoogleSearchPage.setSearch_list("selenium testing").click();
		HooksClass.scenario.log("user clicked on the search list: selenium testing");
	}
	@Then("user able to see the search result as expected")
	public void user_able_to_see_the_search_result_as_expected() {
	    Assert.assertEquals(driver.getTitle(), "selenium testing - Google Search");
	    HooksClass.scenario.log("user able to see the search result as expected successfully");
	}
}
