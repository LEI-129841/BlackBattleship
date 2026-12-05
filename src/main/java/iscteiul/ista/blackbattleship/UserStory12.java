package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Page Object da User Story 12.
 */
public class UserStory12 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By levelButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By rewardSection = By.cssSelector(".scrollable-flex");
    private final By playAgainButton = By.cssSelector(".d-block > .text-center");
    private final By leaveButton = By.cssSelector(".mt-3:nth-child(4)");

    public UserStory12(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openHomePage() {
        driver.get("https://papergames.io/en/battleship");
    }

    public void clickLevelButton() {
        wait.until(ExpectedConditions.elementToBeClickable(levelButton)).click();
    }

    public void clickRewardSection() {
        wait.until(ExpectedConditions.elementToBeClickable(rewardSection)).click();
    }

    public void clickPlayAgain() {
        wait.until(ExpectedConditions.elementToBeClickable(playAgainButton)).click();
    }

    public void clickLeave() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveButton)).click();
    }

    public boolean isLeaveButtonDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(leaveButton)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
