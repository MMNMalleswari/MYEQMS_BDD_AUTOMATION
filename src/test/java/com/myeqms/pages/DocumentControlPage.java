package com.myeqms.pages;

import com.myeqms.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DocumentControlPage {

    private WebDriver driver;
    private WebDriverWait wait;
    private Actions actions;

    // XPath & CSS Selector locators
    private By documentControlHeading =
            By.xpath("//h2[normalize-space()='Document control']");
    private By enterDocumentControlLink =
            By.cssSelector("a[href*='persona=doc']");
    private By sandboxBannerLink =
            By.cssSelector("a[href='https://www.my-eqms.com/fsm/demo']");

    public DocumentControlPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        this.actions = new Actions(driver);
    }

    public boolean isDocumentControlVisible() {
        WebElement heading = BaseClass.fluentWaitForVisibility(documentControlHeading, 15, 300);
        return heading.isDisplayed();
    }

    public String getDocumentControlHeadingText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(documentControlHeading))
                .getText().trim();
    }

    public void hoverOverEnterDocumentControl() {
        WebElement link = wait.until(ExpectedConditions.visibilityOfElementLocated(enterDocumentControlLink));
        actions.moveToElement(link).perform();
    }

    public void selectDocumentControl() {
        wait.until(ExpectedConditions.elementToBeClickable(enterDocumentControlLink)).click();
    }

    public void openEnterDocumentControlInNewTabWithKeyboard() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(enterDocumentControlLink));
        actions.keyDown(Keys.CONTROL).click(link).keyUp(Keys.CONTROL).perform();
    }

    public String getEnterLinkHref() {
        return wait.until(ExpectedConditions.presenceOfElementLocated(enterDocumentControlLink))
                .getAttribute("href");
    }

    public boolean isWalkthroughLinkPresent() {
        return !driver.findElements(sandboxBannerLink).isEmpty();
    }
}
