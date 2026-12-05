package iscteiul.ista.blackbattleship.selenium;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Filtered Battleship match history for a signed-in player. */
public class UserStory17 {
    private static final By EMPTY = By.xpath("//main//p[contains(.,\"haven't played any games with us\")]");
    private static final By ROW = By.cssSelector("main table tr.mat-mdc-row");
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "main h1")
    private WebElement heading;

    /** @param driver authenticated browser session */
    public UserStory17(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    /** @return heading after a results row or the explicit empty state appears */
    public String openBattleshipHistory() {
        driver.get("https://papergames.io/en/match-history?gameType=Battleships");
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(EMPTY),
                ExpectedConditions.visibilityOfElementLocated(ROW)));
        return heading.getText();
    }

    /** @return whether the history explicitly reports no previously played games */
    public boolean showsEmptyState() {
        return driver.findElements(EMPTY).stream().anyMatch(WebElement::isDisplayed);
    }

    /** @return number of visible match rows */
    public long visibleMatches() {
        return driver.findElements(ROW).stream().filter(WebElement::isDisplayed).count();
    }
}
