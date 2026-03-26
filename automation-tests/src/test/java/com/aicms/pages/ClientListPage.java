package com.aicms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ClientListPage {
    private final WebDriver driver;

    private final By addClientButton = By.linkText("Add Client");
    private final By searchInput = By.cssSelector("input[placeholder='Search by name']");
    private final By riskFilter = By.cssSelector("section.card select");
    private final By searchButton = By.xpath("//button[text()='Search']");
    private final By clientRows = By.cssSelector("tbody tr");
    private final By noClientsText = By.xpath("//*[contains(text(),'No clients found.')]");

    public ClientListPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickAddClient() {
        driver.findElement(addClientButton).click();
    }

    public void searchByName(String name) {
        WebElement input = driver.findElement(searchInput);
        input.clear();
        input.sendKeys(name);
        driver.findElement(searchButton).click();
    }

    public void filterByRisk(String risk) {
        driver.findElement(riskFilter).sendKeys(risk);
        driver.findElement(searchButton).click();
    }

    public boolean hasClientInTable(String clientName) {
        List<WebElement> rows = driver.findElements(clientRows);
        return rows.stream().anyMatch(row -> row.getText().contains(clientName));
    }

    public boolean hasAnyRows() {
        return !driver.findElements(clientRows).isEmpty();
    }

    public boolean hasNoClientsMessage() {
        return !driver.findElements(noClientsText).isEmpty();
    }

    public void clickEditForClient(String clientName) {
        List<WebElement> rows = driver.findElements(clientRows);
        for (WebElement row : rows) {
            if (row.getText().contains(clientName)) {
                row.findElement(By.linkText("Edit")).click();
                return;
            }
        }
        throw new RuntimeException("Client not found in table: " + clientName);
    }

    public void clickDeleteForClient(String clientName) {
        List<WebElement> rows = driver.findElements(clientRows);
        for (WebElement row : rows) {
            if (row.getText().contains(clientName)) {
                row.findElement(By.xpath(".//button[text()='Delete']")).click();
                return;
            }
        }
        throw new RuntimeException("Client not found in table: " + clientName);
    }

    public String getRiskBadgeForClient(String clientName) {
        List<WebElement> rows = driver.findElements(clientRows);
        for (WebElement row : rows) {
            if (row.getText().contains(clientName)) {
                return row.findElement(By.cssSelector("td .risk")).getText();
            }
        }
        throw new RuntimeException("Client not found in table: " + clientName);
    }
}
