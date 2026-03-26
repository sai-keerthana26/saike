package com.aicms.tests;

import com.aicms.base.BaseTest;
import com.aicms.pages.ClientFormPage;
import com.aicms.pages.ClientListPage;
import org.openqa.selenium.Alert;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ClientManagementTests extends BaseTest {

    @Test(priority = 1)
    public void testAddClient() {
        ClientListPage listPage = new ClientListPage(driver);
        listPage.clickAddClient();

        ClientFormPage formPage = new ClientFormPage(driver);
        formPage.fillClientForm("Aarav Sharma", "30", "100000", "30000", "LOW");
        formPage.submitForm();

        wait.until(ExpectedConditions.urlContains("/clients"));
        listPage.searchByName("Aarav Sharma");
        Assert.assertTrue(listPage.hasClientInTable("Aarav Sharma"), "Client should be added and visible in list.");
    }

    @Test(priority = 2)
    public void testUpdateClient() {
        ClientListPage listPage = new ClientListPage(driver);
        listPage.searchByName("Aarav Sharma");
        listPage.clickEditForClient("Aarav Sharma");

        ClientFormPage formPage = new ClientFormPage(driver);
        Assert.assertTrue(formPage.getTitle().contains("Update"), "Page should be update form.");
        formPage.enterInvestmentAmount("95000");
        formPage.selectRiskPreference("HIGH");
        formPage.submitForm();

        wait.until(ExpectedConditions.urlContains("/clients"));
        listPage.searchByName("Aarav Sharma");
        Assert.assertTrue(listPage.hasClientInTable("Aarav Sharma"), "Updated client should remain in list.");
    }

    @Test(priority = 3)
    public void testDeleteClient() {
        ClientListPage listPage = new ClientListPage(driver);
        listPage.searchByName("Aarav Sharma");
        listPage.clickDeleteForClient("Aarav Sharma");

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        listPage.searchByName("Aarav Sharma");
        Assert.assertFalse(listPage.hasClientInTable("Aarav Sharma"), "Client should be deleted from list.");
    }

    @Test(priority = 4)
    public void testValidationErrors() {
        ClientListPage listPage = new ClientListPage(driver);
        listPage.clickAddClient();

        ClientFormPage formPage = new ClientFormPage(driver);
        formPage.fillClientForm("", "16", "0", "0", "");
        formPage.submitForm();

        Assert.assertTrue(formPage.hasValidationMessage("Name is required."), "Name validation should appear.");
        Assert.assertTrue(formPage.hasValidationMessage("Age must be greater than 18."), "Age validation should appear.");
        Assert.assertTrue(formPage.hasValidationMessage("Income must be greater than 0."), "Income validation should appear.");
        Assert.assertTrue(formPage.hasValidationMessage("Investment amount must be greater than 0."),
                "Investment validation should appear.");
        Assert.assertTrue(formPage.hasValidationMessage("Risk preference is required."),
                "Risk preference validation should appear.");
    }

    @Test(priority = 5)
    public void testAiRiskOutputDisplay() {
        ClientListPage listPage = new ClientListPage(driver);
        listPage.clickAddClient();

        ClientFormPage formPage = new ClientFormPage(driver);
        formPage.fillClientForm("Risk Demo", "40", "100000", "90000", "HIGH");
        formPage.submitForm();

        wait.until(ExpectedConditions.urlContains("/clients"));
        listPage.searchByName("Risk Demo");
        String risk = listPage.getRiskBadgeForClient("Risk Demo");
        Assert.assertEquals(risk, "HIGH", "AI risk output should display HIGH.");

        listPage.clickDeleteForClient("Risk Demo");
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }
}
