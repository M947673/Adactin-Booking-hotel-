package JunitTesting;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src\\test\\resources\\CucumberJava",
                                glue = "StepsDefinition", 
                                stepNotifications = true, 
                                dryRun = false, 
                                 tags = "@Mahe003")

public class SmokeRunner {

}
