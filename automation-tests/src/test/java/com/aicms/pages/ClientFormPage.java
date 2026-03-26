package com.aicms.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ClientFormPage {
    private final WebDriver driver;

    private final By nameInput = By.id("name");
    private final By ageInput = By.id("age");
    private final By incomeInput = By.id("income");
    private final By investmentInput = By.id("investmentAmount");
    private final By riskPreferenceSelect = By.id("riskPreference");
    private final By submitButton = By.cssSelector("button[type='submit']");
    private final By pageTitle = By.cssSelector("section.card h2");

    public ClientFormPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterName(String name) {
        WebElement input = driver.findElement(nameInput);
        input.clear();
        input.sendKeys(name);
    }

    public void enterAge(String age) {
        WebElement input = driver.findElement(ageInput);
        input.clear();
        input.sendKeys(age);
    }

    public void enterIncome(String income) {
        WebElement input = driver.findElement(incomeInput);
        input.clear();
        input.sendKeys(income);
    }

    public void enterInvestmentAmount(String investment) {
        WebElement input = driver.findElement(investmentInput);
        input.clear();
        input.sendKeys(investment);
    }

    public void selectRiskPreference(String riskPreference) {
        driver.findElement(riskPreferenceSelect).sendKeys(riskPreference);
    }

    public void fillClientForm(String name, String age, String income, String investment, String riskPreference) {
        enterName(name);
        enterAge(age);
        enterIncome(income);
        enterInvestmentAmount(investment);
        selectRiskPreference(riskPreference);
    }

    public void submitForm() {
        driver.findElement(submitButton).click();
    }

    public String getTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public boolean hasValidationMessage(String message) {
        return !driver.findElements(By.xpath("//*[contains(text(),'" + message + "')]")).isEmpty();
    }
}
