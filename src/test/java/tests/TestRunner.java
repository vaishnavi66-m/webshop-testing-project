package tests;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@SuppressWarnings("deprecation")
@RunWith(Cucumber.class)
@CucumberOptions(
		features = "src\\test\\resources\\features\\demoWS.feature",
		glue = "stepdefinitions",
		monochrome = true,
		dryRun = false,
		plugin = {"pretty", "html:target/cucumber_report.html"}
//		,tags = "not @ChangePswd and not @WishList and not @AddAddress"
//		tags = "@DemoE2E"and@PlaceOrder
)


public class TestRunner {

}
