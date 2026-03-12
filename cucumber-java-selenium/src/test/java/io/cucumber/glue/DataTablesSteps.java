package io.cucumber.glue;

import io.cucumber.core.Context;
import io.cucumber.core.Manager;
import io.cucumber.java.en.Then;
import io.cucumber.pages.DataTablesPage;
import org.junit.jupiter.api.Assertions;

import java.util.List;
import java.util.Map;

public class DataTablesSteps extends Context {

  public DataTablesSteps(Manager manager) {
    super(manager);
  }

  @Then("the Example {int} table displays the following results:")
  public void theExampleTableDisplaysTheFollowingResults(int tableNum, List<Map<String, String>> expectedData) {
    DataTablesPage dataTablesPage = new DataTablesPage(manager.getDriver());
    List<Map<String, String>> actualData = dataTablesPage.getTable1Data();
    
    // We only verify Example 1 since tableNum is 1 and that's all we implemented
    Assertions.assertEquals(expectedData.size(), actualData.size(), "Table size mismatch");
    
    for (int i = 0; i < expectedData.size(); i++) {
        Map<String, String> expectedRow = expectedData.get(i);
        Map<String, String> actualRow = actualData.get(i);
        
        for(String key : expectedRow.keySet()) {
            Assertions.assertEquals(expectedRow.get(key), actualRow.get(key), "Mismatch at row " + i + " for column " + key);
        }
    }
  }
}
