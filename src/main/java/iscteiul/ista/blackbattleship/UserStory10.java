package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object da User Story 10.
 */
public class UserStory10 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By levelButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By timerPosition = By.cssSelector(".bg-secondary:nth-child(1)");
    private final By timerText = By.cssSelector(".text-white > .ng-star-inserted > span:nth-child(3)");

    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openHomePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void clickLevelButton() {
        wait.until(ExpectedConditions.elementToBeClickable(levelButton)).click();
    }

    public void clickTimerPosition() {
        wait.until(ExpectedConditions.elementToBeClickable(timerPosition)).click();
    }

    public void clickTimerText() {
        wait.until(ExpectedConditions.elementToBeClickable(timerText)).click();
    }

    public boolean isTimerTextDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(timerText)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
