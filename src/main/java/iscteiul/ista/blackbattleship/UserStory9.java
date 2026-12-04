package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object da UserStoryTest9.
 */
public class UserStory9 {

    public static final String HOME_URL = "https://papergames.io/pt-br/";
    private static final long HUMAN_PAUSE_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = ".game-item:nth-child(1) .img-fluid")
    private WebElement battleshipGameImage;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playWithRobotButton;

    @FindBy(css = ".target")
    private WebElement targetElement;

    @FindBy(css = ".hover > .circle")
    private WebElement hoverCircleCell;

    @FindBy(css = ".fa-question")
    private WebElement questionIcon;

    public UserStory9(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    public void openHomePage() {
        driver.get(HOME_URL);
        dismissCookieConsent();
        pause();
    }

    public void dismissCookieConsent() {
        WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
        try {
            shortWait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".fc-consent-root")));
        } catch (TimeoutException e) {
            return;
        }
        List<WebElement> doNotConsent = driver.findElements(By.cssSelector(".fc-cta-do-not-consent"));
        if (!doNotConsent.isEmpty() && doNotConsent.get(0).isDisplayed()) {
            doNotConsent.get(0).click();
        } else {
            driver.findElement(By.cssSelector(".fc-cta-consent")).click();
        }
        shortWait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".fc-consent-root")));
        pause();
    }

    public void selectBattleshipGame() {
        wait.until(ExpectedConditions.elementToBeClickable(battleshipGameImage)).click();
        pause();
    }

    public void selectPlayWithRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playWithRobotButton)).click();
        pause();
    }

    public void clickTarget() {
        wait.until(ExpectedConditions.elementToBeClickable(targetElement)).click();
        pause();
    }

    public void clickHoverCell() {
        wait.until(ExpectedConditions.elementToBeClickable(hoverCircleCell)).click();
        pause();
    }

    public void clickQuestionIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(questionIcon)).click();
        pause();
    }

    private void pause() {
        try {
            Thread.sleep(HUMAN_PAUSE_MS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}