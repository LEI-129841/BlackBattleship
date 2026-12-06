package iscteiul.ista.blackbattleship.selenium;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Public Battleship landing page and its tournament and ranking controls. */
public class UserStory16 {
    private static final String URL = "https://papergames.io/en/battleship";
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "main countdown")
    private WebElement countdown;

    @FindBy(css = "main app-tournament-leaderboard tr[app-tournament-leaderboard-player]")
    private WebElement dailyLeader;

    @FindBy(css = "main app-ranka-leaderboard th:last-child")
    private WebElement rankaScoreHeader;

    @FindBy(css = "main app-ranka-leaderboard tr[appprofileopener] td:last-child")
    private WebElement rankaLeadingScore;

    /** Initialises the page controls for an existing browser session.
     * @param driver browser session
     */
    public UserStory16(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /** Opens the public Battleship page. */
    public void open() {
        driver.get(URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("main h1")));
    }

    /** @return the daily ranking countdown as displayed */
    public String dailyCountdown() {
        return wait.until(ExpectedConditions.visibilityOf(countdown)).getText();
    }

    /** @return the first ranked row of the daily leaderboard */
    public String dailyLeadingRow() {
        return wait.until(ExpectedConditions.visibilityOf(dailyLeader)).getText();
    }

    /** @return the score column label in the RANKA leaderboard */
    public String rankaScoreHeader() {
        return wait.until(ExpectedConditions.visibilityOf(rankaScoreHeader)).getText();
    }

    /** @return the leading score in the 30-day ranking */
    public String rankaLeadingScore() {
        return wait.until(ExpectedConditions.visibilityOf(rankaLeadingScore)).getText();
    }
}
