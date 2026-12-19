package omnicart.bdd;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features="src/test/resources/features", glue="omnicart.bdd.steps", plugin={"pretty","html:target/cucumber-reports.html"}, tags="@smoke or @regression")
public class RunCucumberTest extends AbstractTestNGCucumberTests {}
