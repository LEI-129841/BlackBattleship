package iscteiul.ista.blackbattleship.selenium;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Public daily tournament and the signed-in player's tournament list. */
public class UserStory15 {
    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(linkText = "See all")
    private WebElement seeAll;

    @FindBy(css = "main h1")
    private WebElement heading;

    @FindBy(css = "main app-tournament-leaderboard tr[app-tournament-leaderboard-player]")
    private WebElement publicEntry;

    @FindBy(css = "main table tr.mat-mdc-row")
    private List<WebElement> personalRows;

    private static final By EMPTY = By.xpath("//main//p[contains(.,\"You don't have any tournaments yet\")]");
    private static final By CONSENT = By.xpath("//button[normalize-space(.)='Do not consent']");

    /** @param driver browser session */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        PageFactory.initElements(driver, this);
    }

    /** @return heading of the daily tournament linked by See all */
    public String openDailyTournament() {
        driver.get("https://papergames.io/en/battleship");
        wait.until(browser -> {
            for (WebElement button : browser.findElements(CONSENT)) {
                if (button.isDisplayed() && button.isEnabled()) {
                    button.click();
                    return false;
                }
            }
            try {
                seeAll.click();
                return true;
            } catch (ElementClickInterceptedException blocked) {
                return false;
            }
        });
        wait.until(ExpectedConditions.textToBePresentInElement(heading, "Battleships -"));
        wait.until(ExpectedConditions.visibilityOf(publicEntry));
        return heading.getText();
    }

    /** @return heading of the personal list after its data or empty state appears */
    public String openPersonalTournaments() {
        driver.get("https://papergames.io/en/t/my-tournaments");
        wait.until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(EMPTY),
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("main table tr.mat-mdc-row"))));
        return heading.getText();
    }

    /** @return visible links to personal tournaments, or an empty list */
    public List<String> personalTournamentLinks() {
        return personalRows.stream()
                .map(row -> row.findElement(By.cssSelector("a.stretched-link")).getAttribute("href"))
                .toList();
    }
}
