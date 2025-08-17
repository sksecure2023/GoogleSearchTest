package stepDefinitions;

import java.io.IOException;
import java.time.Duration;

import io.cucumber.java.en.Given;
import pom_pojo.PageFactory_GoogleSearchPage;
import utils.BaseClass;

public class TestFeature extends BaseClass{
	
	PageFactory_GoogleSearchPage factory_GoogleSearchPage;
	
	@Given("user searches in google page {string}")
	public void user_searches_in_google_page(String string) throws InterruptedException, IOException {
		launchBrowser(readProperty("url"));
		factory_GoogleSearchPage = new PageFactory_GoogleSearchPage(driver);
		HooksClass.scenario.log("user navigates to the given url: " +driver.getCurrentUrl());
		Thread.sleep(Duration.ofSeconds(3));
		factory_GoogleSearchPage.getSearch_input().sendKeys(string);
		HooksClass.scenario.log("user enters the search data: "+string);
	}
}
