package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)

@CucumberOptions(
		features = "src/main/resources/features",
		glue = "stepDefinitions",
		monochrome = true,
		dryRun = false,
		tags = "@test_feature",
		plugin = {"pretty", "html:src/test/resources/reports/TestReport.html"}
		)

public class TestRunner {}
