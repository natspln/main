package io.cucumber.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

public class Home extends Page {

  public Home(ChromeDriver driver) {
    super(driver);
    System.out.println("Homepage title is : " + getTitle().getText());
  }

  @FindBy(css = "h1")
  private WebElement title;

  @FindBy(css = "li > a")
  private java.util.List<WebElement> exampleLinks;

  public WebElement getTitle() {
    return title;
  }

  public java.util.List<String> getExampleLinkTexts() {
    return exampleLinks.stream()
        .map(WebElement::getText)
        .collect(java.util.stream.Collectors.toList());
  }

  public void clickExample(String linkText) {
    exampleLinks.stream()
        .filter(link -> link.getText().equals(linkText))
        .findFirst()
        .ifPresent(WebElement::click);
  }

  public void refresh() {
    driver.navigate().refresh();
    System.out.println("Refreshed page");
  }
}
