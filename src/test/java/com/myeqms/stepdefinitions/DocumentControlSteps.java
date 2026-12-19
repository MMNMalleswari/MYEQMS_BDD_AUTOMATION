package com.myeqms.stepdefinitions;

import com.myeqms.base.BaseClass;
import com.myeqms.pages.DocumentControlPage;
import com.myeqms.pages.DocumentsWorkspacePage;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.*;
import org.junit.Assert;

import java.util.ArrayList;
import java.util.List;

public class DocumentControlSteps {

    private static final String TRY_URL = "https://www.my-eqms.com/qms/try";
    private DocumentControlPage entryPage;
    private DocumentsWorkspacePage workspacePage;

    @Before
    public void setUpScenario() {
        BaseClass.setup();
    }

    @Before("@filters")
    public void beforeFilterScenarios() {
        System.out.println("Running @filters scenario...");
    }

    @After
    public void tearDownScenario(Scenario scenario) {
        if (scenario.isFailed() && BaseClass.driver != null) {
            try {
                String path = BaseClass.captureScreenshot(
                        "FAILED_" + scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_")
                );
                System.out.println("Saved failure screenshot: " + path);
            } catch (Exception e) {
                System.out.println("Could not capture screenshot: " + e.getMessage());
            }
        }
        BaseClass.teardown();

        try {
            Thread.sleep(6000);
        } catch (InterruptedException ignored) {
            Thread.currentThread().interrupt();
        }
    }



    @Given("user opens the My-eQMS try page")
    public void userOpensMyEqmsTryPage() {
        BaseClass.openUrl(TRY_URL);
        entryPage = new DocumentControlPage(BaseClass.driver);
    }

    @When("user checks the Document Control option")
    public void userChecksDocumentControlOption() {
        Assert.assertTrue(entryPage.isDocumentControlVisible());
    }

    @Then("Document Control heading should be {string}")
    public void documentControlHeadingShouldBe(String expectedHeading) {
        Assert.assertEquals(expectedHeading, entryPage.getDocumentControlHeadingText());
    }

    @Then("Document Control option should be visible")
    public void documentControlOptionShouldBeVisible() {
        Assert.assertTrue("Document Control option should be visible", entryPage.isDocumentControlVisible());
    }

    @When("user selects Document Control")
    public void userSelectsDocumentControl() {
        entryPage.hoverOverEnterDocumentControl();
        entryPage.selectDocumentControl();
        workspacePage = new DocumentsWorkspacePage(BaseClass.driver);
    }

    @Then("Document Control workspace should open")
    public void documentControlWorkspaceShouldOpen() {
        if (workspacePage == null) {
            workspacePage = new DocumentsWorkspacePage(BaseClass.driver);
        }
        Assert.assertTrue("Expected /documents in URL", workspacePage.waitForWorkspaceUrl());
    }

    @Then("workspace heading should be {string}")
    public void workspaceHeadingShouldBe(String expectedTitle) {
        Assert.assertEquals(expectedTitle, workspacePage.getWorkspaceHeadingText());
    }

    @When("user opens Document Control in a new tab")
    public void userOpensDocumentControlInNewTab() {
        String targetHref = entryPage.getEnterLinkHref();
        BaseClass.openNewTabAndSwitch();
        BaseClass.openUrl(targetHref);
    }

    @Then("there should be {int} browser tabs open")
    public void thereShouldBeBrowserTabsOpen(int expectedCount) {
        Assert.assertEquals(expectedCount, BaseClass.driver.getWindowHandles().size());
    }

    @When("user switches to tab index {int}")
    public void userSwitchesToTabIndex(int index) {
        BaseClass.switchToTabByIndex(index);
    }

    @When("user switches back to tab index {int}")
    public void userSwitchesBackToTabIndex(int index) {
        BaseClass.switchToTabByIndex(index);
    }

    @When("user navigates to {string}")
    public void userNavigatesTo(String url) {
        BaseClass.navigateTo(url);
        workspacePage = new DocumentsWorkspacePage(BaseClass.driver);
    }

    @When("user navigates back and forward in browser history")
    public void userNavigatesBackAndForward() {
        BaseClass.navigateBack();
        BaseClass.navigateForward();
    }

    @Then("URL should contain {string}")
    public void urlShouldContain(String fragment) {
        Assert.assertTrue(
                "Expected URL to contain '" + fragment + "' but was '" + BaseClass.driver.getCurrentUrl() + "'",
                BaseClass.driver.getCurrentUrl().contains(fragment)
        );
    }

    @Given("user is on the Document Control workspace")
    public void userIsOnDocumentControlWorkspace() {
        // Reuse entryPage if Background already opened the try page (avoids double loading)
        if (entryPage == null) {
            BaseClass.openUrl(TRY_URL);
            entryPage = new DocumentControlPage(BaseClass.driver);
        }

        entryPage.selectDocumentControl();
        workspacePage = new DocumentsWorkspacePage(BaseClass.driver);

        try {
            Assert.assertTrue(workspacePage.waitForWorkspaceUrl());
        } catch (org.openqa.selenium.TimeoutException e) {
            // Brief pause in case the demo sandbox rate-limits rapid requests, then retry once
            try {
                Thread.sleep(4000);
            } catch (InterruptedException ignored) {
                Thread.currentThread().interrupt();
            }
            BaseClass.openUrl(TRY_URL);
            entryPage = new DocumentControlPage(BaseClass.driver);
            entryPage.selectDocumentControl();
            Assert.assertTrue(workspacePage.waitForWorkspaceUrl());
        }

        Assert.assertTrue(workspacePage.isWorkspaceHeadingVisible());
    }


    @Then("filter controls should be visible on the workspace")
    public void filterControlsShouldBeVisibleOnWorkspace() {
        Assert.assertTrue(workspacePage.areDropdownsDisplayed());
    }

    @When("user clicks Review queue")
    public void userClicksReviewQueue() {
        workspacePage.clickReviewQueue();
    }

    @When("user selects department value {string}")
    public void userSelectsDepartmentValue(String value) {
        workspacePage.selectDepartmentByValue(value);
    }

    @Then("selected department value should be {string}")
    public void selectedDepartmentValueShouldBe(String expectedValue) {
        Assert.assertEquals(expectedValue, workspacePage.getSelectedDepartmentValue());
    }

    @When("user searches for {string} using keyboard actions")
    public void userSearchesForUsingKeyboardActions(String query) {
        workspacePage.typeSearchQueryWithKeyboard(query);
    }

    @When("user captures a screenshot named {string}")
    public void userCapturesScreenshotNamed(String name) {
        BaseClass.captureScreenshot(name);
    }

    @Then("search input value should be {string}")
    public void searchInputValueShouldBe(String expectedValue) {
        Assert.assertEquals(expectedValue, workspacePage.getSearchInputValue());
    }
}
