package com.myeqms.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class DocumentsWorkspacePage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    private By proceduresHeading =
            By.xpath("//h1[normalize-space()='Procedures & forms']");
    private By reviewQueueLink =
            By.cssSelector("a[href='/documents/review']");
    private By departmentSelect =
            By.cssSelector("select[name='department']");
    private By docTypeSelect =
            By.cssSelector("select[name='docType']");
    private By statusSelect =
            By.cssSelector("select[name='status']");
    private By searchInput =
            By.cssSelector("input[name='q']");

    public DocumentsWorkspacePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }

    public boolean waitForWorkspaceUrl() {
        return wait.until(d -> {
            String url = d.getCurrentUrl();
            return url.contains("demo.my-eqms.com/documents") && !url.contains("/login");
        });
    }


    public boolean isWorkspaceHeadingVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(proceduresHeading)).isDisplayed();
    }

    public String getWorkspaceHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(proceduresHeading)).getText().trim();
    }

    public boolean areDropdownsDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(departmentSelect)).isDisplayed()
                && driver.findElement(docTypeSelect).isDisplayed()
                && driver.findElement(statusSelect).isDisplayed();
    }

    public void selectDepartmentByValue(String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(departmentSelect));
        new Select(el).selectByValue(value);
    }

    public void selectDepartmentByVisibleText(String visibleText) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(departmentSelect));
        new Select(el).selectByVisibleText(visibleText);
    }

    public String getSelectedDepartmentValue() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(departmentSelect));
        return new Select(el).getFirstSelectedOption().getAttribute("value");
    }

    public List<String> getAllDepartmentOptionsText() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(departmentSelect));
        return new Select(el).getOptions().stream()
                .map(opt -> opt.getText().trim())
                .collect(Collectors.toList());
    }

    public void selectDocTypeByValue(String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(docTypeSelect));
        new Select(el).selectByValue(value);
    }

    public void selectStatusByValue(String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(statusSelect));
        new Select(el).selectByValue(value);
    }

    public void typeSearchQueryWithKeyboard(String query) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        actions.click(input)
                .keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL)
                .sendKeys(query)
                .sendKeys(Keys.ENTER)
                .perform();
    }

    public String getSearchInputValue() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput))
                .getAttribute("value");
    }

    public void clickReviewQueue() {
        wait.until(ExpectedConditions.elementToBeClickable(reviewQueueLink)).click();
    }

    public boolean waitForUrlFragment(String fragment) {
        return wait.until(ExpectedConditions.urlContains(fragment));
    }
}
