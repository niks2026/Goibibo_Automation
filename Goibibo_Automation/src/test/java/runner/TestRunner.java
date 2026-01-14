package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		
		features = "src\\test\\resources\\features",  // folder path of feature files
		glue = {"stepDef", "hooks"},
		plugin = {"pretty"},
		monochrome = true
		
		)
public class TestRunner extends AbstractTestNGCucumberTests {

}
