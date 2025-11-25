
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/featureFile/downloadFile.feature",  // Path to your feature files
        glue = {"stepDefination"},                // Package with step definitions
        plugin = {"pretty", "html:target/cucumber-reports.html"},
        monochrome = true
)
public class TestRunnerClass extends AbstractTestNGCucumberTests {
}
