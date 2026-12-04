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
 * Page Object da UserStoryTest2: Alteração de nickname.
 */
public class UserStory2 {

    public static final String HOME_URL = "https://papergames.io/pt-br/";
    private static final long HUMAN_PAUSE_MS = 1000;

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = ".credit")
    private WebElement profileButton;

    @FindBy(css = ".cdk-focused > .mat-mdc-menu-item-text > span")
    private WebElement myAccountOption;

    @FindBy(css = "app-navigation > .d-flex")
    private WebElement displayNameField;

    @FindBy(id = "mat-input-serverApp0")
    private WebElement nicknameInput;

    @FindBy(css = ".btn-secondary")
    private WebElement updateButton;

    public UserStory2(WebDriver driver) {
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

    public void clickProfile() {
        wait.until(ExpectedConditions.elementToBeClickable(profileButton)).click();
        pause();
    }

    public void clickMyAccount() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountOption)).click();
        pause();
    }

    public void clickDisplayName() {
        wait.until(ExpectedConditions.elementToBeClickable(displayNameField)).click();
        pause();
    }

    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOf(nicknameInput));
        input.clear();
        input.sendKeys(nickname);
        pause();
    }

    public void clickUpdateButton() {
        wait.until(ExpectedConditions.elementToBeClickable(updateButton)).click();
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