package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object da User Story 7.
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By usernameInput = By.cssSelector(".input-xl");
    private final By submitButton = By.cssSelector(".p-3 > .btn");
    private final By targetGridSlot = By.cssSelector(".d0dC4yb9mK0Wlo2N7owc > div");

    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openHomePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void enterUsername(String username) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(usernameInput));
        input.clear();
        input.sendKeys(username);
    }

    public void clickSubmit() {
        wait.until(ExpectedConditions.elementToBeClickable(submitButton)).click();
    }

    public void clickTargetSlot() {
        wait.until(ExpectedConditions.elementToBeClickable(targetGridSlot)).click();
    }

    public boolean isTargetSlotDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(targetGridSlot)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
