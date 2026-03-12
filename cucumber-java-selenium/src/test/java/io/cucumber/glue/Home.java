package io.cucumber.glue;

import io.cucumber.java.en.Given;
import io.cucumber.core.Context;
import io.cucumber.core.Manager;

public class Home extends Context {

  public Home(Manager manager) {
    super(manager);
  }

  @io.cucumber.java.en.Then("the following examples should be listed:")
  public void theFollowingExamplesShouldBeListed(java.util.List<String> expectedExamples) {
    io.cucumber.pages.Home homePage = new io.cucumber.pages.Home(manager.getDriver());
    java.util.List<String> actualExamples = homePage.getExampleLinkTexts();
    
    org.junit.jupiter.api.Assertions.assertEquals(expectedExamples, actualExamples, "The list of examples on the homepage is incorrect");
  }
}