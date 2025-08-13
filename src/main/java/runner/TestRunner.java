package runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
	
		features = "C:\\Users\\Lenovo\\eclipse-workspace\\FreeCrmBDDFramework\\src\\main\\java\\Features", // path to .feature files
	    glue = "stepDefinitions",                 // path to step definitions
	    plugin = {"pretty", "html:target/cucumber-reports"},
	    monochrome = true
		)
public class TestRunner {

}
