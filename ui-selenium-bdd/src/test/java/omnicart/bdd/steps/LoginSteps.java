package omnicart.bdd.steps;
import io.cucumber.java.*;
import io.cucumber.java.en.*;
import org.testng.Assert;
import omnicart.pages.LoginPage;
import omnicart.support.DriverFactory;
public class LoginSteps {
 private LoginPage page;
 @Before public void setup() { page=new LoginPage(DriverFactory.getDriver()).open(); }
 @After public void teardown() { DriverFactory.quit(); }
 @Given("the user is on the OmniCart login page") public void onLogin() {}
 @When("the user logs in with username {string} and password {string}") public void login(String user,String pass) { page.enterUsername(user); page.enterPassword(pass); page.submit(); }
 @Then("the login error contains {string}") public void verify(String expected) { Assert.assertTrue(page.error().toLowerCase().contains(expected.toLowerCase())); }
}
