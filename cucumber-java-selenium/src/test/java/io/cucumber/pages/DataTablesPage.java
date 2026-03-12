package io.cucumber.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DataTablesPage extends Page {

  public DataTablesPage(ChromeDriver driver) {
    super(driver);
  }

  @FindBy(id = "table1")
  private WebElement table1;

  public List<Map<String, String>> getTable1Data() {
    List<WebElement> headers = table1.findElements(By.cssSelector("thead th span"));
    List<String> headerNames = headers.stream().map(WebElement::getText).collect(Collectors.toList());
    
    List<WebElement> rows = table1.findElements(By.cssSelector("tbody tr"));
    List<Map<String, String>> tableData = new ArrayList<>();
    
    for (WebElement row : rows) {
      List<WebElement> cells = row.findElements(By.tagName("td"));
      Map<String, String> rowData = new LinkedHashMap<>();
      // Assuming headers count matches cells count (minus the action column if any, but let's map what we can)
      for (int i = 0; i < headerNames.size(); i++) {
        if (i < cells.size()) {
           rowData.put(headerNames.get(i), cells.get(i).getText());
        }
      }
      tableData.add(rowData);
    }
    return tableData;
  }
}
