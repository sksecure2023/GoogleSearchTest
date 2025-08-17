package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import io.cucumber.java.Scenario;
import utils.BaseClass;

public class HooksClass extends BaseClass{
	
	@BeforeAll
	public static void launchApp() throws IOException {
//		HooksClass.launchBrowser(HooksClass.readProperty("url"));
	}
	
	public static Scenario scenario;
	@Before
	public void logs(Scenario s) {
		scenario = s;
	}
	
	@AfterAll
	public static void closeApp() {
//		HooksClass.closeBrower();
	}
	
}
