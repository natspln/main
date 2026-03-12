package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.pages.BasicAuthPage;
import io.cucumber.pages.Home;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import java.net.URI;
import java.util.function.Predicate;

public class BasicAuthSteps extends Context {

  public BasicAuthSteps(Manager manager) {
    super(manager);
  }

  @When("the {string} example is opened")
  public void theExampleIsOpened(String exampleName) {
    Home homePage = new Home(manager.getDriver());
    homePage.clickExample(exampleName);
  }

  @When("valid credentials are supplied")
  public void validCredentialsAreSupplied() {
    ((HasAuthentication) manager.getDriver()).register(UsernameAndPassword.of("admin", "admin"));
    // Since clicking the link might have triggered the alert already, 
    // we may need to navigate directly to the basic auth URL with credentials 
    // OR register auth and then navigate. Let's see if registering before navigating works.
    // Actually we clicked in the previous step. The best way is to register before clicking, or just get the current URL and inject credentials.
    // Let's inject credentials to the current URL:
    String currentUrl = manager.getDriver().getCurrentUrl();
    if(currentUrl.startsWith("https://")) {
        manager.getDriver().get(currentUrl.replace("https://", "https://admin:admin@"));
    } else if(currentUrl.startsWith("http://")) {
        manager.getDriver().get(currentUrl.replace("http://", "http://admin:admin@"));
    }
  }

  @Then("Congratulations should be displayed")
  public void congratulationsShouldBeDisplayed() {
    BasicAuthPage basicAuthPage = new BasicAuthPage(manager.getDriver());
    Assertions.assertTrue(basicAuthPage.getSuccessMessage().contains("Congratulations"));
  }
}
